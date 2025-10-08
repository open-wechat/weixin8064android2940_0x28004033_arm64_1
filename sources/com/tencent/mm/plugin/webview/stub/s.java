package com.tencent.mm.plugin.webview.stub;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.SparseArray;
import com.tencent.luggage.sdk.launching.ActivityStarterIpcDelegate;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.app.p7;
import com.tencent.mm.autogen.events.CancelRecogImageFileEvent;
import com.tencent.mm.autogen.events.DeleteFavoriteEvent;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.autogen.events.FTSEmojiDownloadedEvent;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.autogen.events.GetJDUrlEvent;
import com.tencent.mm.autogen.events.ReaderAppOperationEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import com.tencent.mm.autogen.events.SnsfillEventInfoEvent;
import com.tencent.mm.feature.emoji.api.o5;
import com.tencent.mm.feature.emoji.api.z5;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.plugin.webview.model.b1;
import com.tencent.mm.plugin.webview.model.h4;
import com.tencent.mm.plugin.webview.model.j5;
import com.tencent.mm.plugin.webview.model.x5;
import com.tencent.mm.plugin.webview.ui.tools.WebViewStubCallbackWrapper;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.plugin.webview.ui.tools.media.h1;
import com.tencent.mm.pluginsdk.model.x1;
import com.tencent.mm.pluginsdk.model.y1;
import com.tencent.mm.pluginsdk.ui.tools.l8;
import com.tencent.mm.pluginsdk.ui.tools.m8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.x2;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.d4;
import dl.d6;
import dl.dq;
import dl.gx;
import dl.p9;
import dl.pp;
import dl.q9;
import dl.x3;
import dl.y3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import mh4.l2;
import nt0.b2;
import nt0.g9;
import nt0.i2;
import nt0.k2;
import nt0.w1;
import org.json.JSONObject;
import q90.t4;
import qo4.v1;
import r53.i3;
import r90.p4;
import rg0.j1;
import sb0.w2;
import tq4.lf;
import wq4.de5;
import wq4.nh5;
import wq4.oh5;
import wq4.rz2;
import wq4.yn5;
import wq4.zn5;
import xp4.l3;

/* loaded from: classes9.dex */
public class s extends t0 {

    /* renamed from: d */
    public final /* synthetic */ WebViewStubService f173512d;

