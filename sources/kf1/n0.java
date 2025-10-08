package kf1;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Base64;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMusicVideoObject;
import com.tencent.mm.opensdk.modelmsg.WXMusicVipInfo;
import com.tencent.mm.pluginsdk.model.x1;
import com.tencent.mm.pluginsdk.model.y1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import f74.u4;
import gf5.d10;
import gf5.fz;
import gf5.kb0;
import gf5.ux;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import nt0.k2;
import q90.z4;
import r90.s4;
import s44.c1;
import s44.d1;
import vj.b9;
import vz1.d4;
import wq4.v06;

/* loaded from: classes9.dex */
public final class n0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f289056d;

    /* renamed from: e */
    public final /* synthetic */ u0 f289057e;

    /* renamed from: f */
    public final /* synthetic */ Activity f289058f;

    /* renamed from: g */
    public final /* synthetic */ kb0 f289059g;

    /* renamed from: h */
    public final /* synthetic */ byte[] f289060h;

    public n0(long j16, u0 u0Var, Activity activity, kb0 kb0Var, byte[] bArr) {
        this.f289056d = j16;
        this.f289057e = u0Var;
        this.f289058f = activity;
        this.f289059g = kb0Var;
        this.f289060h = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException {
        String str;
        ux from;
        String strEncodeToString;
        String strB;
        String strE;
        String strF;
        String strJ;
        d10 d10VarJ;
        String strD;
        d10 d10VarJ2;
        d10 d10VarJ3;
        d10 d10VarJ4;
        d10 d10VarJ5;
        d10 d10VarJ6;
        d10 d10VarJ7;
        d10 d10VarJ8;
        long j16 = this.f289056d;
        str = "";
        kb0 tingItem = this.f289059g;
        Activity activity = this.f289058f;
        u0 u0Var = this.f289057e;
        if (j16 == 1) {
            lf1.h hVarB = u0Var.b();
            kotlin.jvm.internal.o.f(tingItem, "$tingItem");
            hVarB.getClass();
            kotlin.jvm.internal.o.g(activity, "context");
            Object[] objArr = new Object[2];
            fz fzVarD = tingItem.d();
            objArr[0] = fzVarD != null ? fzVarD.getListenId() : null;
            fz fzVarD2 = tingItem.d();
            objArr[1] = (fzVarD2 == null || (d10VarJ8 = fzVarD2.j()) == null) ? null : d10VarJ8.p();
            m2.j("MicroMsg.BizAudioShareHelper", "shareMusicToChat listenId: %s, songName: %s", objArr);
            fz fzVarD3 = tingItem.d();
            if (!x74.l.j(fzVarD3 != null ? fzVarD3.f240146e : 0)) {
                String strD2 = hVarB.d(tingItem);
                if (strD2 == null) {
                    return;
                }
                String strSa = ((s74.m0) ((qa0.t) bv4.n0.c(qa0.t.class))).sa(u4.d(tingItem));
                Intent intent = new Intent();
                intent.putExtra("Retr_Msg_Type", 2);
                intent.putExtra("Retr_Msg_content", strD2);
                intent.putExtra("Multi_Retr", true);
                intent.putExtra("Retr_go_to_chattingUI", false);
                intent.putExtra("Retr_show_success_tips", true);
                intent.putExtra("Retr_Msg_thumb_path", strSa);
                intent.putExtra("Retr_Msg_thumb_url", u4.d(tingItem));
                oq4.l.v(activity, ".ui.transmit.MsgRetransmitUI", intent, 1001);
                return;
            }
            m2.j("MicroMsg.BizAudioShareHelper", "shareLocalFileToChat fileName: " + tingItem.d().i().b() + ", filePath: " + tingItem.d().i().getFilePath(), null);
            WXMediaMessage wXMediaMessage = new WXMediaMessage(new WXFileObject(tingItem.d().i().getFilePath()));
            wXMediaMessage.title = tingItem.d().i().b();
            SendMessageToWX.Req req = new SendMessageToWX.Req();
            req.scene = 0;
            req.transaction = null;
            req.message = wXMediaMessage;
            Bundle bundle = new Bundle();
            req.toBundle(bundle);
            bundle.putInt(ConstantsAPI.SDK_VERSION, Build.SDK_INT);
            bundle.putString(ConstantsAPI.APP_PACKAGE, "com.tencent.mm.openapi");
            bundle.putString("SendAppMessageWrapper_AppId", "");
            bundle.putBoolean("SendAppMessageWrapper_NoNeedStayInWeixin", true);
            Intent intent2 = new Intent();
            intent2.setClassName(activity, "com.tencent.mm.ui.transmit.SendAppMessageWrapperUI");
            intent2.putExtras(bundle);
            Intent intent3 = new Intent();
            intent3.setClassName(activity, "com.tencent.mm.ui.transmit.SelectConversationUI");
            intent3.putExtra("Select_Conv_NextStep", intent2);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent3);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/audio/helper/BizAudioShareHelper", "shareLocalFileToChat", "(Landroid/content/Context;Lcom/tencent/wechat/aff/proto/TingItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/audio/helper/BizAudioShareHelper", "shareLocalFileToChat", "(Landroid/content/Context;Lcom/tencent/wechat/aff/proto/TingItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (j16 == 2) {
            lf1.h hVarB2 = u0Var.b();
            kotlin.jvm.internal.o.f(tingItem, "$tingItem");
            hVarB2.getClass();
            kotlin.jvm.internal.o.g(activity, "context");
            fz fzVarD4 = tingItem.d();
            int i16 = fzVarD4 != null ? fzVarD4.f240146e : 0;
            WXMusicVideoObject wXMusicVideoObject = new WXMusicVideoObject();
            wXMusicVideoObject.musicUrl = u4.n(tingItem);
            wXMusicVideoObject.musicDataUrl = u4.m(tingItem);
            wXMusicVideoObject.singerName = u4.c(tingItem);
            fz fzVarD5 = tingItem.d();
            wXMusicVideoObject.songLyric = (fzVarD5 == null || (d10VarJ7 = fzVarD5.j()) == null) ? null : d10VarJ7.g();
            fz fzVarD6 = tingItem.d();
            if (fzVarD6 == null || (d10VarJ6 = fzVarD6.j()) == null || (strB = d10VarJ6.b()) == null) {
                strB = "";
            }
            wXMusicVideoObject.albumName = strB;
            fz fzVarD7 = tingItem.d();
            if (fzVarD7 == null || (d10VarJ5 = fzVarD7.j()) == null || (strE = d10VarJ5.e()) == null) {
                strE = "";
            }
            wXMusicVideoObject.musicGenre = strE;
            fz fzVarD8 = tingItem.d();
            wXMusicVideoObject.issueDate = (fzVarD8 == null || (d10VarJ4 = fzVarD8.j()) == null) ? 0L : d10VarJ4.f239164r;
            fz fzVarD9 = tingItem.d();
            if (fzVarD9 == null || (d10VarJ3 = fzVarD9.j()) == null || (strF = d10VarJ3.f()) == null) {
                strF = "";
            }
            wXMusicVideoObject.identification = strF;
            wXMusicVideoObject.duration = u4.e(tingItem);
            WXMusicVipInfo wXMusicVipInfo = new WXMusicVipInfo();
            fz fzVarD10 = tingItem.d();
            if (fzVarD10 == null || (d10VarJ2 = fzVarD10.j()) == null || (strJ = d10VarJ2.j()) == null) {
                strJ = "";
            }
            wXMusicVipInfo.musicId = strJ;
            wXMusicVideoObject.musicVipInfo = wXMusicVipInfo;
            String str2 = wXMusicVideoObject.musicUrl;
            if (((str2 == null || str2.length() == 0) ? 1 : 0) != 0) {
                wXMusicVideoObject.musicUrl = f74.m.f226834b;
            }
            WXMediaMessage wXMediaMessage2 = new WXMediaMessage();
            wXMediaMessage2.mediaObject = wXMusicVideoObject;
            wXMediaMessage2.title = u4.j(tingItem);
            wXMediaMessage2.description = wXMusicVideoObject.singerName;
            wXMediaMessage2.thumbData = null;
            fz fzVarD11 = tingItem.d();
            if (fzVarD11 != null && (d10VarJ = fzVarD11.j()) != null && (strD = d10VarJ.d()) != null) {
                str = strD;
            }
            wXMediaMessage2.messageExt = str;
            Intent intent4 = new Intent();
            Bundle bundle2 = new Bundle();
            u4.d(tingItem);
            String str3 = wXMusicVideoObject.musicVipInfo.musicId;
            SendMessageToWX.Req req2 = new SendMessageToWX.Req();
            req2.message = wXMediaMessage2;
            req2.toBundle(bundle2);
            intent4.putExtra("Ksnsupload_timeline", bundle2);
            if (x74.l.l(i16)) {
                intent4.putExtra("Ksnsupload_appid", u4.a(tingItem));
            }
            intent4.putExtra("music_mv_cover_url", u4.d(tingItem));
            intent4.putExtra("Ksnsupload_musicid", tingItem.d().getListenId());
            intent4.putExtra("Ksnsupload_appname", a3.f181960a.getString(R.string.n3t));
            String strA = k2.a("music_player");
            k2.d().c(strA, true).i("prePublishId", "music_player");
            intent4.putExtra("reportSessionId", strA);
            intent4.putExtra("Ksnsupload_music_share_object_xml", ((tv0.r) ((z4) ((s4) bv4.n0.c(s4.class))).aa(hVarB2.c(tingItem))).a());
            intent4.putExtra("Ksnsupload_type", 37);
            intent4.putExtra("need_result", true);
            intent4.putExtra("Ksnsupload_source", 1);
            oq4.l.v(activity, ".plugin.sns.ui.SnsUploadUI", intent4, 1002);
            return;
        }
        if (j16 == 3) {
            lf1.h hVarB3 = u0Var.b();
            kotlin.jvm.internal.o.f(tingItem, "$tingItem");
            hVarB3.getClass();
            kotlin.jvm.internal.o.g(activity, "context");
            fz fzVarD12 = tingItem.d();
            if (!x74.l.j(fzVarD12 != null ? fzVarD12.f240146e : 0)) {
                ((s74.m0) ((qa0.t) bv4.n0.c(qa0.t.class))).fa(u4.d(tingItem), new lf1.e(tingItem, activity, hVarB3));
                return;
            }
            m2.j("MicroMsg.BizAudioShareHelper", "favLocalFile fileName: " + tingItem.d().i().b() + ", filePath: " + tingItem.d().i().getFilePath(), null);
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            doFavoriteEvent.f51437g.f212565i = activity;
            d4 d4Var = (d4) bv4.n0.c(d4.class);
            String filePath = tingItem.d().i().getFilePath();
            String strB2 = tingItem.d().i().b();
            ((y1) d4Var).getClass();
            x1.i(doFavoriteEvent, 36, filePath, strB2, "", true);
            ah0.v.V(new lf1.d(doFavoriteEvent));
            return;
        }
        if (j16 == 4) {
            try {
                from = new ux().parseFrom(this.f289060h);
            } catch (Exception unused) {
                from = null;
            }
            lf1.h hVarB4 = u0Var.b();
            kotlin.jvm.internal.o.f(tingItem, "$tingItem");
            hVarB4.getClass();
            kotlin.jvm.internal.o.g(activity, "activity");
            if (from == null) {
                m2.e("MicroMsg.BizAudioShareHelper", "setMusicToStatus commentInfo is null", null);
                return;
            }
            try {
                v06 v06Var = new v06();
                fz fzVarD13 = tingItem.d();
                v06Var.f412142d = fzVarD13 != null ? fzVarD13.getListenId() : null;
                v06Var.f412143e = from.hasFieldNumber(206) ? from.L : "";
                strEncodeToString = Base64.encodeToString(v06Var.toByteArray(), 2);
                kotlin.jvm.internal.o.d(strEncodeToString);
            } catch (Exception e16) {
                m2.e("MicroMsg.BizAudioShareHelper", "getStatusFooterJumpListen exp: " + e16.getMessage(), null);
                strEncodeToString = "";
            }
            if (wk5.n0.K(strEncodeToString)) {
                m2.e("MicroMsg.BizAudioShareHelper", "statusFooterJumpListen is null", null);
                return;
            }
            e64.j0 j0Var = new e64.j0();
            j0Var.f219189d = "15";
            j0Var.f219192g = strEncodeToString;
            List listK = ph5.c0.k(j0Var);
            if (tingItem.d().f240146e == 1) {
                fz fzVarD14 = tingItem.d();
                if (fzVarD14 != null && fzVarD14.hasFieldNumber(106)) {
                    fz fzVarD15 = tingItem.d();
                    if ((fzVarD15 != null ? fzVarD15.j() : null) != null) {
                        e64.j0 j0Var2 = new e64.j0();
                        j0Var2.f219189d = "1";
                        j0Var2.f219191f = ((fb3.e) ((b9) bv4.n0.c(b9.class))).aa(tingItem);
                        listK.add(j0Var2);
                    }
                }
            }
            e64.j0 j0Var3 = new e64.j0();
            j0Var3.f219189d = "3";
            j0Var3.f219191f = "https://support.weixin.qq.com/security/readtemplate?t=w_security_center_website/upgrade&scene=1#wechat_redirect";
            listK.add(j0Var3);
            ja0.g0 g0Var = (ja0.g0) bv4.n0.c(ja0.g0.class);
            c1 c1Var = new c1();
            c1Var.b(from.hasFieldNumber(205) ? from.K : "");
            String strMa = ((s74.m0) ((qa0.t) bv4.n0.c(qa0.t.class))).ma(u4.d(tingItem));
            d1 d1Var = c1Var.f351811a;
            d1Var.f218981e = strMa;
            c1Var.f("listen@inner");
            c1Var.g(from.hasFieldNumber(204) ? from.f245142J : "");
            c1Var.e(from.hasFieldNumber(203) ? from.I : "");
            c1Var.h(from.hasFieldNumber(201) ? from.H : "");
            c1Var.c(listK);
            d1Var.f218983g = false;
            ((StatusThirdShareFeatureService) g0Var).ma(activity, 1003, d1Var);
        }
    }
}
