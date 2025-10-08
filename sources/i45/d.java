package i45;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.storage.d3;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f266882d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(n nVar, Continuation continuation) {
        super(2, continuation);
        this.f266882d = nVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f266882d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        d3 d3Var = new d3("fake_user_create_chatroom_face_2_face");
        u25.c cVar = u25.d.f369206i;
        n nVar = this.f266882d;
        AppCompatActivity activity = nVar.getActivity();
        s25.h hVar = s25.j.G;
        String strH1 = d3Var.h1();
        kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
        int i16 = s25.j.K;
        s25.j jVarA = cVar.a(activity, hVar.a(strH1, i16, 1), d3Var, i16, new u25.d(null, null, 0, 0, 2, 0, null, false, 239, null));
        jVarA.f351536o = true;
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