    public s(WebViewStubService webViewStubService) {
        this.f173512d = webViewStubService;
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void A6(int i16, Bundle bundle) {
        com.tencent.mm.plugin.webview.emojistore.b bVarFa = com.tencent.mm.plugin.webview.modeltools.z.fa();
        bVarFa.getClass();
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            map.put(str, bundle.get(str));
        }
        if (i16 != 1) {
            m2.s("MicroMsg.emoji.EmojiStoreWebViewLogic", "unknow action:%d", Integer.valueOf(i16));
        } else {
            bVarFa.c(map);
        }
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public boolean Ca(String str) {
        return b2.H(str);
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void Ed(Intent intent) {
        Intent intent2 = new Intent(this.f173512d, (Class<?>) WebViewStubProxyUI.class);
        intent2.putExtra("proxyui_action_code_key", 9);
        intent2.putExtra("proxyui_next_intent_key", intent);
        intent2.setFlags(268435456);
        WebViewStubService webViewStubService = this.f173512d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(webViewStubService, arrayList.toArray(), "com/tencent/mm/plugin/webview/stub/WebViewStubService$1", "gotoSimpleLoginUI", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        webViewStubService.startActivity((Intent) arrayList.get(0));
        ie0.a.f(webViewStubService, "com/tencent/mm/plugin/webview/stub/WebViewStubService$1", "gotoSimpleLoginUI", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void F2() {
        if ((w1.o() & 32768) == 0) {
            Intent intent = new Intent();
            intent.setFlags(268435456);
            intent.addFlags(67108864);
            intent.putExtra("sns_timeline_NeedFirstLoadint", true);
            ((t4) ((p4) bv4.n0.c(p4.class))).Ba(a3.f181960a, intent);
        }
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public String G1(String str) {
        String str2;
        com.tencent.mm.app.plugin.n nVar = (com.tencent.mm.app.plugin.n) ((v1) bv4.n0.c(v1.class));
        nVar.getClass();
        ArrayList arrayListB = com.tencent.mm.pluginsdk.ui.span.b.b(this.f173512d, str);
        if (arrayListB.size() == 0) {
            return str;
        }
        Collections.sort(arrayListB, new com.tencent.mm.app.plugin.m(nVar));
        Iterator it = arrayListB.iterator();
        String string = str;
        while (it.hasNext()) {
            l3 l3Var = (l3) it.next();
            int i16 = l3Var.f426036a;
            int i17 = l3Var.f426037b;
            int i18 = l3Var.f426039d;
            String str3 = i18 != 1 ? i18 != 24 ? i18 != 25 ? null : "<a href=\"%s@tel@\">%s</a>" : "<a href=\"%s@mailto@\">%s</a>" : "<a href=\"%s\">%s</a>";
            if (str3 != null) {
                String strE = l3Var.e();
                if (i18 != 1 || strE.startsWith("http://")) {
                    str2 = String.format(str3, strE.trim(), strE.trim());
                } else {
                    str2 = String.format(str3, "http://" + strE.trim(), strE.trim());
                }
                if (!x8.K0(string) && !x8.K0(str2) && i16 < i17) {
                    StringBuilder sb6 = new StringBuilder();
                    try {
                        sb6.append(string.subSequence(0, i16 + 0));
                        sb6.append(str2);
                        sb6.append(string.subSequence(i17 + 0, string.length()));
                        str2.length();
                        string = sb6.toString();
                    } catch (Exception e16) {
                        m2.e("MicroMsg.QrCodeURLHelper", e16.getMessage(), null);
                        string = "";
                    }
                }
                if (string.length() == 0) {
                    return str;
                }
            }
        }
        return string;
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void G6(String str, String str2, int i16) {
        h8.a(i16).s6().putString(str, str2);
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public boolean H1(long j16, String str, String str2) {
        i8 i8VarCh;
        m2.j("MicroMsg.WebViewStubService", "hasBindNetworkDevice, msgid:" + j16, null);
        if (j16 == Long.MIN_VALUE && str2 == null) {
            return false;
        }
        ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
        d6 d6Var = exDeviceHaveBindNetworkDeviceEvent.f51489g;
        if (j16 != Long.MIN_VALUE) {
            d6Var.f212577a = j16;
            d6Var.f212578b = str;
        }
        if (str2 != null) {
            d6Var.f212579c = str2;
        }
        exDeviceHaveBindNetworkDeviceEvent.e();
        if (exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a) {
            return true;
        }
        if (j1.a() && j16 != Long.MIN_VALUE && (i8VarCh = sn0.g0.ch(str, j16)) != null && i8VarCh.getType() == 49) {
            boolean zE4 = d3.E4(i8VarCh.V0());
            String strJ = i8VarCh.j();
            int iJ0 = i8VarCh.J0();
            if (zE4 && strJ != null && iJ0 == 0) {
                strJ = g9.u(strJ);
            }
            int i16 = rn0.q.u(strJ).f347435i;
            if (i16 == 3) {
                return ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Fa(a3.f181960a, 16L);
            }
            if (i16 == 4) {
                return ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Fa(a3.f181960a, 8L);
            }
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public int He(int i16, int i17) {
        return x8.j1((Integer) j1.u().d().l(i16, null), i17);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01dd  */
    @Override // com.tencent.mm.plugin.webview.stub.v0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean I7(java.lang.String r18, java.lang.String r19, java.lang.String r20, android.os.Bundle r21, android.os.Bundle r22, int r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 607
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.stub.s.I7(java.lang.String, java.lang.String, java.lang.String, android.os.Bundle, android.os.Bundle, int):boolean");
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public String J2(String str) {
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, false, false);
        if (mVarI == null) {
            return null;
        }
        return mVarI.field_packageName;
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public boolean M5(String str) {
        ((com.tencent.mm.app.plugin.n) ((v1) bv4.n0.c(v1.class))).getClass();
        return (str == null || str.length() == 0 || (!str.endsWith("@mailto@") && !str.endsWith("@tel@"))) ? false : true;
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public String Ma(String str) {
        boolean zA = j1.a();
        m2.j("MicroMsg.WebViewStubService", "getDynamicConfigValue, accHasReady = " + zA, null);
        return !zA ? (String) new x(this, 1000L, null, str).a(this.f173512d.f173434n) : ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d(str);
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public int Mb() {
        return x8.q1((Integer) j1.u().d().l(12304, null));
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public e Me(Bundle bundle) {
        boolean zJ;
        m0 m0Var = new m0(null);
        long j16 = bundle.getLong("msg_id", Long.MIN_VALUE);
        String string = bundle.getString("msg_talker");
        String string2 = bundle.getString("sns_local_id");
        int i16 = bundle.getInt("news_svr_id", 0);
        String string3 = bundle.getString("news_svr_tweetid");
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        d4 d4Var = doFavoriteEvent.f51437g;
        if (Long.MIN_VALUE != j16) {
            d4Var.f212563g = bundle.getInt("message_index", 0);
            ((y1) ((vz1.d4) bv4.n0.c(vz1.d4.class))).getClass();
            zJ = x1.j(doFavoriteEvent, j16, string);
        } else if (!x8.K0(string2)) {
            SnsfillEventInfoEvent snsfillEventInfoEvent = new SnsfillEventInfoEvent();
            gx gxVar = snsfillEventInfoEvent.f52192g;
            gxVar.f212969b = string2;
            gxVar.f212970c = doFavoriteEvent;
            gxVar.f212968a = bundle.getString("rawUrl");
            gxVar.getClass();
            snsfillEventInfoEvent.e();
            zJ = snsfillEventInfoEvent.f52193h.f213094a;
        } else {
            if (i16 == 0) {
                m0Var.f173491e = true;
                return m0Var;
            }
            ReaderAppOperationEvent readerAppOperationEvent = new ReaderAppOperationEvent();
            pp ppVar = readerAppOperationEvent.f51994g;
            ppVar.f213862a = 3;
            ppVar.f213863b = doFavoriteEvent;
            ppVar.f213864c = i16;
            ppVar.f213865d = string3;
            readerAppOperationEvent.e();
            zJ = readerAppOperationEvent.f51995h.f213940a;
        }
        if (zJ) {
            String string4 = bundle.getString("prePublishId");
            boolean z16 = x8.f182599a;
            if (string4 == null) {
                string4 = "";
            }
            String strA = k2.a(string4);
            i2 i2VarC = k2.d().c(strA, true);
            i2VarC.i("sendAppMsgScene", 2);
            i2VarC.i("preChatName", bundle.getString("preChatName"));
            i2VarC.i("preMsgIndex", Integer.valueOf(bundle.getInt("preMsgIndex")));
            i2VarC.i("prePublishId", string4);
            i2VarC.i("preUsername", bundle.getString("preUsername"));
            i2VarC.i("getA8KeyScene", bundle.getString("getA8KeyScene"));
            i2VarC.i("referUrl", bundle.getString("referUrl"));
            Bundle bundle2 = bundle.getBundle("jsapiargs");
            if (bundle2 != null) {
                i2VarC.i("adExtStr", bundle2.getString("key_snsad_statextstr"));
            }
            d4Var.f212564h = strA;
            doFavoriteEvent.e();
        } else {
            if (d4Var.f212568l == 0) {
                d4Var.f212568l = R.string.cak;
            }
            doFavoriteEvent.e();
        }
        m0Var.f173492f = doFavoriteEvent.f51438h.f212683a;
        return m0Var;
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public String N2() {
        GetJDUrlEvent getJDUrlEvent = new GetJDUrlEvent();
        getJDUrlEvent.e();
        return getJDUrlEvent.f51749g.f212700a;
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public boolean N9(String str, boolean z16, Bundle bundle) {
        return ((com.tencent.mm.app.plugin.j) qo4.x1.a()).b(this.f173512d, str, z16, null, bundle);
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void O6(int i16, String str, String str2) {
        WebViewJSSDKFileItem webViewJSSDKFileItemA = h4.a(i16, str, str2);
        webViewJSSDKFileItemA.f172717u = false;
        com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemA);
        com.tencent.mm.plugin.webview.modeltools.z.Ia().c(null, webViewJSSDKFileItemA.f172704e, 5, 0, 0, null);
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public String P8(String str) {
        ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
        String strC = com.tencent.mm.modelavatar.g.c(str, false, false);
        if (!w6.k(strC)) {
            wi4.a.a(new v(this, str));
        }
        return strC;
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public List Pa() {
        com.tencent.mm.plugin.webview.modeltools.j1 j1VarKa;
        if (j1.a()) {
            com.tencent.mm.plugin.webview.modeltools.z.da();
            j1VarKa = com.tencent.mm.plugin.webview.modeltools.z.Ka();
        } else {
            j1VarKa = null;
        }
        if (j1VarKa == null) {
            return new ArrayList();
        }
        m2.j("MicroMsg.WebViewStorage", "delete expired items request  : [%b]", Boolean.valueOf(j1VarKa.execSQL("WebViewHostsFilter", "delete from WebViewHostsFilter where expireTime < " + x8.i1())));
        Cursor cursorK = j1VarKa.f173248d.k(j1VarKa.getTableName(), new String[]{"host"}, null, null, null, null, null, 2);
        HashSet hashSet = new HashSet();
        if (cursorK != null && cursorK.moveToFirst()) {
            do {
                String string = cursorK.getString(0);
                if (!x8.K0(string)) {
                    hashSet.add(string);
                }
            } while (cursorK.moveToNext());
        }
        if (cursorK != null) {
            cursorK.close();
        }
        return new ArrayList(hashSet);
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void Q4(int i16) {
        m2.j("MicroMsg.WebViewStubService", "removeCallback, id = %d", Integer.valueOf(i16));
        WebViewStubService webViewStubService = this.f173512d;
        Iterator it = ((ArrayList) webViewStubService.f173432i).iterator();
        while (it.hasNext()) {
            WebViewStubCallbackWrapper webViewStubCallbackWrapper = (WebViewStubCallbackWrapper) it.next();
            if (webViewStubCallbackWrapper.f173738e == i16) {
                it.remove();
            } else if (!WebViewStubService.b(webViewStubService, webViewStubCallbackWrapper)) {
                it.remove();
            }
        }
        webViewStubService.f173427d.remove(i16);
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public boolean Qd(Bundle bundle) {
        DeleteFavoriteEvent deleteFavoriteEvent = new DeleteFavoriteEvent();
        long j16 = bundle.getLong("fav_local_id", -1L);
        x3 x3Var = deleteFavoriteEvent.f51431g;
        x3Var.f214546a = j16;
        x3Var.f214548c = 12;
        deleteFavoriteEvent.e();
        Long lValueOf = Long.valueOf(x3Var.f214546a);
        y3 y3Var = deleteFavoriteEvent.f51432h;
        m2.j("MicroMsg.WebViewStubService", "do del fav web url, local id %d, result %B", lValueOf, Boolean.valueOf(y3Var.f214624a));
        return y3Var.f214624a;
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void Qe(int i16, Bundle bundle, int i17) {
        m2.j("MicroMsg.WebViewStubService", "edw, invoke, actionCode = %d, binderID = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        this.f173512d.f173434n.post(new t(this, i16, bundle, i17));
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void Ra(int i16) {
        com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 y0VarA = h8.a(i16);
        y0VarA.getClass();
        m2.j("MicroMsg.MsgHandler", "clearSession", null);
        if (h1.f175726c == null) {
            synchronized (h1.class) {
                if (h1.f175726c == null) {
                    Context context = a3.f181960a;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    h1.f175726c = new h1(context, null);
                }
            }
        }
        h1.f175726c.b(y0VarA.f175450s1);
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void Re(z0 z0Var, int i16) {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(z0Var == null ? -1 : z0Var.hashCode());
        objArr[1] = Integer.valueOf(i16);
        m2.j("MicroMsg.WebViewStubService", "addCallback, cb.hash = %d, id = %d", objArr);
        WebViewStubService webViewStubService = this.f173512d;
        ((ArrayList) webViewStubService.f173432i).add(new WebViewStubCallbackWrapper(z0Var, i16));
        h8.a(i16);
        try {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) webViewStubService.f173432i).iterator();
            while (it.hasNext()) {
                WebViewStubCallbackWrapper webViewStubCallbackWrapper = (WebViewStubCallbackWrapper) it.next();
                if (WebViewStubService.b(webViewStubService, webViewStubCallbackWrapper)) {
                    int i17 = webViewStubCallbackWrapper.f173738e;
                } else {
                    arrayList.add(webViewStubCallbackWrapper);
                    m2.e("MicroMsg.WebViewStubService", "removeDeadCallBacker %d is dead, may be crash before, just remove it.", Integer.valueOf(webViewStubCallbackWrapper.f173738e));
                }
            }
            if (x8.L0(arrayList)) {
                return;
            }
            ((ArrayList) webViewStubService.f173432i).remove(arrayList);
        } catch (Exception e16) {
            m2.j("MicroMsg.WebViewStubService", "removeDeadCallBacker ex:%s", e16.getMessage());
        }
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void T7(String str, int[] iArr, int i16, int i17) {
        WebViewStubService webViewStubService = this.f173512d;
        if (webViewStubService.f173429f == null) {
            webViewStubService.f173429f = new HashMap();
            webViewStubService.f173430g.alive();
            webViewStubService.f173431h.alive();
        }
        i2 i2VarC = k2.d().c("basescanui@datacenter", true);
        i2VarC.i("key_basescanui_screen_position", Boolean.TRUE);
        i2VarC.i("key_basescanui_screen_x", Float.valueOf(i16));
        i2VarC.i("key_basescanui_screen_y", Float.valueOf(i17));
        RecogQBarOfImageFileEvent recogQBarOfImageFileEvent = new RecogQBarOfImageFileEvent();
        dq dqVar = recogQBarOfImageFileEvent.f52008g;
        dqVar.f212628b = str;
        dqVar.f212627a = System.currentTimeMillis();
        dqVar.f212632f = 2;
        if (iArr != null && iArr.length > 0) {
            dqVar.f212630d = new HashSet();
            for (int i18 : iArr) {
                dqVar.f212630d.add(Integer.valueOf(i18));
            }
        }
        recogQBarOfImageFileEvent.e();
        webViewStubService.f173429f.put(str, 1);
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public boolean V3(int i16, Bundle bundle) {
        com.tencent.mm.modelsimple.j0 j0Var;
        m2.j("MicroMsg.WebViewStubService", "doScene, type = %d", Integer.valueOf(i16));
        if (i16 != 233) {
            WebViewStubService webViewStubService = this.f173512d;
            if (i16 == 666) {
                if (!j1.a()) {
                    m2.s("MicroMsg.WebViewStubService", "doScene, hasSetUin false", null);
                    return false;
                }
                int i17 = WebViewStubService.B;
                webViewStubService.getClass();
                String string = bundle.getString("emoji_store_jump_url");
                ((com.tencent.mm.feature.emoji.b0) ((o5) bv4.n0.c(o5.class))).getClass();
                ou0.k kVar = new ou0.k(string);
                kVar.f322479f = Integer.valueOf(bundle.getInt("webview_binder_id"));
                return j1.d().h(kVar, 0);
            }
            if (i16 == 673) {
                if (!j1.a()) {
                    m2.s("MicroMsg.WebViewStubService", "doScene, hasSetUin false", null);
                    return false;
                }
                b1 b1Var = new b1(bundle.getString("reading_mode_data_url"), bundle.getString("reading_mode_data_useragent"), bundle.getInt("reading_mode_data_width"), bundle.getInt("reading_mode_data_height"));
                b1Var.f172751f = Integer.valueOf(bundle.getInt("webview_binder_id"));
                return j1.d().h(b1Var, 0);
            }
            if (i16 == 1295) {
                if (!j1.a()) {
                    m2.s("MicroMsg.WebViewStubService", "doScene, hasSetUin false", null);
                    return false;
                }
                if (bundle != null) {
                    String string2 = bundle.getString("ad_report_data_str");
                    if (bv4.n0.c(cw3.y.class) != null) {
                        ((pq3.c) ((cw3.y) bv4.n0.c(cw3.y.class))).aa(13791, string2, (int) x8.i1());
                        return true;
                    }
                }
                return false;
            }
            if (i16 != 2836) {
                m2.e("MicroMsg.WebViewStubService", "doScene fail, invalid type = %d", Integer.valueOf(i16));
                return false;
            }
            if (!j1.a()) {
                m2.s("MicroMsg.WebViewStubService", "doScene, hasSetUin false", null);
                return false;
            }
            int i18 = WebViewStubService.B;
            webViewStubService.getClass();
            String string3 = bundle.getString("service_click_tid");
            long j16 = bundle.getLong("service_click_stime", 0L);
            long j17 = bundle.getLong("service_click_etime", 0L);
            m2.j("MicroMsg.WebViewStubService", "doServiceClick tid = %s, stime = %d, etime = %d", string3, Long.valueOf(j16), Long.valueOf(j17));
            if (string3 == null || string3.length() == 0) {
                m2.e("MicroMsg.WebViewStubService", "doServiceClick fail, tid is null", null);
                return false;
            }
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = new yn5();
            lVar.f66575b = new zn5();
            lVar.f66576c = "/cgi-bin/mmoc-bin/ad/service_click";
            lVar.f66577d = 2836;
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            yn5 yn5Var = (yn5) oVarA.f66620a.f66594a;
            yn5Var.f415366d = string3;
            yn5Var.f415367e = j16;
            yn5Var.f415368f = j17;
            c3.d(oVarA, new j0(webViewStubService), false);
            return true;
        }
        if (!j1.a()) {
            m2.s("MicroMsg.WebViewStubService", "doScene, hasSetUin false", null);
            return false;
        }
        String string4 = bundle.getString("geta8key_data_req_url");
        if (!x8.K0(bundle.getString("k_share_url"))) {
            x5.a(string4, bundle.getString("k_share_url"));
        }
        if (x8.K0(string4)) {
            q20.j jVar = (q20.j) bv4.n0.c(q20.j.class);
            String string5 = bundle.getString("geta8key_data_appid");
            String string6 = bundle.getString("geta8key_data_scope");
            String string7 = bundle.getString("geta8key_data_state");
            int i19 = bundle.getInt("geta8key_session_id", 0);
            ((p20.u) jVar).getClass();
            j0Var = new com.tencent.mm.modelsimple.j0(string5, string6, string7, i19);
        } else {
            q20.j jVar2 = (q20.j) bv4.n0.c(q20.j.class);
            String string8 = bundle.getString("geta8key_data_username");
            int i26 = bundle.getInt("geta8key_data_scene");
            int i27 = bundle.getInt("geta8key_data_reason");
            int i28 = bundle.getInt("geta8key_data_flag");
            String string9 = bundle.getString("geta8key_data_net_type");
            int i29 = bundle.getInt("geta8key_session_id", 0);
            String string10 = bundle.getString("geta8key_data_appid");
            String string11 = bundle.getString("key_function_id");
            int i36 = bundle.getInt("key_wallet_region", 0);
            byte[] byteArray = bundle.getByteArray("k_a8key_cookie");
            ((p20.u) jVar2).getClass();
            com.tencent.mm.modelsimple.j0 j0Var2 = new com.tencent.mm.modelsimple.j0(string4, i27);
            rz2 rz2Var = (rz2) j0Var2.f67210e.f66620a.f66594a;
            rz2Var.f409403d = 2;
            oh5 oh5Var = new oh5();
            oh5Var.f406577d = string4;
            oh5Var.f406578e = true;
            rz2Var.f409408i = oh5Var;
            rz2Var.f409411o = i26;
            rz2Var.f409412p = string8;
            rz2Var.f409415s = i27;
            rz2Var.f409417u = i28;
            rz2Var.f409418v = string9;
            rz2Var.f409421y = i29;
            rz2Var.f409422z = string11;
            rz2Var.A = i36;
            oh5 oh5Var2 = new oh5();
            oh5Var2.f406577d = string10;
            oh5Var2.f406578e = true;
            rz2Var.f409405f = oh5Var2;
            nh5 nh5Var = new nh5();
            nh5Var.d(byteArray);
            rz2Var.B = nh5Var;
            m2.j("MicroMsg.NetSceneGetA8Key", "get a8key reqUrl = %s, username = %s, scene = %d, reason = %d, flag = %d, netType = %s, requestId = %d, appId = %s, functionId = %s, wallentRegion = %d, a8KeyCookie = %s", string4, string8, Integer.valueOf(i26), Integer.valueOf(i27), Integer.valueOf(i28), string9, Integer.valueOf(i29), string10, string11, Integer.valueOf(i36), x8.l(byteArray));
            j0Var = j0Var2;
        }
        j0Var.f67214i = Integer.valueOf(bundle.getInt("webview_binder_id"));
        int i37 = bundle.getInt("geta8key_data_subscene", -1);
        com.tencent.mm.modelbase.o oVar = j0Var.f67210e;
        if (i37 > 0) {
            ((rz2) oVar.f66620a.f66594a).D = i37;
        }
        String string12 = bundle.getString("geta8key_outer_url");
        if (!x8.K0(string12)) {
            ((rz2) oVar.f66620a.f66594a).C = string12;
        }
        return j1.d().h(j0Var, 0);
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void V8(String str, int i16, Bundle bundle) {
        if (!com.tencent.mm.sdk.platformtools.y1.c(str)) {
            Intent intent = new Intent();
            intent.putExtra("Retr_File_Name", str);
            intent.putExtra("Retr_Compress_Type", 0);
            intent.putExtra("Retr_Msg_Type", 0);
            d(intent, bundle);
            intent.addFlags(268435456);
            e(intent, i16);
            return;
        }
        IEmojiInfo iEmojiInfoGa = ((com.tencent.mm.feature.emoji.q0) ((z5) bv4.n0.c(z5.class))).ga(w6.q(str));
        if (iEmojiInfoGa == null || !((EmojiInfo) iEmojiInfoGa).H0()) {
            iEmojiInfoGa = ((com.tencent.mm.feature.emoji.q0) ((z5) bv4.n0.c(z5.class))).ga(((com.tencent.mm.feature.emoji.q0) ((z5) bv4.n0.c(z5.class))).da(a3.f181960a, str));
        }
        int iL = iEmojiInfoGa == null ? 0 : (int) w6.l(((EmojiInfo) iEmojiInfoGa).X0());
        if (iEmojiInfoGa != null) {
            str = ((EmojiInfo) iEmojiInfoGa).X0();
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        boolean z16 = (com.tencent.mm.sdk.platformtools.x.F(str, options) != null && options.outHeight > ho.c.c()) || options.outWidth > ho.c.c();
        if (iL > ho.c.a() || z16) {
            r1 r1Var = new r1(a3.f181960a);
            r1Var.g(this.f173512d.getString(R.string.k21));
            r1Var.a(true);
            r1Var.l(null);
            r1Var.o();
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("Retr_File_Name", iEmojiInfoGa == null ? "" : ((EmojiInfo) iEmojiInfoGa).getMd5());
        intent2.putExtra("Retr_Msg_Type", 5);
        intent2.putExtra("Retr_MsgImgScene", 1);
        d(intent2, bundle);
        intent2.addFlags(268435456);
        e(intent2, i16);
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void Wd(int i16, String str, String str2, String str3, int i17, int i18, Bundle bundle) {
        if (str == null) {
            return;
        }
        final Intent intent = new Intent();
        intent.setClass(a3.f181960a, WebviewScanImageActivity.class);
        intent.setFlags(872415232);
        intent.putExtra("key_string_for_scan", str);
        intent.putExtra("key_string_for_url", str2);
        intent.putExtra("key_string_for_image_url", str3);
        intent.putExtra("key_codetype_for_scan", i17);
        intent.putExtra("key_codeversion_for_scan", i18);
        if (bundle != null) {
            String string = bundle.getString("preUsername");
            String string2 = bundle.getString("preChatName");
            String string3 = bundle.getString("rawUrl");
            intent.putExtra("geta8key_init_request_id", bundle.getInt("geta8key_init_request_id", 0));
            String strA = k2.a("WebviewQrCode");
            i2 i2VarC = k2.d().c(strA, true);
            i2VarC.i("preUsername", string);
            i2VarC.i("preChatName", string2);
            i2VarC.i("url", str2);
            i2VarC.i("Contact_Sub_Scene", Integer.valueOf(!((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).o(str2) ? 6 : 1));
            i2VarC.i("Contact_Scene_Note", str2);
            i2VarC.i("rawUrl", string3);
            intent.putExtra("img_gallery_session_id", strA);
            String string4 = bundle.getString("pre_username");
            if (string4 != null && b2.E(string4)) {
                intent.putExtra("key_string_for_from_username", string4);
            }
            intent.putExtra("key_file_path_for_scan", bundle.getString(x2.f199148q));
            intent.putExtra("key_delete_file_after_deal", true);
        }
        Iterator it = ((ArrayList) this.f173512d.f173432i).iterator();
        z0 z0Var = null;
        while (it.hasNext()) {
            WebViewStubCallbackWrapper webViewStubCallbackWrapper = (WebViewStubCallbackWrapper) it.next();
            if (webViewStubCallbackWrapper != null && webViewStubCallbackWrapper.f173738e == i16) {
                z0Var = webViewStubCallbackWrapper.f173737d;
            }
        }
        Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.webview.stub.s$$a
            @Override // java.lang.Runnable
            public final void run() {
                Context context = a3.f181960a;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/stub/WebViewStubService$1", "lambda$reqDealQBarResult$0", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/webview/stub/WebViewStubService$1", "lambda$reqDealQBarResult$0", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        };
        if (z0Var != null) {
            com.tencent.mm.plugin.webview.ui.tools.z0.e(intent.getExtras(), "webview", ".stub.WebviewScanImageActivity", z0Var, runnable);
        } else {
            runnable.run();
        }
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void c7(int i16) {
        Parcelable parcelable;
        com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 y0VarA = h8.a(i16);
        y0VarA.f175451t = true;
        Iterator it = ((ArrayList) m8.f181330a).iterator();
        while (it.hasNext()) {
            l8 l8Var = (l8) it.next();
            m2.j("MicroMsg.MsgHandler", "onWebViewUIPause, pause plugin = " + l8Var.getName(), null);
            l8Var.b(this.f173512d);
        }
        Bundle bundle = y0VarA.f175440n;
        if (bundle == null || (parcelable = bundle.getParcelable("KSnsAdTag")) == null || !(parcelable instanceof SnsAdClick)) {
            return;
        }
        boolean z16 = x8.f182599a;
        ((SnsAdClick) parcelable).f67328o = SystemClock.elapsedRealtime();
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void cb(int i16) {
        Parcelable parcelable;
        com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 y0VarA = h8.a(i16);
        y0VarA.f175451t = false;
        Iterator it = ((ArrayList) m8.f181330a).iterator();
        while (it.hasNext()) {
            l8 l8Var = (l8) it.next();
            m2.j("MicroMsg.MsgHandler", "onWebViewUIResume, resume plugin = " + l8Var.getName(), null);
            l8Var.a(this.f173512d);
        }
        y0VarA.B = false;
        Bundle bundle = y0VarA.f175440n;
        if (bundle == null || (parcelable = bundle.getParcelable("KSnsAdTag")) == null || !(parcelable instanceof SnsAdClick)) {
            return;
        }
        SnsAdClick snsAdClick = (SnsAdClick) parcelable;
        long j16 = snsAdClick.f67328o;
        if (j16 <= 0) {
            return;
        }
        long j17 = snsAdClick.f67329p;
        boolean z16 = x8.f182599a;
        snsAdClick.f67329p = j17 + (SystemClock.elapsedRealtime() - j16);
        snsAdClick.f67328o = 0L;
    }

    public final void d(Intent intent, Bundle bundle) {
        if (bundle != null) {
            intent.putExtra("serverMsgID", bundle.getString("serverMsgID"));
            intent.putExtra("geta8key_username", bundle.getString("geta8key_username"));
            intent.putExtra("KPublisherReqId", bundle.getString("KPublisherReqId"));
            intent.putExtra("sns_local_id", bundle.getString("sns_local_id"));
        }
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public boolean da() {
        return j1.a();
    }

    public final void e(Intent intent, int i16) {
        ActivityStarterIpcDelegate activityStarterIpcDelegate;
        WebViewStubService webViewStubService = this.f173512d;
        try {
            Iterator it = ((ArrayList) webViewStubService.f173432i).iterator();
            z0 z0Var = null;
            while (it.hasNext()) {
                WebViewStubCallbackWrapper webViewStubCallbackWrapper = (WebViewStubCallbackWrapper) it.next();
                if (webViewStubCallbackWrapper != null && webViewStubCallbackWrapper.f173738e == i16) {
                    z0Var = webViewStubCallbackWrapper.f173737d;
                }
            }
            Bundle bundleF1 = z0Var.f1(302, Bundle.EMPTY);
            bundleF1.setClassLoader(ActivityStarterIpcDelegate.class.getClassLoader());
            activityStarterIpcDelegate = (ActivityStarterIpcDelegate) bundleF1.getParcelable("delegate");
        } catch (Exception e16) {
            m2.e("MicroMsg.WebViewStubService", "startMsgRetransmitUI, try get startActivityIpcDelegate e=%s", e16);
            activityStarterIpcDelegate = null;
        }
        if (activityStarterIpcDelegate == null) {
            ((p7) wi4.a.f392260a).s(intent, webViewStubService);
            return;
        }
        intent.setClassName(webViewStubService, "com.tencent.mm.ui.transmit.MsgRetransmitUI");
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activityStarterIpcDelegate, arrayList.toArray(), "com/tencent/mm/plugin/webview/stub/WebViewStubService$1", "startMsgRetransmitUI", "(Landroid/content/Intent;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activityStarterIpcDelegate.b((Intent) arrayList.get(0));
        ie0.a.f(activityStarterIpcDelegate, "com/tencent/mm/plugin/webview/stub/WebViewStubService$1", "startMsgRetransmitUI", "(Landroid/content/Intent;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public String e2(String str, int i16) {
        if (i16 == 1) {
            return j5.e(str);
        }
        if (i16 != 2) {
            return null;
        }
        return j5.d(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:531:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0578  */
    @Override // com.tencent.mm.plugin.webview.stub.v0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.os.Bundle f1(int r27, android.os.Bundle r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.stub.s.f1(int, android.os.Bundle):android.os.Bundle");
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public int f3() {
        return j1.b().h();
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void favEditTag() {
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        favoriteOperationEvent.f51591g.f212390a = 35;
        favoriteOperationEvent.e();
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void ga(Bundle bundle, int i16) {
        this.f173512d.f173427d.put(i16, bundle);
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void gc(String str) {
        boolean zA = j1.a();
        m2.j("MicroMsg.WebViewStubService", "triggerGetContact, accHasReady = " + zA, null);
        y yVar = new y(this, 1000L, null, str);
        if (zA) {
            yVar.a(null);
        } else {
            yVar.a(this.f173512d.f173434n);
        }
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public String getDisplayName(String str) {
        return ((u1) ((i3) j1.s(i3.class))).fa().n(str, true).k2();
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public String getLanguage() {
        return com.tencent.mm.sdk.platformtools.k2.f(a3.f181960a);
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public boolean gf(String str) {
        oq4.l.g(str);
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public boolean hb(String str) {
        return b2.B(str);
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void hh() {
        Intent intent = new Intent();
        String str = (String) j1.u().d().l(2, null);
        intent.setFlags(268435456);
        intent.putExtra("sns_userName", str);
        intent.addFlags(67108864);
        intent.putExtra("sns_adapter_type", 1);
        j1.u().d().w(68389, Integer.valueOf(x8.j1((Integer) j1.u().d().l(68389, null), 0) + 1));
        intent.setClassName(a3.f181960a, "com.tencent.mm.plugin.sns.ui.SnsTimeLineUserPagerUI");
        WebViewStubService webViewStubService = this.f173512d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(webViewStubService, arrayList.toArray(), "com/tencent/mm/plugin/webview/stub/WebViewStubService$1", "gotoSnsUserUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        webViewStubService.startActivity((Intent) arrayList.get(0));
        ie0.a.f(webViewStubService, "com/tencent/mm/plugin/webview/stub/WebViewStubService$1", "gotoSnsUserUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public String i3(String str) {
        return x5.b(str);
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public int i9() {
        return mq4.f0.f306261a;
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void ic(String str, int i16) {
        new Bundle().putInt("webview_binder_id", i16);
        WebViewStubService.a(this.f173512d, 5, null, i16);
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public boolean isSDCardAvailable() {
        return j1.u().l();
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public boolean j7() {
        return !j1.b().n() || rg0.m.s();
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public boolean j9(int i16) {
        com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 y0VarA = h8.a(i16);
        boolean z16 = y0VarA.f175452u;
        boolean z17 = lf.f366630k;
        if (z16) {
            m2.s("MicroMsg.WebViewStubService", "isBusy(%d), doingFunction = %s", Integer.valueOf(i16), y0VarA.f175453v);
        } else if (z17 && y0VarA.f175454w) {
            m2.j("MicroMsg.WebViewStubService", "isBusy(%d), awaiting proxyUI", Integer.valueOf(i16));
            return true;
        }
        return z16;
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public String jd(String str) {
        qo4.x.m(a3.f181960a, str);
        return "";
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void jh(int i16, int i17) {
        this.f173512d.f173434n.post(new w(this, i16, i17));
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void k8(String str, boolean z16, int i16) {
        com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 y0VarA = h8.a(i16);
        y0VarA.getClass();
        if (x8.K0(str)) {
            return;
        }
        m2.j("MicroMsg.MsgHandler", "addInvokedJsApiFromMenu, functionName = %s, clear isBusy state", str);
        y0VarA.f175452u = false;
        y0VarA.f175439m.add(str);
        if (z16) {
            y0VarA.f175437i.add(str);
        }
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void l1(String str, boolean z16) {
        ((com.tencent.mm.app.plugin.j) qo4.x1.a()).c(this.f173512d, str, z16, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:479:0x017e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [gj4.y2, java.lang.Object[], kotlin.jvm.internal.i] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    @Override // com.tencent.mm.plugin.webview.stub.v0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void lc(int r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 1328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.stub.s.lc(int, boolean):void");
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void m1(String str, int i16) {
        Bundle bundle = new Bundle();
        bundle.putString("proxyui_phone", str);
        WebViewStubService.a(this.f173512d, 8, bundle, i16);
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public Bundle ma(int i16, Bundle bundle) {
        com.tencent.mm.plugin.websearch.r0 r0Var = (com.tencent.mm.plugin.websearch.r0) com.tencent.mm.plugin.webview.modeltools.z.sa();
        r0Var.getClass();
        Bundle bundle2 = new Bundle();
        if (i16 != 2) {
            if (i16 == 4) {
                HashMap map = (HashMap) l2.b(bundle.getInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), bundle.getBoolean("isHomePage"), bundle.getInt("type"));
                bundle2.putString("type", (String) map.get("type"));
                bundle2.putString("isMostSearchBiz", (String) map.get("isMostSearchBiz"));
                bundle2.putString("isLocalSug", (String) map.get("isLocalSug"));
                bundle2.putString("isSug", (String) map.get("isSug"));
                bundle2.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, (String) map.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE));
            } else if (i16 == 6) {
                bundle2.putString("result", mh4.i2.e(bundle.getString("key")));
            } else if (i16 == 7) {
                bundle2.putString("data", r0Var.c(20, 0, true));
            } else if (i16 == 8) {
                HashMap map2 = (HashMap) ((com.tencent.mm.plugin.websearch.d0) ((com.tencent.mm.plugin.websearch.t0) bv4.n0.c(com.tencent.mm.plugin.websearch.t0.class)).Ca()).g(bundle.getString("reqId"));
                bundle2.putInt("requestType", x8.D1((String) map2.get("requestType"), 0));
                bundle2.putString("data", (String) map2.get("data"));
            }
            return bundle2;
        }
        String string = bundle.getString("key");
        bundle2.putString("result", mh4.i2.d(string).toString());
        if ("educationTab".equals(string)) {
            JSONObject jSONObjectD = mh4.i2.d("discoverSearchGuide");
            if (jSONObjectD.optJSONArray("items").length() > 0) {
                bundle2.putString("result_1", jSONObjectD.toString());
            }
        }
        return bundle2;
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public List p3() {
        List<String> listM1 = bu0.x2.Ka().M1(128);
        LinkedList linkedList = new LinkedList();
        for (String str : listM1) {
            if (!bu0.z.j(str)) {
                linkedList.add(str);
            }
        }
        return linkedList;
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public Bundle q6(int i16, Bundle bundle) {
        ft4.f fVarDa;
        com.tencent.mm.plugin.websearch.r0 r0Var = (com.tencent.mm.plugin.websearch.r0) com.tencent.mm.plugin.webview.modeltools.z.sa();
        r0Var.getClass();
        if (i16 == 1) {
            int i17 = bundle.getInt("webview_id");
            r0Var.f171591d.remove(Integer.valueOf(i17));
            mh4.m0 m0Var = r0Var.f171598n;
            if ((!m0Var.f305222a) && !x8.K0(m0Var.f305223b)) {
                tb0.z0 z0Var = (tb0.z0) bv4.n0.c(tb0.z0.class);
                int i18 = m0Var.f305227f;
                String str = m0Var.f305223b;
                boolean z16 = m0Var.f305225d;
                boolean z17 = m0Var.f305224c;
                int i19 = m0Var.f305226e;
                ((w2) z0Var).getClass();
                int i26 = z16 ? 3 : z17 ? 2 : 1;
                ql3.f fVar = ql3.f.INSTANCE;
                Object[] objArr = new Object[5];
                objArr[0] = Integer.valueOf(i18);
                objArr[1] = 1;
                objArr[2] = Integer.valueOf(i26);
                objArr[3] = Integer.valueOf(i19);
                if (str == null) {
                    str = "";
                }
                objArr[4] = str.replace(",", " ");
                fVar.c(12042, objArr);
                m0Var.f305222a = true;
            }
            f60.y yVarGa = ((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).ga();
            if (yVarGa != null && (fVarDa = ((wb3.l0) yVarGa).da()) != null) {
                fVarDa.v(new g60.j());
            }
            m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "activity destroy %d", Integer.valueOf(i17));
        } else if (i16 == 5) {
            String string = bundle.getString("history");
            com.tencent.mm.plugin.fts.d0 d0Var = (com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class));
            if (d0Var.Ra()) {
                SparseArray sparseArray = d0Var.f129200x;
                if (sparseArray.indexOfKey(8) >= 0) {
                    ((es2.w) sparseArray.get(8)).e(string);
                }
            }
        } else if (i16 == 6) {
            ((wa0.u) ((xa0.d0) bv4.n0.c(xa0.d0.class))).fa(bundle.getString("reportString"));
        } else {
            if (i16 == 7) {
                FTSEmojiDownloadedEvent fTSEmojiDownloadedEvent = new FTSEmojiDownloadedEvent();
                p9 p9Var = fTSEmojiDownloadedEvent.f51579g;
                p9Var.f213819a = 3;
                p9Var.f213825g = bundle.getString("md5");
                p9Var.f213820b = bundle.getString("designerId");
                p9Var.f213823e = bundle.getString("aeskey");
                p9Var.f213824f = bundle.getString("encryptUrl");
                p9Var.f213826h = bundle.getString("productId");
                p9Var.f213822d = bundle.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                p9Var.f213821c = bundle.getString("thumbUrl");
                fTSEmojiDownloadedEvent.e();
                q9 q9Var = fTSEmojiDownloadedEvent.f51580h;
                m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "GENERATE_EMOJI_PATH %s", q9Var.f213907a);
                Bundle bundle2 = new Bundle();
                bundle2.putString("emojiPath", q9Var.f213907a);
                return bundle2;
            }
            if (i16 == 8) {
                de5 de5Var = new de5();
                de5Var.f397325t = bundle.getString("reportString");
                j1.d().g(new mh4.u1(de5Var));
            }
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public boolean qh() {
        return bu0.z.d();
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public String r9() {
        return (String) j1.u().d().l(-1535680990, null);
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public int rf(String str) {
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        ((y1) ((vz1.d4) bv4.n0.c(vz1.d4.class))).getClass();
        x1.g(doFavoriteEvent, 1, str);
        doFavoriteEvent.e();
        return doFavoriteEvent.f51438h.f212683a;
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public boolean tg() {
        int iO;
        try {
            iO = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("EnableWebviewScanQRCode"), 1);
        } catch (Exception unused) {
            m2.e("MicroMsg.WebViewStubService", "getIntValFromDynamicConfig parseInt failed, val: EnableWebviewScanQRCode", null);
            iO = 1;
        }
        return iO == 1;
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public boolean w7(String str) {
        boolean zA = j1.a();
        m2.j("MicroMsg.WebViewStubService", "isBizContact, accHasReady = " + zA, null);
        if (zA) {
            return b2.E(str);
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void z5(String str) {
        WebViewStubService webViewStubService = this.f173512d;
        Map map = webViewStubService.f173429f;
        if (map == null || !map.containsKey(str)) {
            m2.e("MicroMsg.WebViewStubService", "%s is not recognizing", str);
            return;
        }
        CancelRecogImageFileEvent cancelRecogImageFileEvent = new CancelRecogImageFileEvent();
        cancelRecogImageFileEvent.f51373g.getClass();
        cancelRecogImageFileEvent.e();
        webViewStubService.f173429f.remove(str);
        w6.h(str);
    }

    @Override // com.tencent.mm.plugin.webview.stub.v0
    public void zh(int i16, List list) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.l(i16, list);
    }
}
