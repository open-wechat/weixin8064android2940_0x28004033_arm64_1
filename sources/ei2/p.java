package ei2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import kd2.g0;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c0;
import pp2.qa;
import qb2.nc;
import qb2.xc;
import v52.f1;
import wq4.al2;
import wq4.mx3;
import wq4.zg0;
import x52.nl;
import yc2.a1;
import yc2.h0;
import yc2.u1;
import zb5.e0;
import zd2.z0;

/* loaded from: classes9.dex */
public final class p extends UIComponent {

    /* renamed from: d */
    public final ArrayList f221566d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f221567e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f221568f;

    /* renamed from: g */
    public final xc f221569g;

    /* renamed from: h */
    public final String f221570h;

    /* renamed from: i */
    public final g0 f221571i;

    /* renamed from: m */
    public boolean f221572m;

    /* renamed from: n */
    public final wh2.b f221573n;

    /* renamed from: o */
    public boolean f221574o;

    /* renamed from: p */
    public long f221575p;

    /* renamed from: q */
    public long f221576q;

    /* renamed from: r */
    public FinderObject f221577r;

    /* renamed from: s */
    public q2 f221578s;

    /* renamed from: t */
    public final oh5.g f221579t;

    /* renamed from: u */
    public final oh5.g f221580u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AppCompatActivity act) {
        String str;
        super(act);
        kotlin.jvm.internal.o.g(act, "act");
        this.f221566d = new ArrayList();
        String str2 = "";
        this.f221570h = "";
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        this.f221571i = new g0((MMFragmentActivity) activity, 7, 0L, 4, null);
        this.f221572m = true;
        c1 c1VarA = d05.u.f207372a.e(w6.class).a(wh2.b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f221573n = (wh2.b) c1VarA;
        this.f221575p = 3600000L;
        this.f221579t = oh5.h.a(new a(this));
        this.f221580u = oh5.h.a(new b(this));
        xc xcVarA = xc.f335132j.a(getContext().getIntent());
        this.f221569g = xcVarA;
        if (xcVarA != null && (str = xcVarA.f335134a) != null) {
            str2 = str;
        }
        this.f221570h = str2;
    }

    public static final void B3(p pVar, FinderObject finderObject) throws JSONException {
        p pVar2;
        al2 al2VarJ3;
        String string;
        String string2;
        String string3;
        pVar.getClass();
        m2.j("FinderLivePlayTogetherBottomBarUIC", "jumpLiveRoom: feedId=".concat(ah0.v.t(finderObject.getId())), null);
        Intent intent = new Intent();
        Activity context = pVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar != null) {
            al2VarJ3 = jzVar.J3();
            pVar2 = pVar;
        } else {
            pVar2 = pVar;
            al2VarJ3 = null;
        }
        pVar2.f221566d.add(Long.valueOf(finderObject.getId()));
        zg0 zg0Var = new zg0();
        if (al2VarJ3 == null || (string = al2VarJ3.getString(1)) == null) {
            string = "";
        }
        zg0Var.set(0, string);
        if (al2VarJ3 == null || (string2 = al2VarJ3.getString(2)) == null) {
            string2 = "";
        }
        zg0Var.set(1, string2);
        zg0Var.set(2, Boolean.FALSE);
        zg0Var.set(3, -1);
        zg0Var.set(4, -1);
        zg0Var.set(5, 1);
        mx3 mx3Var = new mx3();
        String nickname = finderObject.getNickname();
        if (nickname == null) {
            nickname = "";
        }
        mx3Var.set(2, nickname);
        mx3Var.set(1, Integer.valueOf(al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0));
        zg0Var.set(6, mx3Var);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page_position", 2);
        intent.putExtra("key_chnl_extra", jSONObject.toString());
        BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p(FinderItem.Companion.a(finderObject, 0));
        u1 u1Var = u1.A;
        Activity context2 = pVar.getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        jz jzVar2 = (jz) zVar.a((AppCompatActivity) context2).a(jz.class);
        if (jzVar2 == null || (string3 = Integer.valueOf(jzVar2.f126830m).toString()) == null) {
            string3 = "";
        }
        m2.j("FinderLiveSquareReportUtils", "report21053 pos: 0 actionType: 19 commentscene: " + string3 + " chnlExtra: ", null);
        nl nlVar = nl.f420402a;
        ((h0) ((qa) n0.c(qa.class))).hb(baseFinderFeedP, 0L, u1Var, string3, "", ((Number) ((o32.g) ((oh5.n) nl.D0).getValue()).p()).intValue() == 1 ? baseFinderFeedP.getFeedObject().getFeedObject().getSessionBuffer() : "");
        ((f1) ((e0) n0.c(e0.class))).ma(pVar.getActivity(), intent, c0.d(finderObject), 0, zg0Var, null);
    }

    public static final void C3(p pVar, int i16) throws JSONException {
        pVar.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("entrance_type", 7);
        jSONObject.put("entrance_id", pVar.f221571i.f288470c);
        z0 z0Var = (z0) nc.f334681a.i(z0.class);
        if (z0Var != null) {
            Integer num = z0Var.f444376w;
            Long l16 = z0Var.f444377x;
            String str = z0Var.f444378y;
            if (num != null && l16 != null && str != null) {
                long jLongValue = l16.longValue();
                jSONObject.put("strategy_id", num.intValue());
                jSONObject.put("guide_live_id", jLongValue);
                jSONObject.put("guide_finderusername", str);
            }
        }
        bv4.m mVarC = n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        a1 a1Var = a1.f433727e;
        qa.wf(qaVar, 36L, jSONObject.toString(), null, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object D3(ei2.p r21, boolean r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ei2.p.D3(ei2.p, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void E3(View view, View view2, boolean z16) {
        if (view == null) {
            return;
        }
        view.animate().cancel();
        oh5.g gVar = this.f221580u;
        oh5.g gVar2 = this.f221579t;
        int iIntValue = z16 ? ((Number) ((oh5.n) gVar).getValue()).intValue() : ((Number) ((oh5.n) gVar2).getValue()).intValue();
        int iIntValue2 = z16 ? ((Number) ((oh5.n) gVar2).getValue()).intValue() : ((Number) ((oh5.n) gVar).getValue()).intValue();
        if (z16 && view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLivePlayTogetherBottomBarUIC", "animBtnLayout", "(Landroid/view/View;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLivePlayTogetherBottomBarUIC", "animBtnLayout", "(Landroid/view/View;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        view.animate().withEndAction(new c(z16, view2)).setUpdateListener(new d(view, iIntValue, iIntValue2)).setDuration(300L).start();
    }

    public final void F3() {
        m2.j("FinderLivePlayTogetherBottomBarUIC", "cancelPreload: preloadJob=" + this.f221578s, null);
        q2 q2Var = this.f221578s;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f221578s = null;
    }

    public final void G3() {
        if (!this.f221574o || this.f221575p <= 0) {
            m2.j("FinderLivePlayTogetherBottomBarUIC", "checkPreload: disable preload, needPreload=" + this.f221574o + ", preloadIntervalMs=" + this.f221575p, null);
            return;
        }
        if (this.f221578s != null) {
            m2.j("FinderLivePlayTogetherBottomBarUIC", "checkPreload: has started loop", null);
        } else {
            m2.j("FinderLivePlayTogetherBottomBarUIC", "checkPreload: start check", null);
            this.f221578s = kotlinx.coroutines.l.d(getLifecycleScope(), null, null, new e(this, null), 3, null);
        }
    }

    public final void I3(boolean z16) {
        if (this.f221572m == z16) {
            return;
        }
        m2.j("FinderLivePlayTogetherBottomBarUIC", "onScrollToTop: oldIsTop=" + this.f221572m + ", isTop=" + z16, null);
        this.f221572m = z16;
        E3(findViewById(R.id.s1p), findViewById(R.id.s1q), z16);
        E3(findViewById(R.id.s0u), findViewById(R.id.s0v), z16);
    }

    public final void J3(boolean z16) {
        m2.j("FinderLivePlayTogetherBottomBarUIC", "setNeedPreload: current=" + this.f221574o + ", newNeedPreload=" + z16, null);
        if (this.f221574o == z16) {
            return;
        }
        this.f221574o = z16;
        if (z16) {
            G3();
        } else {
            F3();
        }
    }

    public final void K3() {
        View viewFindViewById = findViewById(R.id.s0h);
        if (viewFindViewById != null && viewFindViewById.getVisibility() == 0) {
            return;
        }
        View viewFindViewById2 = findViewById(R.id.s0h);
        if (viewFindViewById2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLivePlayTogetherBottomBarUIC", "showBottomBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLivePlayTogetherBottomBarUIC", "showBottomBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById3 = findViewById(R.id.s1p);
        if (viewFindViewById3 != null) {
            s65.a1.h(viewFindViewById3, new k(this));
            viewFindViewById3.setOnClickListener(new m(this));
        }
        View viewFindViewById4 = findViewById(R.id.s0u);
        if (viewFindViewById4 != null) {
            nl nlVar = nl.f420402a;
            int i16 = (((Number) nl.I4.p()).intValue() == 1 || !oj.A()) ? 0 : 8;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLivePlayTogetherBottomBarUIC", "showBottomBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById4.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLivePlayTogetherBottomBarUIC", "showBottomBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            s65.a1.h(viewFindViewById4, new n(this));
            viewFindViewById4.setOnClickListener(new o(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        TextView textView = (TextView) findViewById(R.id.s1q);
        h12.f fVar = h12.f.f257991a;
        if (textView != null) {
            fVar.k(textView, 15.0f, true);
        }
        TextView textView2 = (TextView) findViewById(R.id.s0v);
        if (textView2 != null) {
            fVar.k(textView2, 15.0f, true);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        getMainScope();
        ArrayList objectList = this.f221566d;
        wh2.b bVar = this.f221573n;
        bVar.getClass();
        String themeId = this.f221570h;
        kotlin.jvm.internal.o.g(themeId, "themeId");
        kotlin.jvm.internal.o.g(objectList, "objectList");
        m2.j("LiveThemePreloadCacheVM", "storeRandomEnterRoomReadObjects: themeId=" + themeId + ", size=" + objectList.size(), null);
        bVar.f392076m.put(themeId, objectList);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        F3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        G3();
    }
}
