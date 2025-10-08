package i45;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ n f266919d;

    /* renamed from: e */
    public final /* synthetic */ x25.l0 f266920e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, x25.l0 l0Var, Continuation continuation) {
        super(2, continuation);
        this.f266919d = nVar;
        this.f266920e = l0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f266919d, this.f266920e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m mVar = (m) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        mVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        n nVar = this.f266919d;
        boolean booleanExtra = nVar.getActivity().getIntent().getBooleanExtra("KShowSelectExistChatroom", false);
        x25.m0 m0Var = x25.n0.f419624a;
        x25.l0 l0Var = this.f266920e;
        List listB = m0Var.b(l0Var.f419610o, l0Var.f419609n, false);
        StringBuilder sb6 = new StringBuilder("Header CREATE_CHATROOM_EXISTING_CHATROOM, ");
        sb6.append(booleanExtra);
        sb6.append(", selected=");
        ArrayList arrayList = (ArrayList) listB;
        sb6.append(arrayList.isEmpty());
        m2.j("MicroMsg.CreateChatRoomOtherHeaderStrictDupUIC", sb6.toString(), null);
        if (booleanExtra && arrayList.isEmpty() && zu4.e.f447591a.a()) {
            LifecycleScope lifecycleScopeB3 = nVar.B3();
            if (lifecycleScopeB3 != null) {
                kotlinx.coroutines.o0 o0Var = p1.f293214a;
                kotlinx.coroutines.l.d(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, null, new l(nVar, null), 2, null);
            }
            m2.j("MicroMsg.CreateChatRoomOtherHeaderStrictDupUIC", "add Header CREATE_CHATROOM_EXISTING_CHATROOM, selected=" + arrayList.isEmpty(), null);
        } else {
            WxRecyclerView wxRecyclerViewK = nVar.J3().k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
            MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
            if (mvvmListA != null) {
                mvvmListA.r(s25.j.G.a("fake_user_create_chatroom_select_chatroom", s25.j.H, 0));
            }
            m2.j("MicroMsg.CreateChatRoomOtherHeaderStrictDupUIC", "remove Header CREATE_CHATROOM_EXISTING_CHATROOM", null);
        }
        return oh5.f0.f319900a;
    }
}
