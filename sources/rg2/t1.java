package rg2;

import com.tencent.mm.plugin.finder.nest.FinderParentRecyclerView;

/* loaded from: classes9.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f345817d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(z1 z1Var) {
        super(0);
        this.f345817d = z1Var;
    }

    @Override // di5.a
    public Object invoke() {
        z1 z1Var = this.f345817d;
        tg2.m mVar = z1Var.f345896t;
        if (mVar != null) {
            FinderParentRecyclerView finderParentRecyclerView = z1Var.f345881j;
            if (finderParentRecyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            mVar.e("transResponseToListData", finderParentRecyclerView);
        }
        return oh5.f0.f319900a;
    }
}
