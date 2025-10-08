package rg2;

import com.tencent.mm.plugin.finder.nest.FinderParentRecyclerView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import md2.k4;
import wq4.ac2;
import wq4.r22;

/* loaded from: classes9.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f345643d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f345644e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z1 f345645f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f345646g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f345647h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f345648i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f345649m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f345650n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(com.tencent.mm.modelbase.f fVar, int i16, z1 z1Var, boolean z16, di5.a aVar, long j16, di5.l lVar, di5.l lVar2, Continuation continuation) {
        super(2, continuation);
        this.f345643d = fVar;
        this.f345644e = i16;
        this.f345645f = z1Var;
        this.f345646g = z16;
        this.f345647h = aVar;
        this.f345648i = j16;
        this.f345649m = lVar;
        this.f345650n = lVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f345643d, this.f345644e, this.f345645f, this.f345646g, this.f345647h, this.f345648i, this.f345649m, this.f345650n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a1 a1Var = (a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        z1 z1Var;
        boolean z16;
        int integer;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("#loadDataWithCgi cgi end. errType=");
        com.tencent.mm.modelbase.f fVar = this.f345643d;
        sb6.append(fVar.f66520a);
        sb6.append(" errCode=");
        sb6.append(fVar.f66521b);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", sb6.toString(), null);
        qh2.d dVar = qh2.d.f337028a;
        int i16 = this.f345644e;
        dVar.f(i16, 10000);
        bh2.k kVar = bh2.k.f15920a;
        com.tencent.mm.protobuf.f resp = fVar.f66523d;
        kotlin.jvm.internal.o.f(resp, "resp");
        kVar.h("normalCgiBack", (ac2) resp);
        int i17 = fVar.f66520a;
        di5.l lVar = this.f345649m;
        z1 z1Var2 = this.f345645f;
        if (i17 == 0 && fVar.f66521b == 0) {
            ac2 ac2Var = (ac2) fVar.f66523d;
            z1Var2.f345901y = ac2Var;
            i.f345710b = ac2Var != null && ac2Var.getBoolean(10);
            ac2 ac2Var2 = z1Var2.f345901y;
            sg2.e.f356012g = ac2Var2 != null && ac2Var2.getBoolean(10);
            qh2.o oVar = qh2.o.f337059a;
            ac2 ac2Var3 = z1Var2.f345901y;
            qh2.o.f337060b = ac2Var3 != null && ac2Var3.getBoolean(10);
            b bVar = b.f345652a;
            b.f345655d = (z1Var2.f345901y != null ? r7.getInteger(3) : 0) * 1000;
            if (this.f345646g && i16 != 1 && i16 != 2) {
                z1Var2.U = ((ac2) fVar.f66523d).getByteString(6);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "#loadDataWithCgi firstCgiLastBuffer=" + z1Var2.U, null);
            }
            di5.a aVar2 = this.f345647h;
            if (aVar2 != null && ((Boolean) aVar2.invoke()).booleanValue()) {
                z1Var = z1Var2;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "#loadData complete, discardProcess", null);
            } else {
                ac2 ac2Var4 = z1Var2.f345901y;
                boolean z17 = this.f345646g;
                z1Var = z1Var2;
                z1Var2.C(ac2Var4, z17, this.f345648i, lVar == null && z17);
            }
            z1Var.z((r22) ((ac2) fVar.f66523d).getCustom(13));
            z16 = true;
        } else {
            z1Var = z1Var2;
            z16 = false;
        }
        dVar.e(i16, 10000);
        if (lVar != null) {
            lVar.invoke(fVar);
        } else {
            if (z16) {
                fg2.i0 i0Var = z1Var.f345898v;
                if (i0Var != null) {
                    ac2 ac2Var5 = z1Var.f345901y;
                    i0Var.f229091t.a(ac2Var5 != null ? ac2Var5.getInteger(15) : 0);
                }
                kotlinx.coroutines.l.d(z1Var.f345871e, null, null, new y0(z1Var, null), 3, null);
                ac2 ac2Var6 = z1Var.f345901y;
                if (ac2Var6 != null && (integer = ac2Var6.getInteger(5)) > 0) {
                    k4.f304092a.L0().putInt("finder_live_watch_count_down_refresh_interval", integer);
                }
                if (!z1Var.f345875g) {
                    z1Var.f345875g = true;
                    z1Var.A();
                    ac2 ac2Var7 = z1Var.f345901y;
                    boolean z18 = ac2Var7 != null ? ac2Var7.getBoolean(7) : false;
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveEntranceFragmentViewCallback", "#loadDataWithCgi cgi end skipGetAllLiveTabs=" + z18, null);
                    MMActivity activity = z1Var.f345863a;
                    kotlin.jvm.internal.o.g(activity, "activity");
                    ((v) d05.z.f207384a.a(activity).a(v.class)).B3(z1Var.f345901y, z18);
                }
            }
            WxRefreshLayout wxRefreshLayout = z1Var.f345892p;
            if (wxRefreshLayout == null) {
                kotlin.jvm.internal.o.o("refreshLayout");
                throw null;
            }
            wxRefreshLayout.k(z16);
            WxRefreshLayout wxRefreshLayout2 = z1Var.f345892p;
            if (wxRefreshLayout2 == null) {
                kotlin.jvm.internal.o.o("refreshLayout");
                throw null;
            }
            wxRefreshLayout2.f(z16);
            WxRefreshLayout wxRefreshLayout3 = z1Var.f345892p;
            if (wxRefreshLayout3 == null) {
                kotlin.jvm.internal.o.o("refreshLayout");
                throw null;
            }
            wxRefreshLayout3.setEnabled(true);
        }
        di5.l lVar2 = this.f345650n;
        if (lVar2 != null) {
            lVar2.invoke(fVar);
        }
        z1Var.y(false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        FinderParentRecyclerView finderParentRecyclerView = z1Var.f345881j;
        if (finderParentRecyclerView != null) {
            finderParentRecyclerView.getViewTreeObserver().addOnPreDrawListener(new z0(jCurrentTimeMillis, i16, z1Var));
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }
}
