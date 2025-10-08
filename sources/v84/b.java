package v84;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import bv4.n0;
import by1.g;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.ting.FinderProfileReportParams;
import com.tencent.pigeon.ting.OpenTingPageParams;
import com.tencent.pigeon.ting.TingEmbedApi;
import com.tencent.pigeon.ting.TingEmbedCallbackApi;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import f74.k8;
import f74.l7;
import f74.m7;
import f74.u7;
import gf5.jx;
import gf5.vc0;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import iw1.f0;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.o;
import mz.m;
import nz.r;
import oh5.l;
import ph5.c1;
import vj.h9;
import vj.i9;
import vj.la;
import x74.e;
import x74.f;

/* loaded from: classes9.dex */
public final class b implements TingEmbedApi, FlutterPlugin, ActivityAware {

    /* renamed from: g */
    public static TingEmbedCallbackApi f380241g;

    /* renamed from: d */
    public final int f380242d;

    /* renamed from: e */
    public Context f380243e;

    /* renamed from: f */
    public Activity f380244f;

    public b(int i16) {
        this.f380242d = i16;
    }

    @Override // com.tencent.pigeon.ting.TingEmbedApi
    public FinderProfileReportParams getFinderProfileDynamicReportParams() {
        l[] lVarArr = new l[3];
        String strYa = ((g) ((f0) n0.c(f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        lVarArr[0] = new l("behaviour_session_id", strYa);
        ((m) ((r) n0.c(r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        lVarArr[1] = new l("finder_context_id", strC);
        ((m) ((r) n0.c(r.class))).getClass();
        String strD = fx1.b.d();
        lVarArr[2] = new l("finder_tab_context_id", strD != null ? strD : "");
        return new FinderProfileReportParams(c1.j(lVarArr));
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding p06) {
        o.g(p06, "p0");
        this.f380244f = p06.getActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p06) {
        o.g(p06, "p0");
        TingEmbedApi.Companion companion = TingEmbedApi.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingEmbedApi.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
        this.f380243e = p06.getApplicationContext();
        if (this.f380242d == 0) {
            BinaryMessenger binaryMessenger2 = p06.getBinaryMessenger();
            o.f(binaryMessenger2, "getBinaryMessenger(...)");
            f380241g = new TingEmbedCallbackApi(binaryMessenger2, null, 2, null);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        this.f380244f = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p06) {
        o.g(p06, "p0");
        TingEmbedApi.Companion companion = TingEmbedApi.INSTANCE;
        BinaryMessenger binaryMessenger = p06.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        TingEmbedApi.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
        this.f380243e = null;
        if (this.f380242d == 0) {
            f380241g = null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding p06) {
        o.g(p06, "p0");
    }

    @Override // com.tencent.pigeon.ting.TingEmbedApi
    public void openCategoryItem(byte[] categoryItem, byte[] bArr, long j16) {
        String stringExtra;
        Intent intent;
        o.g(categoryItem, "categoryItem");
        int i16 = (int) j16;
        boolean z16 = i16 == 600;
        Activity activity = this.f380244f;
        if (activity == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("finder_username")) == null) {
            stringExtra = "";
        }
        e eVar = new e(null, 0, i16, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
        f fVar = eVar.f421313s;
        fVar.f421321d.put("finderusername", stringExtra);
        fVar.f421320c = z16;
        Context context = this.f380243e;
        if (context != null) {
            h9 h9VarKa = ((k8) ((i9) n0.c(i9.class))).Ka();
            la laVar = la.f383176e;
            u7 u7Var = (u7) h9VarKa;
            try {
                jx from = new jx().parseFrom(categoryItem);
                o.d(from);
                vc0 vc0VarI = vc0.i(i16);
                if (vc0VarI == null) {
                    vc0VarI = vc0.TingScene_UnDefined;
                }
                h9.c(u7Var, context, from, null, laVar, vc0VarI, eVar, null, bArr, null, null, false, 1792, null);
            } catch (Exception unused) {
                m2.e("MicroMsg.TingRouter", "consumeCategoryItemBuffer parse error", null);
            }
        }
    }

    @Override // com.tencent.pigeon.ting.TingEmbedApi
    public void openFinderDiscover(byte[] discoverLineData, String finderUsername, byte[] bArr) {
        o.g(discoverLineData, "discoverLineData");
        o.g(finderUsername, "finderUsername");
        Context context = this.f380243e;
        if (context != null) {
            u7 u7Var = (u7) ((k8) ((i9) n0.c(i9.class))).Ka();
            kotlinx.coroutines.l.d(u7Var, null, null, new l7(u7Var, discoverLineData, finderUsername, bArr, context, null), 3, null);
        }
    }

    @Override // com.tencent.pigeon.ting.TingEmbedApi
    public void openTingPage(String pageUrl, OpenTingPageParams pageParams) {
        o.g(pageUrl, "pageUrl");
        o.g(pageParams, "pageParams");
        Map<String, Object> params = pageParams.getParams();
        Object obj = params != null ? params.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) : null;
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 0;
        m2.j("Finder.FinderTingRouterPlugin_Flutter", "openTingPage scene " + iIntValue + ", pageUrl " + pageUrl, null);
        boolean z16 = iIntValue == 600;
        e eVar = new e(null, 0, iIntValue, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
        eVar.f421313s.f421320c = z16;
        Context context = this.f380243e;
        if (context != null) {
            u7 u7Var = (u7) ((k8) ((i9) n0.c(i9.class))).Ka();
            vc0 vc0VarI = vc0.i(eVar.f421297c);
            m2.j("MicroMsg.TingRouter", "openTingPage enterScene: " + vc0VarI + " pageUrl = " + pageUrl, null);
            if (vc0VarI != null) {
                u7Var.L(vc0VarI);
            }
            x74.l.r(eVar, true, context, null, 8, null);
            kotlinx.coroutines.l.d(u7Var, null, null, new m7(u7Var, pageUrl, context, null), 3, null);
        }
    }

    @Override // com.tencent.pigeon.ting.TingEmbedApi
    public void openTingPageWithNewEngine(String routeName, OpenTingPageParams params) {
        Map mapO;
        o.g(routeName, "routeName");
        o.g(params, "params");
        Context context = this.f380243e;
        if (context != null) {
            h9 h9VarKa = ((k8) ((i9) n0.c(i9.class))).Ka();
            Map<String, Object> params2 = params.getParams();
            if (params2 != null) {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, Object> entry : params2.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    l lVar = (key == null || value == null) ? null : new l(key, value);
                    if (lVar != null) {
                        arrayList.add(lVar);
                    }
                }
                mapO = c1.o(arrayList);
            } else {
                mapO = null;
            }
            ((u7) h9VarKa).E(context, routeName, mapO, null);
        }
    }
}
