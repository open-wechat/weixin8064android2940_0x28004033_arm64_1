package com.tencent.mm.plugin.websearch.ui;

import ah0.v;
import android.R;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.RectF;
import android.os.Bundle;
import android.widget.ImageView;
import com.tencent.mm.autogen.events.SetMPHalfScreenHeightEvent;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.halfscreen.custom.CircleToSearchHalfScreen;
import com.tencent.mm.ui.n9;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import dl.bu;
import eo.r0;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import mh4.l2;
import mh4.v0;
import oh5.g;
import oh5.h;
import oh5.l;
import oi4.a0;
import oi4.b0;
import oi4.c;
import oi4.c0;
import oi4.d0;
import oi4.e;
import oi4.e0;
import oi4.f0;
import oi4.g0;
import oi4.h0;
import oi4.i0;
import oi4.j;
import oi4.j0;
import oi4.k;
import oi4.k0;
import oi4.l0;
import oi4.m0;
import oi4.n0;
import oi4.p;
import oi4.x;
import oi4.y;
import oi4.z;
import org.json.JSONObject;
import p55.d;
import ph5.c1;
import sb0.e3;
import sb0.w1;
import tb0.o0;
import tb0.p0;
import tb0.u0;
import tw4.a;
import xb0.o3;
import xb0.p3;
import yb0.a3;
import yh4.m;
import yh4.n;

@a(7)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/websearch/ui/MMFTSImageRecognitionUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "oi4/a", "oi4/b", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes9.dex */
public final class MMFTSImageRecognitionUI extends MMActivity {
    public static final /* synthetic */ int G = 0;
    public final g A;
    public final g B;
    public final g C;
    public final g D;
    public boolean E;
    public boolean F;

    /* renamed from: e */
    public int f171623e;

    /* renamed from: f */
    public boolean f171624f;

    /* renamed from: g */
    public final g f171625g;

    /* renamed from: h */
    public final g f171626h;

    /* renamed from: i */
    public final g f171627i;

    /* renamed from: m */
    public final g f171628m;

    /* renamed from: n */
    public String f171629n;

    /* renamed from: o */
    public final g f171630o;

    /* renamed from: p */
    public final g f171631p;

    /* renamed from: q */
    public final g f171632q;

    /* renamed from: r */
    public final g f171633r;

    /* renamed from: s */
    public final g f171634s;

    /* renamed from: t */
    public final g f171635t;

    /* renamed from: u */
    public final g f171636u;

    /* renamed from: v */
    public final g f171637v;

    /* renamed from: w */
    public final g f171638w;

    /* renamed from: x */
    public final g f171639x;

    /* renamed from: y */
    public final g f171640y;

    /* renamed from: z */
    public final int f171641z;

