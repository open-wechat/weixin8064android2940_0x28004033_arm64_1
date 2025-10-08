package da3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMusicObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;
import dl.d4;
import dl.jx;
import gl.b8;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import wq4.bm0;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes9.dex */
public abstract class j2 {

    /* renamed from: a */
    public static final /* synthetic */ int f209474a = 0;

    static {
        new HashMap();
        new HashMap();
    }

    public static void a(iv0.r rVar, Activity activity) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10910, "3");
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        zk0 zk0Var = new zk0();
        bm0Var.e(nt0.w1.s());
        bm0Var.j(nt0.w1.s());
        bm0Var.g(5);
        boolean z16 = x8.f182599a;
        bm0Var.c(System.currentTimeMillis());
        if (((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ia(d(rVar))) {
            bm0Var.b(d(rVar));
        }
        zk0Var.L0(rVar.f272614n);
        zk0Var.M0(rVar.f272615o);
        zk0Var.N0(rVar.f272616p);
        ia3.a aVarX0 = o2.da().x0(pa3.c.a(rVar));
        if (!x8.K0(aVarX0.field_songHAlbumUrl)) {
            zk0Var.s0(aVarX0.field_songHAlbumUrl);
        } else {
            zk0Var.s0(aVarX0.field_songAlbumUrl);
        }
        zk0Var.A0(true);
        String strF = f(rVar);
        if (w6.k(strF)) {
            zk0Var.W = strF;
        } else {
            zk0Var.B0(true);
        }
        zk0Var.R0(rVar.f272610g);
        zk0Var.p0(rVar.f272611h);
        zk0Var.k0(7);
        zk0Var.G0(rVar.f272624x);
        zk0Var.H0(rVar.f272617q);
        String str = rVar.f272610g;
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212560d = str;
        d4Var.f212561e = rVar.f272611h;
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 7;
        tl0Var.o(bm0Var);
        tl0Var.f410838f.add(zk0Var);
        d4Var.f212565i = activity;
        d4Var.f212569m = 3;
        doFavoriteEvent.e();
    }

    public static boolean b(iv0.r rVar, Activity activity) {
        String str;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10910, "4");
        if (rVar == null) {
            return false;
        }
        String str2 = rVar.f272616p;
        String strF = pa3.f.f(str2);
        String strG = pa3.f.g(str2);
        if (TextUtils.isEmpty(strG) && TextUtils.isEmpty(strF)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.MusicUtil", "get qq music data fail, url %s", str2);
            str = "qqmusic://qq.com/ui/pageVisibility";
        } else if (!TextUtils.isEmpty(strG)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.MusicUtil", "get qq music songmid %s", strG);
            str = "qqmusic://qq.com/media/playSonglist?p=%7B%22song%22%3A%5B%7B%22songmid%22%3A%22" + strG + "%22%7D%5D%7D";
        } else if (TextUtils.isEmpty(strF)) {
            str = "qqmusic://qq.com/media/playSonglist?p=%7B%22song%22%3A%5B%7B%22songid%22%3A%22" + strF + "%22%7D%5D%7D";
        } else {
            str = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.MusicUtil", "qqMusicActionUrl:%s", str);
        Uri uri = Uri.parse(str);
        if (uri == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Music.MusicUtil", "parse qq music action url fail, url %s", str);
            return false;
        }
        iv0.m.j();
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.addFlags(268435456);
        if (!x8.I0(activity, intent, false, false)) {
            Intent intent2 = new Intent();
            intent2.putExtra("rawUrl", str2);
            oq4.l.j(activity, "webview", ".ui.tools.WebViewUI", intent2, null);
            return false;
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/music/model/MusicUtil", "doOpenInQQMusic", "(Lcom/tencent/mm/modelmusic/MusicWrapper;Landroid/app/Activity;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/music/model/MusicUtil", "doOpenInQQMusic", "(Lcom/tencent/mm/modelmusic/MusicWrapper;Landroid/app/Activity;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        } catch (Exception unused) {
            Intent intent3 = new Intent();
            intent3.putExtra("rawUrl", str2);
            oq4.l.j(activity, "webview", ".ui.tools.WebViewUI", intent3, null);
            return false;
        }
    }

    public static void c(iv0.r rVar, Activity activity) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapE0;
        WXMusicObject wXMusicObject = new WXMusicObject();
        wXMusicObject.musicUrl = rVar.f272616p;
        wXMusicObject.musicDataUrl = rVar.f272614n;
        String str = rVar.f272615o;
        wXMusicObject.musicLowBandUrl = str;
        wXMusicObject.musicLowBandDataUrl = str;
        wXMusicObject.songAlbumUrl = rVar.f272624x;
        wXMusicObject.songLyric = rVar.f272617q;
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.mediaObject = wXMusicObject;
        wXMediaMessage.title = rVar.f272610g;
        wXMediaMessage.description = rVar.f272611h;
        String strF = f(rVar);
        if (strF == null || !w6.k(strF)) {
            bitmapE0 = null;
        } else {
            int dimension = (int) activity.getResources().getDimension(R.dimen.i3);
            bitmapE0 = com.tencent.mm.sdk.platformtools.x.e0(strF, dimension, dimension, 0.0f);
        }
        if (bitmapE0 != null) {
            wXMediaMessage.thumbData = x8.a(bitmapE0, true);
        } else {
            wXMediaMessage.thumbData = x8.a(com.tencent.mm.sdk.platformtools.x.X(R.drawable.c15), true);
        }
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.message = wXMediaMessage;
        req.toBundle(bundle);
        intent.putExtra("Ksnsupload_timeline", bundle);
        intent.putExtra("Ksnsupload_musicid", rVar.f272608e);
        String strD = d(rVar);
        if (((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ia(strD)) {
            intent.putExtra("Ksnsupload_appid", strD);
        }
        intent.putExtra("Ksnsupload_appname", e(rVar));
        String strA = nt0.k2.a("music_player");
        nt0.k2.d().c(strA, true).i("prePublishId", "music_player");
        intent.putExtra("reportSessionId", strA);
        intent.putExtra("ksnsis_music", true);
        if (i(strD)) {
            intent.putExtra("Ksnsupload_type", 25);
        } else {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_new_music_type_flag, v55.y.RepairerConfig_Mv_CardDownLevel_Int, 0) == 1) {
                intent.putExtra("Ksnsupload_type", 26);
            } else {
                intent.putExtra("Ksnsupload_type", 2);
            }
        }
        oq4.l.w((MMActivity) activity, ".plugin.sns.ui.SnsUploadUI", intent, 1001, new i2());
    }

    public static String d(iv0.r rVar) {
        String str = rVar.f272620t;
        if (!x8.K0(str)) {
            return str;
        }
        int i16 = rVar.f272607d;
        return i16 != 4 ? i16 != 5 ? str : "wx482a4001c37e2b74" : "wx485a97c844086dc9";
    }

    public static String e(iv0.r rVar) {
        int i16 = rVar.f272607d;
        if (i16 != 0 && i16 != 1) {
            if (i16 == 4) {
                return a3.f181960a.getString(R.string.j2z);
            }
            if (i16 == 5) {
                return a3.f181960a.getString(R.string.i_j);
            }
            if (i16 != 8) {
                return a3.f181960a.getString(R.string.bnx);
            }
        }
        return a3.f181960a.getString(R.string.jcz);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0088 A[PHI: r5
  0x0088: PHI (r5v5 java.lang.String) = (r5v4 java.lang.String), (r5v6 java.lang.String), (r5v7 java.lang.String) binds: [B:85:0x0085, B:82:0x0080, B:79:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String f(iv0.r r5) {
        /*
            java.lang.String r0 = r5.f272618r
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.String r1 = ""
            if (r0 != 0) goto L9
            r0 = r1
        L9:
            ia3.b r2 = da3.o2.da()
            java.lang.String r3 = pa3.c.a(r5)
            ia3.a r2 = r2.x0(r3)
            if (r2 != 0) goto L1e
            boolean r2 = com.tencent.mm.vfs.w6.k(r0)
            if (r2 == 0) goto L1e
            return r0
        L1e:
            java.lang.String r0 = r5.f272608e
            r2 = 1
            java.lang.String r0 = pa3.c.e(r0, r2)
            boolean r3 = com.tencent.mm.vfs.w6.k(r0)
            if (r3 != 0) goto Lcb
            int r3 = r5.f272607d
            r4 = 0
            if (r3 == 0) goto Lb6
            r2 = 4
            if (r3 == r2) goto L8b
            r2 = 5
            if (r3 == r2) goto L83
            r2 = 6
            if (r3 == r2) goto L7e
            r2 = 7
            if (r3 == r2) goto L79
            r2 = 10
            if (r3 == r2) goto L79
            r2 = 11
            if (r3 == r2) goto L79
            cw3.f0 r1 = cw3.q0.c()
            if (r1 == 0) goto Lcb
            wq4.q84 r0 = new wq4.q84
            r0.<init>()
            java.lang.String r1 = r5.f272623w
            r0.f408099d = r1
            java.lang.String r1 = r5.f272613m
            r0.f408104i = r1
            int r5 = r5.f272621u
            r0.f408106m = r5
            r0.f408102g = r1
            java.lang.Class<r90.t4> r5 = r90.t4.class
            bv4.m r5 = bv4.n0.c(r5)
            r90.t4 r5 = (r90.t4) r5
            q90.b5 r5 = (q90.b5) r5
            r5.getClass()
            java.lang.String r5 = "getSnsDirectThumbPath"
            java.lang.String r1 = "com.tencent.mm.feature.sns.SnsUtilService"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r1)
            java.lang.String r0 = com.tencent.mm.plugin.sns.model.i1.t(r0)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r1)
            goto Lcb
        L79:
            java.lang.String r5 = r5.f272618r
            if (r5 != 0) goto L88
            goto L89
        L7e:
            java.lang.String r5 = r5.f272618r
            if (r5 != 0) goto L88
            goto L89
        L83:
            java.lang.String r5 = r5.f272618r
            if (r5 != 0) goto L88
            goto L89
        L88:
            r1 = r5
        L89:
            r0 = r1
            goto Lcb
        L8b:
            com.tencent.mm.autogen.events.MusicActionEvent r0 = new com.tencent.mm.autogen.events.MusicActionEvent
            r0.<init>()
            r1 = 12
            dl.fk r2 = r0.f51854g
            r2.f212806a = r1
            java.lang.String r1 = r5.f272613m
            r2.f212812g = r1
            r0.e()
            dl.gk r0 = r0.f51855h
            java.lang.String r0 = r0.f212936e
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r1 == 0) goto La9
            java.lang.String r0 = r5.f272618r
        La9:
            boolean r1 = com.tencent.mm.vfs.w6.k(r0)
            if (r1 != 0) goto Lcb
            java.lang.String r5 = r5.f272608e
            java.lang.String r0 = pa3.c.e(r5, r4)
            goto Lcb
        Lb6:
            java.lang.Class<p53.t0> r0 = p53.t0.class
            bv4.m r0 = bv4.n0.c(r0)
            p53.t0 r0 = (p53.t0) r0
            g73.f r1 = new g73.f
            r1.<init>()
            java.lang.String r5 = r5.f272618r
            y40.b r0 = (y40.b) r0
            java.lang.String r0 = r0.Ra(r1, r5, r2, r4)
        Lcb:
            java.lang.String r5 = "real album path = %s"
            java.lang.Object[] r1 = new java.lang.Object[]{r0}
            java.lang.String r2 = "MicroMsg.Music.MusicUtil"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r5, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: da3.j2.f(iv0.r):java.lang.String");
    }

    public static void g(String str, String str2, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.MusicUtil", "gotoAppbrand(), appId:%s, appUserName:%s, pkgType:%d", str, str2, Integer.valueOf(i16));
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213343h = str;
        jxVar.f213344i = -1;
        jxVar.f213338c = i16;
        jxVar.f213336a = str2;
        jxVar.f213339d = u51.s.CTRL_INDEX;
        if (i16 == 1) {
            jxVar.f213348m = true;
        }
        startAppBrandUIFromOuterEvent.e();
    }

    public static boolean h(b8 b8Var) {
        return (x8.K0(b8Var.field_songWapLinkUrl) && x8.K0(b8Var.field_songWebUrl) && x8.K0(b8Var.field_songWifiUrl)) ? false : true;
    }

    public static final boolean i(String str) {
        return kotlin.jvm.internal.o.b("wx5aa333606550dfd5", str);
    }

    public static com.tencent.mm.ui.widget.dialog.g0 j(Context context, int i16) {
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(context);
        f0Var.g(R.string.yv);
        f0Var.d(i16);
        f0Var.f(R.string.l_e);
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.E = null;
        aVar.A = true;
        com.tencent.mm.ui.widget.dialog.g0 g0VarA = f0Var.a();
        g0VarA.show();
        return g0VarA;
    }
}
