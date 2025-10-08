package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.lg1;
import wq4.su1;

/* loaded from: classes3.dex */
public final class rg0 extends i {

    /* renamed from: p */
    public final String f108099p;

    /* renamed from: q */
    public lg1 f108100q;

    /* renamed from: r */
    public int f108101r;

    /* renamed from: s */
    public final View f108102s;

    /* renamed from: t */
    public final View f108103t;

    /* renamed from: u */
    public final View f108104u;

    /* renamed from: v */
    public su1 f108105v;

    /* renamed from: w */
    public oc2.k f108106w;

    /* renamed from: x */
    public boolean f108107x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rg0(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108099p = "Finder.FinderLiveVisitorMusicPlugin";
        root.setOnClickListener(new ng0(this, root));
        View viewFindViewById = root.findViewById(R.id.qfa);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f108102s = viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.d16);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f108103t = viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.qf_);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f108104u = viewFindViewById3;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        this.f108100q = null;
        this.f108101r = 0;
        this.f108107x = false;
        oc2.k kVar = this.f108106w;
        if (kVar != null) {
            kVar.a();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void s1() {
        qb2.dd ddVarJ;
        StringBuilder sb6 = new StringBuilder("SEI music info curBgmPlayingInfo:");
        lg1 lg1Var = this.f108100q;
        sb6.append(lg1Var != null ? qb2.q.h(lg1Var) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f108099p, sb6.toString(), null);
        lg1 lg1Var2 = this.f108100q;
        if (lg1Var2 == null || (ddVarJ = qb2.nc.f334681a.j(R0())) == null) {
            return;
        }
        long j16 = ((zd2.x0) S0().a(zd2.x0.class)).f444317q.getLong(0);
        byte[] bArr = ((zd2.x0) S0().a(zd2.x0.class)).f444314n;
        Context context = this.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "<get-context>(...)");
        ((qb2.e4) ddVarJ).L(j16, bArr, np2.c.e(context), ((zd2.x0) S0().a(zd2.x0.class)).f444313m, 2, ph5.b0.c(lg1Var2), new qg0(this));
    }

    public final void t1(int i16, boolean z16, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("listen_source_type", z16 ? 1 : 2);
        jSONObject.put("base_listenid", str);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.X1, strR, 0L, null, null, null, null, null, 252, null);
    }

    public final void u1(boolean z16) {
        View view = this.f108102s;
        int i16 = z16 ^ true ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorMusicPlugin", "updateMusicIcon", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorMusicPlugin", "updateMusicIcon", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f108103t;
        int i17 = z16 ^ true ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorMusicPlugin", "updateMusicIcon", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorMusicPlugin", "updateMusicIcon", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f108104u;
        int i18 = z16 ? 0 : 8;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Integer.valueOf(i18));
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorMusicPlugin", "updateMusicIcon", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorMusicPlugin", "updateMusicIcon", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
