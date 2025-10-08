package i45;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.storage.d3;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f266892d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f266893e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(n nVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f266892d = nVar;
        this.f266893e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f266892d, this.f266893e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f fVar = (f) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        fVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        d3 d3Var = new d3("fake_user_create_chatroom_select_contact_in_chatroom");
        u25.c cVar = u25.d.f369206i;
        n nVar = this.f266892d;
        AppCompatActivity activity = nVar.getActivity();
        s25.h hVar = s25.j.G;
        String strH1 = d3Var.h1();
        kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
        int i16 = s25.j.K;
        s25.j jVarA = cVar.a(activity, hVar.a(strH1, i16, 2), d3Var, i16, new u25.d(null, null, 0, 0, 3, 0, null, false, 239, null));
        if (!this.f266893e) {
            jVarA.f351536o = true;
        }
        arrayList.add(jVarA);
        WxRecyclerView wxRecyclerViewK = nVar.J3().k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
        MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
        if (mvvmListA != null) {
            mvvmListA.m(arrayList, true);
        }
        return oh5.f0.f319900a;
    }
}