    public MMFTSImageRecognitionUI() {
        m mVar = n.f436977e;
        this.f171625g = h.a(b0.f320002d);
        this.f171626h = h.a(new z(this));
        this.f171627i = h.a(a0.f319996d);
        this.f171628m = h.a(new e(this));
        this.f171630o = h.a(new oi4.d(this));
        this.f171631p = h.a(new c(this));
        this.f171632q = h.a(new oi4.h(this));
        this.f171633r = h.a(new e0(this));
        this.f171634s = h.a(new h0(this));
        this.f171635t = h.a(new k(this));
        this.f171636u = h.a(new g0(this));
        this.f171637v = h.a(new f0(this));
        this.f171638w = h.a(new k0(this));
        this.f171639x = h.a(new l0(this));
        this.f171640y = h.a(new c0(this));
        this.f171641z = 41;
        this.A = h.a(new y(this));
        this.B = h.a(new d0(this));
        this.C = h.a(new m0(this));
        this.D = h.a(new n0(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object K6(com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI r5, java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI.K6(com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Map M6(MMFTSImageRecognitionUI mMFTSImageRecognitionUI) {
        return (Map) ((oh5.n) mMFTSImageRecognitionUI.f171632q).getValue();
    }

    public static final void N6(MMFTSImageRecognitionUI mMFTSImageRecognitionUI, String str) throws UnsupportedEncodingException {
        mMFTSImageRecognitionUI.getClass();
        Intent intentA = l2.a();
        intentA.putExtra("key_load_js_without_delay", true);
        intentA.putExtra("webview_bg_color_rsID", R.color.transparent);
        intentA.putExtra("key_back_and_clear_query", true);
        Map mapJ = c1.j(new l("parentSearchID", (String) ((oh5.n) mMFTSImageRecognitionUI.A).getValue()), new l("circleToSearch", "1"), new l("circleToSearchScene", String.valueOf(mMFTSImageRecognitionUI.Q6())), new l("circleToSearchEntrance", String.valueOf(mMFTSImageRecognitionUI.P6())));
        u0 u0Var = (u0) bv4.n0.c(u0.class);
        int iT6 = mMFTSImageRecognitionUI.T6();
        String strB = r0.b(String.valueOf(yh.l0.a(mapJ)), ProtocolPackage.ServerEncoding);
        ((e3) u0Var).getClass();
        int i16 = mMFTSImageRecognitionUI.f171641z;
        Map mapC = l2.c(iT6, false, i16, strB);
        HashMap map = (HashMap) mapC;
        map.put("query", "");
        g gVar = mMFTSImageRecognitionUI.B;
        map.put("sessionId", (String) ((oh5.n) gVar).getValue());
        map.put("subSessionId", (String) ((oh5.n) gVar).getValue());
        map.put("thirdExtParam", r0.b(((JSONObject) ((oh5.n) mMFTSImageRecognitionUI.f171639x).getValue()).toString(), ProtocolPackage.ServerEncoding));
        String strE = l2.e(mapC, 0);
        v0 v0Var = (v0) bv4.n0.c(v0.class);
        int iT62 = mMFTSImageRecognitionUI.T6();
        JSONObject jSONObjectA = yh.l0.a(c1.j(new l("url", strE), new l("initData", str)));
        o.d(jSONObjectA);
        ((w1) v0Var).Ia(iT62, i16, jSONObjectA);
        intentA.putExtra("ftsQuery", "");
        intentA.putExtra("hideSearchCancel", true);
        intentA.putExtra("sessionId", (String) ((oh5.n) gVar).getValue());
        intentA.putExtra("subSessionId", (String) ((oh5.n) gVar).getValue());
        intentA.putExtra("rawUrl", strE);
        intentA.putExtra("ftsbizscene", mMFTSImageRecognitionUI.T6());
        intentA.putExtra("ftsType", i16);
        intentA.putExtra("key_search_icon_and_hint_fix_default", true);
        intentA.putExtra("key_back_btn_type", 2);
        intentA.putExtra("ftsInitToSearch", true);
        intentA.putExtra("hideSearchInput", true);
        intentA.putExtra("hideSearchTitle", true);
        intentA.putExtra("key_circle_search_data", str);
        intentA.putExtra("webview_bg_color_rsID", 0);
        oi4.o oVar = new oi4.o();
        oi4.n nVar = new oi4.n(mMFTSImageRecognitionUI);
        p pVar = new p(mMFTSImageRecognitionUI);
        ((p3) ((a3) bv4.n0.c(a3.class))).getClass();
        int iHashCode = intentA.hashCode();
        intentA.putExtra("key_halfscreen_id", iHashCode);
        intentA.putExtra("INTENT_KEY_HALFSCREEN_ENABLE_DRAG", true);
        intentA.putExtra("INTENT_KEY_HALFSCREEN_BUNDLE", true);
        m45.d.b(intentA, "INTENT_KEY_HALFSCREEN_STATUS_LISTENER", new o3(pVar, iHashCode), new m45.h());
        m45.d.b(intentA, "INTENT_KEY_HALFSCREEN_DRAWER_LISTENER", nVar, new m45.h());
        j15.c cVar = new j15.c();
        cVar.d(intentA);
        j15.d dVar = cVar.f276078a;
        dVar.f276079a = mMFTSImageRecognitionUI;
        cVar.c(false);
        cVar.e(true);
        dVar.f276080b = oVar;
        dVar.f276082d.z(true);
        dVar.f276082d.D(false);
        if (t3.b()) {
            cVar.a("com.tencent.mm.plugin.webview.ui.tools.fts.CircleToSearchWebViewUI");
        } else {
            dVar.getClass();
            dVar.f276081c = "tools";
            cVar.a("com.tencent.mm.plugin.webview.ui.tools.fts.FTSSOSHomeWebViewUI");
        }
        cVar.b(CircleToSearchHalfScreen.class);
        cVar.f();
        mMFTSImageRecognitionUI.f171623e = iHashCode;
    }

    public final void O6() {
        if (!this.f171624f) {
            ((sb0.e) ((p0) bv4.n0.c(p0.class))).sa(Q6(), P6(), o0.f362984g);
        }
        SetMPHalfScreenHeightEvent setMPHalfScreenHeightEvent = new SetMPHalfScreenHeightEvent();
        int i16 = this.f171623e;
        bu buVar = setMPHalfScreenHeightEvent.f52109g;
        buVar.f212441a = i16;
        buVar.f212442b = 0.0f;
        buVar.f212443c = 0.2f;
        setMPHalfScreenHeightEvent.e();
        if (setMPHalfScreenHeightEvent.f52110h.f212517a) {
            return;
        }
        finish();
    }

    public final int P6() {
        return ((Number) ((oh5.n) this.f171631p).getValue()).intValue();
    }

    public final int Q6() {
        return ((Number) ((oh5.n) this.f171630o).getValue()).intValue();
    }

    public final ri4.k R6() {
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(this).a(ri4.k.class);
        o.f(c1VarA, "get(...)");
        return (ri4.k) c1VarA;
    }

    public final ValueAnimator S6() {
        return (ValueAnimator) ((oh5.n) this.f171627i).getValue();
    }

    public final int T6() {
        return ((Number) ((oh5.n) this.f171640y).getValue()).intValue();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        if (this.E) {
            return;
        }
        this.E = true;
        getContentView().post(new j(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return com.tencent.mm.R.layout.e7k;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n9.d(this);
        getWindow().addFlags(134218752);
        getWindow().setNavigationBarColor(-16777216);
        ImageView imageView = (ImageView) ((oh5.n) this.f171626h).getValue();
        ValueAnimator valueAnimatorS6 = S6();
        if (imageView != null && valueAnimatorS6 != null) {
            valueAnimatorS6.addListener(new oi4.l(imageView));
            valueAnimatorS6.addUpdateListener(new oi4.m(imageView, this));
        }
        if (!S6().isStarted() && !S6().isRunning()) {
            v.V(new i0(this));
        }
        String stringExtra = getIntent().getStringExtra("image_url");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f171629n = stringExtra;
        RectF rectF = (RectF) getIntent().getParcelableExtra("image_rect");
        String stringExtra2 = getIntent().getStringExtra("ext_info");
        String str = stringExtra2 == null ? "" : stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("pre_request_key");
        String str2 = stringExtra3 == null ? "" : stringExtra3;
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        String stringExtra4 = getIntent().getStringExtra("scan_query");
        h0Var.f292782d = stringExtra4 != null ? stringExtra4 : "";
        kotlinx.coroutines.l.d(us4.m.b(this), p1.f293216c, null, new x(this, str2, rectF, str, h0Var, null), 2, null);
        ((sb0.e) ((p0) bv4.n0.c(p0.class))).sa(Q6(), P6(), o0.f362983f);
        ((e3) ((u0) bv4.n0.c(u0.class))).getClass();
        l2.o();
        ((IListener) ((oh5.n) this.D).getValue()).alive();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f171624f = true;
        if (!this.F) {
            this.F = true;
            di5.p pVar = (di5.p) ((oh5.n) this.C).getValue();
            if (pVar != null) {
                pVar.invoke("enter", null);
            }
        }
        v.V(new j0(this));
        ((IListener) ((oh5.n) this.D).getValue()).dead();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(ri4.k.class);
    }
}
