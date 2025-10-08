package com.tencent.mm.plugin.webview.stub;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import bu0.a1;
import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.app.p7;
import com.tencent.mm.autogen.events.NotifyStartWebViewParamsEvent;
import com.tencent.mm.autogen.mmdata.rpt.ChatImageWebSearchActionStruct;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.plugin.webview.ui.tools.z4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import com.tencent.mm.ui.MMFragment;
import dl.yl;
import java.util.HashMap;
import java.util.HashSet;
import mh4.c1;
import mh4.e3;
import nt0.b2;
import qo4.r1;
import r53.i3;
import rg0.j1;
import tq4.rf;
import tw4.u7;

/* loaded from: classes7.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f173515d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f173516e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f173517f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f173518g;

    public t(s sVar, int i16, Bundle bundle, int i17) {
        this.f173518g = sVar;
        this.f173515d = i16;
        this.f173516e = bundle;
        this.f173517f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        p3 p3VarX;
        int i16 = this.f173517f;
        Bundle bundle = this.f173516e;
        s sVar = this.f173518g;
        int i17 = this.f173515d;
        if (i17 == 20) {
            bundle.setClassLoader(t.class.getClassLoader());
            h8.a(i16).f175440n = bundle.getBundle("jsapiargs");
            String str = (String) bundle.getCharSequence("bizofstartfrom");
            Bundle bundle2 = bundle.getBundle("startwebviewparams");
            if (str != null && bundle2 != null) {
                NotifyStartWebViewParamsEvent notifyStartWebViewParamsEvent = new NotifyStartWebViewParamsEvent();
                yl ylVar = notifyStartWebViewParamsEvent.f51899g;
                ylVar.f214657a = str;
                ylVar.f214658b = bundle2;
                notifyStartWebViewParamsEvent.e();
            }
            sVar.f173512d.f173443w = bundle.getInt("screen_orientation", -1);
        }
        if (i17 == 21) {
            h8.a(i16).s6().putAll(bundle);
            return;
        }
        boolean z16 = false;
        if (i17 == 29) {
            String string = bundle.getString("srcUsername");
            x2.Ka().getClass();
            if (!x8.K0(string) && bu0.z.k(string)) {
                vj.o oVarB = bu0.z.b(string);
                if (oVarB.K0(false) != null && oVarB.K0(false).d() != null && !x8.K0(oVarB.G0()) && (p3VarX = ((u1) ((i3) j1.s(i3.class))).ga().x(oVarB.G0())) != null && p3VarX.l1().equals(string) && p3VarX.g1() > 0) {
                    ((u1) ((i3) j1.s(i3.class))).ga().d0(oVarB.G0());
                }
                Cursor cursorP3 = ((u1) ((i3) j1.s(i3.class))).Ka().p3(string);
                cursorP3.moveToFirst();
                while (!cursorP3.isAfterLast()) {
                    i8 i8Var = new i8();
                    i8Var.convertFrom(cursorP3);
                    i8Var.C1(4);
                    cursorP3.moveToNext();
                    z16 = true;
                }
                cursorP3.close();
                if (z16) {
                    ((u1) ((i3) j1.s(i3.class))).ga().d0(string);
                    ((u1) ((i3) j1.s(i3.class))).Ka().Mb(string);
                }
            }
            x2.Ka().getClass();
            if (!x8.K0(string) && bu0.z.k(string)) {
                ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).f60610b = string;
                ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).e();
            }
            x2.Ca().getClass();
            if (!x8.K0(string) && bu0.z.k(string)) {
                a1 a1VarCa = x2.Ca();
                a1VarCa.getClass();
                ((rd5.t0) rd5.t0.f344539d).g(new bu0.y0(a1VarCa, null, string, null, 0));
                return;
            }
            return;
        }
        if (i17 == 30) {
            String string2 = bundle.getString("srcUsername");
            x2.Ka().getClass();
            if (!x8.K0(string2) && bu0.z.k(string2)) {
                ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).f60610b = "";
            }
            x2.Ca().getClass();
            if (!x8.K0(string2) && bu0.z.k(string2)) {
                a1 a1VarCa2 = x2.Ca();
                a1VarCa2.getClass();
                ((rd5.t0) rd5.t0.f344539d).g(new bu0.z0(a1VarCa2, null, string2));
                return;
            }
            return;
        }
        if (i17 == 53) {
            if (Boolean.valueOf(bundle.getBoolean("web_search_data_ui_image_path_use_circle_to_search")).booleanValue()) {
                HashMap map = new HashMap();
                String string3 = bundle.getString("web_search_data_ui_image_path");
                String string4 = bundle.getString("web_search_data_ui_image_path_origin_url");
                map.put("imgPath", string3);
                map.put("sourceUrl", string4);
                ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).da(a3.f181960a, 7, 8, map);
                return;
            }
            c1 c1Var = new c1();
            c1Var.f305043b = sVar.f173512d;
            c1Var.f305048g = bundle.getString("web_search_data_ui_image_path");
            c1Var.f305045d = bundle.getInt("KWebSearchSendDataImagePath_from_source");
            c1Var.f305050i = 83;
            c1Var.f305042a = z4.f177510w;
            z4.f177510w = 0L;
            ((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Ma(c1Var);
            return;
        }
        if (i17 == 54) {
            String string5 = bundle.getString("web_search_data_ui_image_path_origin_url");
            String string6 = bundle.getString("web_search_data_ui_image_path");
            ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
            long jG = es2.n.g(67);
            z4.f177510w = jG;
            String strC = es2.p.c(jG);
            int i18 = (x8.K0(string5) || !(string5.startsWith("http://mp.weixin.qq.com/s?") || string5.startsWith("https://mp.weixin.qq.com/s?") || string5.startsWith("http://mp.weixin.qq.com/s/") || string5.startsWith("https://mp.weixin.qq.com/s/"))) ? 14 : 11;
            ChatImageWebSearchActionStruct chatImageWebSearchActionStruct = new ChatImageWebSearchActionStruct();
            chatImageWebSearchActionStruct.t(strC);
            chatImageWebSearchActionStruct.r("");
            chatImageWebSearchActionStruct.f52909f = i18;
            chatImageWebSearchActionStruct.f52908e = 1;
            chatImageWebSearchActionStruct.f52910g = 83;
            chatImageWebSearchActionStruct.q("");
            chatImageWebSearchActionStruct.p("");
            chatImageWebSearchActionStruct.f52913j = 0;
            chatImageWebSearchActionStruct.s(z2.a(string6));
            chatImageWebSearchActionStruct.f52916m = System.currentTimeMillis();
            chatImageWebSearchActionStruct.k();
            e3.m(chatImageWebSearchActionStruct);
            return;
        }
        switch (i17) {
            case 1:
                WebViewStubService.a(sVar.f173512d, 2, bundle, i16);
                break;
            case 2:
                u7.k(sVar.f173512d, null);
                break;
            case 3:
                Bundle bundle3 = new Bundle();
                bundle3.putInt("stat_scene", 4);
                com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 y0VarA = h8.a(i16);
                if (y0VarA != null) {
                    bundle3.putString("stat_url", y0VarA.o6());
                }
                sVar.f173512d.f173434n.post(new u(sVar, bundle, bundle3));
                break;
            case 4:
                WebViewStubService.a(sVar.f173512d, 3, bundle, i16);
                break;
            case 5:
                int i19 = bundle.getInt("scene_end_type", 0);
                int i26 = bundle.getInt("scene_end_listener_hash_code", -1);
                if (i26 != -1) {
                    ((HashSet) sVar.f173512d.f173442v).add(Integer.valueOf(i26));
                }
                m2.j("MicroMsg.WebViewStubService", "add Scene end, type:[%d] hashCode:[%d], set_size:[%d], before_inc_count[%d]", Integer.valueOf(i19), Integer.valueOf(i26), Integer.valueOf(((HashSet) sVar.f173512d.f173442v).size()), Integer.valueOf(sVar.f173512d.f173433m));
                if (i19 > 0) {
                    sVar.f173512d.f173433m++;
                    m2.j("MicroMsg.WebViewStubService", "real add Scene end, hashCode:[%d]", Integer.valueOf(i26));
                    j1.d().a(233, sVar.f173512d);
                    j1.d().a(673, sVar.f173512d);
                    j1.d().a(i31.i.CTRL_INDEX, sVar.f173512d);
                    break;
                }
                break;
            case 6:
                int i27 = bundle.getInt("scene_end_type", 0);
                int i28 = bundle.getInt("scene_end_listener_hash_code", -1);
                if (i28 != -1) {
                    ((HashSet) sVar.f173512d.f173442v).remove(Integer.valueOf(i28));
                }
                m2.j("MicroMsg.WebViewStubService", "remove Scene end, type:[%d] hashCode:[%d], set_size:[%d], before_dec_count:[%d]", Integer.valueOf(i27), Integer.valueOf(i28), Integer.valueOf(((HashSet) sVar.f173512d.f173442v).size()), Integer.valueOf(sVar.f173512d.f173433m));
                if (i27 > 0) {
                    WebViewStubService webViewStubService = sVar.f173512d;
                    int i29 = webViewStubService.f173433m - 1;
                    webViewStubService.f173433m = i29;
                    if (i29 < 0) {
                        m2.e("MicroMsg.WebViewStubService", "remove Scene end, type:[%d] hashCode:[%d], set size:[%d], unexpected_count[%d]", Integer.valueOf(i27), Integer.valueOf(i28), Integer.valueOf(((HashSet) sVar.f173512d.f173442v).size()), Integer.valueOf(sVar.f173512d.f173433m));
                        sVar.f173512d.f173433m = 0;
                    }
                    WebViewStubService webViewStubService2 = sVar.f173512d;
                    if (webViewStubService2.f173433m <= 0 && ((HashSet) webViewStubService2.f173442v).size() <= 0) {
                        m2.j("MicroMsg.WebViewStubService", "real remove Scene end, hashCode:[%d]", Integer.valueOf(i28));
                        if (j1.a()) {
                            j1.d().s(233, sVar.f173512d);
                            j1.d().s(673, sVar.f173512d);
                            j1.d().s(i31.i.CTRL_INDEX, sVar.f173512d);
                            break;
                        }
                    }
                }
                break;
            case 7:
                Intent intent = new Intent();
                intent.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, 0);
                intent.putExtra("MMActivity.OverrideExitAnimation", R.anim.f34702dd);
                intent.addFlags(268435456);
                r1 r1Var = wi4.a.f392260a;
                WebViewStubService webViewStubService3 = sVar.f173512d;
                ((p7) r1Var).getClass();
                Intent intent2 = new Intent();
                intent2.putExtras(intent.getExtras());
                if (intent.getFlags() != 0) {
                    intent2.addFlags(intent.getFlags());
                }
                String str2 = qo4.x.f338566a;
                if (!b2.X()) {
                    qo4.x.j(webViewStubService3, rf.a());
                    break;
                } else {
                    qo4.x.k(a3.f181960a, rf.a());
                    break;
                }
            case 8:
                Intent intent3 = new Intent();
                intent3.putExtras(bundle);
                intent3.addFlags(268435456);
                r1 r1Var2 = wi4.a.f392260a;
                WebViewStubService webViewStubService4 = sVar.f173512d;
                ((p7) r1Var2).getClass();
                if (webViewStubService4 != null) {
                    Intent intent4 = new Intent();
                    intent4.putExtras(intent3.getExtras());
                    if (intent3.getFlags() != 0) {
                        intent4.addFlags(intent3.getFlags());
                    }
                    oq4.l.j(webViewStubService4, "subapp", ".ui.pluginapp.ContactSearchUI", intent4, null);
                    break;
                }
                break;
            default:
                m2.e("MicroMsg.WebViewStubService", "not support action code:[%d]", Integer.valueOf(i17));
                break;
        }
    }
}
