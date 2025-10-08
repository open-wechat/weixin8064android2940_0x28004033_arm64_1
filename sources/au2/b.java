package au2;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import bv4.n0;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.liteapp.storage.LiteAppReferrerInfo;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.wx_extension.v;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import i40.d0;
import i40.g0;
import java.util.HashMap;
import oq4.l;
import rd5.t0;
import vt2.h1;
import vv2.g3;
import vv2.i2;
import vv2.l2;
import vv2.q3;
import vv2.t3;
import vv2.u2;

/* loaded from: classes9.dex */
public class b implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f9287a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f9288b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f9289c;

    public b(f fVar, h1 h1Var, Context context) {
        this.f9289c = fVar;
        this.f9287a = h1Var;
        this.f9288b = context;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, o oVar) {
        com.tencent.mm.protobuf.f fVar;
        int color;
        int color2;
        g3 g3Var;
        if (i16 != 0 || i17 != 0 || (fVar = oVar.f66621b.f66604a) == null) {
            m2.e("MicroMsg.CgiGetLaunchGameInfo", "GetLaunchGameInfo cgi failed, errType = %d, errCode = %d, errMsg = %s, rr.resp = %s", Integer.valueOf(i16), Integer.valueOf(i17), str, oVar.f66621b.f66604a);
            HashMap map = new HashMap();
            map.put("error", "GetLaunchGameInfo cgi failed");
            this.f9287a.a(map);
            return;
        }
        i2 i2Var = (i2) fVar;
        t3 t3Var = i2Var.f386494d;
        if (t3Var == null) {
            m2.e("MicroMsg.CgiGetLaunchGameInfo", "GetLaunchGameInfo cgi fail, gameInfo is null", null);
            HashMap map2 = new HashMap();
            map2.put("error", "GetLaunchGameInfo cgi failed, gameInfo is null");
            this.f9287a.a(map2);
            return;
        }
        m2.j("MicroMsg.CgiGetLaunchGameInfo", "GetLaunchGameInfo cgi success, game appId:%s appName:%s iconUrl:%s", t3Var.f386785d, t3Var.f386786e, t3Var.f386787f);
        int i18 = i2Var.f386495e;
        if (i18 == 1) {
            m2.e("MicroMsg.CgiGetLaunchGameInfo", "GetLaunchGameInfo cgi failed, actionType is error, errMsg: %s", i2Var.f386496f);
            HashMap map3 = new HashMap();
            map3.put("error", i2Var.f386496f);
            f fVar2 = this.f9289c;
            if (fVar2.f9303c == "waapp") {
                map3.put("type", "showAlert");
            } else {
                Context context = this.f9288b;
                String str2 = i2Var.f386496f;
                fVar2.getClass();
                ((t0) t0.f344539d).B(new d(fVar2, context, str2));
            }
            this.f9287a.a(map3);
            return;
        }
        if (i18 == 3) {
            l2 l2Var = i2Var.f386498h;
            if (l2Var == null) {
                m2.e("MicroMsg.CgiGetLaunchGameInfo", "GetLaunchGameInfo cgi fail, actionType is liteApp but info is nil", null);
                HashMap map4 = new HashMap();
                map4.put("error", "GetLaunchGameInfo cgi fail, actionType is liteApp but info is nil");
                this.f9287a.a(map4);
                return;
            }
            f fVar3 = this.f9289c;
            Context context2 = this.f9288b;
            t3 t3Var2 = i2Var.f386494d;
            h1 h1Var = this.f9287a;
            fVar3.getClass();
            d0 d0Var = new d0();
            boolean z16 = l2Var.f386584h;
            boolean z17 = l2Var.f386585i;
            String str3 = l2Var.f386580d;
            d0Var.f266620a = str3;
            d0Var.f266621b = l2Var.f386581e;
            d0Var.f266622c = l2Var.f386582f;
            d0Var.f266623d = Boolean.valueOf(l2Var.f386590q);
            if (l2Var.f386587n) {
                d0Var.f266628i = 1;
            }
            d0Var.f266629j = l2Var.f386588o;
            d0Var.f266625f = l2Var.f386591r;
            String str4 = l2Var.f386586m;
            if (str4 == null || str4.length() <= 0) {
                d0Var.f266634o = R.anim.f34733ea;
                d0Var.f266635p = R.anim.f34736ed;
            } else if (str4.equals("modal")) {
                d0Var.f266634o = R.anim.f34723e0;
                d0Var.f266635p = R.anim.f34724e1;
            } else if (str4.equals(FlattProperty.PROC_PUSH)) {
                d0Var.f266634o = R.anim.f34733ea;
                d0Var.f266635p = R.anim.f34736ed;
            }
            m2.j("MicroMsg.CgiGetLaunchGameInfo", "open liteapp:" + str3 + ", page:" + l2Var.f386581e, null);
            d0Var.f266636q = z16;
            d0Var.f266637r = z17;
            LiteAppReferrerInfo liteAppReferrerInfo = new LiteAppReferrerInfo();
            String str5 = fVar3.f9303c;
            if (str5 == "webview") {
                liteAppReferrerInfo.scene = LiteAppOpenScene.WEBVIEW;
            } else if (str5 == "waapp") {
                liteAppReferrerInfo.scene = LiteAppOpenScene.WAAPP;
            } else if (str5 == "liteapp") {
                liteAppReferrerInfo.scene = LiteAppOpenScene.LITEAPP;
            } else if (str5 == "game") {
                liteAppReferrerInfo.scene = LiteAppOpenScene.GAME;
            } else {
                liteAppReferrerInfo.scene = LiteAppOpenScene.APP;
            }
            d0Var.f266644y = liteAppReferrerInfo;
            ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).de(context2, d0Var, new c(fVar3, str3, t3Var2, h1Var));
            return;
        }
        if (i18 != 4) {
            m2.e("MicroMsg.CgiGetLaunchGameInfo", "GetLaunchGameInfo fail , errType error:%d", Integer.valueOf(i16));
            HashMap map5 = new HashMap();
            map5.put("error", "GetLaunchGameInfo cgi fail, actionType error");
            this.f9287a.a(map5);
            return;
        }
        u2 u2Var = i2Var.f386499i;
        if (u2Var == null) {
            m2.e("MicroMsg.CgiGetLaunchGameInfo", "GetLaunchGameInfo cgi fail, actionType is webview but info is nil", null);
            HashMap map6 = new HashMap();
            map6.put("error", "GetLaunchGameInfo cgi fail, actionType is webview but info is nil");
            this.f9287a.a(map6);
            return;
        }
        f fVar4 = this.f9289c;
        t3 t3Var3 = i2Var.f386494d;
        h1 h1Var2 = this.f9287a;
        fVar4.getClass();
        String str6 = u2Var.f386803d;
        if (x8.K0(str6)) {
            m2.e("MicroMsg.CgiGetLaunchGameInfo", "url is null", null);
            HashMap map7 = new HashMap();
            map7.put("error", "url is null");
            h1Var2.a(map7);
        } else {
            m2.j("MicroMsg.CgiGetLaunchGameInfo", "GetLaunchGameInfo openWebview url: %s", str6);
            String str7 = u2Var.f386807h;
            Uri uri = Uri.parse(str6);
            String queryParameter = uri.getQueryParameter("not_in_game_luggage");
            Bundle bundle = new Bundle();
            if (queryParameter == null) {
                queryParameter = "";
            }
            if (queryParameter.equals("1") || !(uri.getHost() == null || uri.getHost().equals(w9.a(R.string.fxy)))) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", str6);
                l.j(a3.f181960a, "webview", ".ui.tools.WebViewUI", intent, null);
                h1Var2.b(new HashMap());
            } else {
                String str8 = u2Var.f386804e;
                if (x8.K0(str8)) {
                    color = 0;
                } else {
                    try {
                        color = Color.parseColor(str8);
                    } catch (IllegalArgumentException e16) {
                        m2.e("MicroMsg.CgiGetLaunchGameInfo", e16.getMessage(), null);
                        HashMap map8 = new HashMap();
                        map8.put("error", "invalid_color");
                        h1Var2.a(map8);
                    }
                }
                String str9 = u2Var.f386805f;
                String str10 = u2Var.f386808i;
                bundle.putString("rawUrl", str6);
                bundle.putInt("customize_status_bar_color", color);
                bundle.putString("status_bar_style", str9);
                bundle.putString("game_pre_inject_data", str10);
                String str11 = u2Var.f386806g;
                if (x8.K0(str11)) {
                    color2 = 0;
                } else {
                    try {
                        color2 = Color.parseColor(str11);
                    } catch (IllegalArgumentException e17) {
                        m2.e("MicroMsg.CgiGetLaunchGameInfo", e17.getMessage(), null);
                        HashMap map9 = new HashMap();
                        map9.put("error", e17.getMessage());
                        h1Var2.a(map9);
                    }
                }
                bundle.putInt("KHalfScreenBackGroundColor", color2);
                q3 q3Var = u2Var.f386811o;
                if (q3Var != null && (g3Var = q3Var.f386701f) != null) {
                    int i19 = g3Var.f386416d;
                    if (i19 == 1) {
                        bundle.putString("rawUrl", q3Var.f386700e);
                        bundle.putInt("KHalfScreenHeight", g3Var.f386418f);
                        bundle.putFloat("KHalfScreenHeightPercent", -1.0f);
                    } else if (i19 == 2) {
                        bundle.putString("rawUrl", q3Var.f386700e);
                        bundle.putInt("KHalfScreenHeight", 0);
                        bundle.putFloat("KHalfScreenHeightPercent", (float) g3Var.f386417e);
                    }
                }
                if (!x8.K0(str7)) {
                    bundle.putString("game_open_html", str7);
                }
                Intent intent2 = new Intent();
                intent2.putExtras(bundle);
                l.j(a3.f181960a, "webview", ".ui.tools.WebViewUI", intent2, null);
                m2.j("MicroMsg.CgiGetLaunchGameInfo", "openWebview success " + str6, null);
                fVar4.a(4, t3Var3, h1Var2);
            }
        }
    }
}
