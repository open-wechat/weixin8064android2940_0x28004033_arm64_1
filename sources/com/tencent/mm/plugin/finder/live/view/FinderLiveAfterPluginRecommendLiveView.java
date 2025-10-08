package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONObject;
import wq4.al2;
import wq4.jp1;
import wq4.p22;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B\u001d\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0004\b\u000e\u0010\u000fR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\u0012"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveAfterPluginRecommendLiveView;", "Landroid/widget/LinearLayout;", "Lwq4/al2;", "d", "Lwq4/al2;", "getReportObj", "()Lwq4/al2;", "setReportObj", "(Lwq4/al2;)V", "reportObj", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "com/tencent/mm/plugin/finder/live/view/n0", "com/tencent/mm/plugin/finder/live/view/q0", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderLiveAfterPluginRecommendLiveView extends LinearLayout {

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f109381w = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public al2 reportObj;

    /* renamed from: e, reason: collision with root package name */
    public final SimpleLivingCardView f109383e;

    /* renamed from: f, reason: collision with root package name */
    public final SimpleLivingCardView f109384f;

    /* renamed from: g, reason: collision with root package name */
    public final SimpleLivingCardView f109385g;

    /* renamed from: h, reason: collision with root package name */
    public final SimpleLivingCardView f109386h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f109387i;

    /* renamed from: m, reason: collision with root package name */
    public final View f109388m;

    /* renamed from: n, reason: collision with root package name */
    public final ViewGroup f109389n;

    /* renamed from: o, reason: collision with root package name */
    public final ViewGroup f109390o;

    /* renamed from: p, reason: collision with root package name */
    public final RecyclerView f109391p;

    /* renamed from: q, reason: collision with root package name */
    public p22 f109392q;

    /* renamed from: r, reason: collision with root package name */
    public final View f109393r;

    /* renamed from: s, reason: collision with root package name */
    public final View f109394s;

    /* renamed from: t, reason: collision with root package name */
    public y00.i0 f109395t;

    /* renamed from: u, reason: collision with root package name */
    public final q0 f109396u;

    /* renamed from: v, reason: collision with root package name */
    public final List f109397v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveAfterPluginRecommendLiveView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        q0 q0Var = new q0(this);
        this.f109396u = q0Var;
        this.f109397v = new ArrayList();
        View.inflate(context, R.layout.b0m, this);
        View viewFindViewById = findViewById(R.id.icl);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f109383e = (SimpleLivingCardView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f42051ig2);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f109384f = (SimpleLivingCardView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.ifc);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f109385g = (SimpleLivingCardView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.i_j);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f109386h = (SimpleLivingCardView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.opc);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f109387i = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.f43530oe0);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f109388m = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.onq);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        sj.a((TextView) viewFindViewById7);
        View viewFindViewById8 = findViewById(R.id.ihm);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f109389n = (ViewGroup) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.rvp);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f109390o = (ViewGroup) viewFindViewById9;
        this.f109393r = findViewById(R.id.f43295s75);
        this.f109394s = findViewById(R.id.s3w);
        View viewFindViewById10 = findViewById(R.id.rvq);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById10;
        this.f109391p = recyclerView;
        recyclerView.setAdapter(q0Var);
        recyclerView.setLayoutManager(new FinderStaggeredGridLayoutManager(2, 1));
        if (recyclerView.getItemDecorationCount() == 0) {
            Context context2 = getRootView().getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            recyclerView.N(new n0(context2));
        }
        s65.a1.g(recyclerView, new c75.f(new l0(this), new m0(this)));
        s65.a1.h(recyclerView, new c75.g(recyclerView));
    }

    public final void a() {
        String string;
        y00.l0 l0Var = (y00.l0) bv4.n0.c(y00.l0.class);
        Context context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        List feedList = this.f109397v;
        xh0.y yVar = xh0.y.f423703p;
        ((v00.q) l0Var).getClass();
        RecyclerView recyclerView = this.f109391p;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(feedList, "feedList");
        d05.u uVar = d05.u.f207372a;
        ((fg2.s0) uVar.e(vf2.k.class).a(fg2.s0.class)).A3(appCompatActivity);
        jz jzVar = (jz) uVar.c(appCompatActivity).a(jz.class);
        if (jzVar == null || (string = Integer.valueOf(jzVar.f126830m).toString()) == null) {
            string = "";
        }
        fg2.i0 i0Var = new fg2.i0(appCompatActivity, recyclerView, feedList, false, 0, false, false, false, null, yVar, 0, string, 0, false, null, 30192, null);
        i0Var.e(null);
        this.f109395t = i0Var;
        i0Var.f(y00.a.f428569d, 10);
        y00.i0 i0Var2 = this.f109395t;
        if (i0Var2 != null) {
            r0 r0Var = new r0(this);
            s0 s0Var = new s0(this);
            fg2.i0 i0Var3 = (fg2.i0) i0Var2;
            i0Var3.F = r0Var;
            i0Var3.G = s0Var;
        }
        post(new u0(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x01b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(wq4.p22 r26, sf2.s2 r27, float r28) {
        /*
            Method dump skipped, instructions count: 682
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveAfterPluginRecommendLiveView.b(wq4.p22, sf2.s2, float):void");
    }

    public final void c(FinderObject finderObject, yc2.u1 u1Var, JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject == null ? new JSONObject() : jSONObject;
        jp1 liveInfo = finderObject.getLiveInfo();
        jSONObject2.put("liveid", ah0.v.t(liveInfo != null ? liveInfo.getLong(0) : 0L));
        jSONObject2.put("exposeType", 2);
        String string = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAfterPluginRecommendLiveView", "abel end page log, 21053, action=" + u1Var.f434604d + ", extra=" + string, null);
        dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
        String username = finderObject.getUsername();
        String strValueOf = String.valueOf(finderObject.getRefObjectId());
        long refObjectId = finderObject.getRefObjectId();
        jp1 liveInfo2 = finderObject.getLiveInfo();
        long j16 = liveInfo2 != null ? liveInfo2.getLong(0) : 0L;
        yc2.m1 m1Var = yc2.m1.f434097d;
        jp1 liveInfo3 = finderObject.getLiveInfo();
        int integer = liveInfo3 != null ? liveInfo3.getInteger(1) : -1;
        String nickname = finderObject.getNickname();
        if (nickname == null) {
            nickname = "";
        }
        ((f12.a1) qaVar).aa(new yc2.d0(null, username, 0, strValueOf, refObjectId, j16, u1Var, "temp_30", integer, nickname, yc2.c0.f433766f, false, false, 0, null, null, string, null, 1L, null, 0, 0L, 0, null, null, null, 66777088, null));
    }

    public final al2 getReportObj() {
        return this.reportObj;
    }

    public final void setReportObj(al2 al2Var) {
        this.reportObj = al2Var;
    }
}
