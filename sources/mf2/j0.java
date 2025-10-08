package mf2;

import com.tencent.mm.plugin.finder.member.ui.FinderMemberSearchUI;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMemberSearchUI f304796d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f304797e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f304798f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(FinderMemberSearchUI finderMemberSearchUI, int i16, List list, Continuation continuation) {
        super(2, continuation);
        this.f304796d = finderMemberSearchUI;
        this.f304797e = i16;
        this.f304798f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f304796d, this.f304797e, this.f304798f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j0 j0Var = (j0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FinderMemberSearchUI finderMemberSearchUI = this.f304796d;
        WxRecyclerAdapter wxRecyclerAdapter = finderMemberSearchUI.f114496w;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter.notifyItemRangeInserted(this.f304797e, this.f304798f.size());
        finderMemberSearchUI.W6().f(true);
        if (finderMemberSearchUI.D != 1) {
            finderMemberSearchUI.W6().E(true);
        }
        return oh5.f0.f319900a;
    }
}
