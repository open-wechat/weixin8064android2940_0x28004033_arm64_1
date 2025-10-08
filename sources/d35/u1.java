package d35;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class u1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f207978d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l2 f207979e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(List list, l2 l2Var, Continuation continuation) {
        super(2, continuation);
        this.f207978d = list;
        this.f207979e = l2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u1(this.f207978d, this.f207979e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u1 u1Var = (u1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        x25.l0 l0Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactMainRecycleViewUIC", "handleMsgFoldClick() lifecycleScope launchUI submitInsert", null);
        List list = this.f207978d;
        if (list != null) {
            l2 l2Var = this.f207979e;
            ft4.f fVarD3 = l2Var.D3();
            if (fVarD3 != null && (l0Var = (x25.l0) fVarD3.getState()) != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((s25.j) it.next()).f351545x = l0Var.e();
                }
            }
            WxRecyclerView wxRecyclerViewK = l2Var.N3().k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
            MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
            if (mvvmListA != null) {
                MvvmList.o(mvvmListA, list, false, 2, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
