package s72;

import android.content.Context;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.qa;
import wq4.cl4;
import wq4.dl4;

/* loaded from: classes2.dex */
public final class a6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f352785d;

    /* renamed from: e, reason: collision with root package name */
    public int f352786e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedList f352787f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e6 f352788g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f352789h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(LinkedList linkedList, e6 e6Var, Context context, Continuation continuation) {
        super(2, continuation);
        this.f352787f = linkedList;
        this.f352788g = e6Var;
        this.f352789h = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a6(this.f352787f, this.f352788g, this.f352789h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LinkedList linkedList;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f352786e;
        e6 e6Var = this.f352788g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedList<dl4> linkedList2 = this.f352787f;
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList2, 10));
            for (dl4 dl4Var : linkedList2) {
                cl4 cl4Var = new cl4();
                cl4Var.set(0, Integer.valueOf(dl4Var.getInteger(0)));
                cl4Var.set(1, dl4Var.getString(2));
                arrayList.add(cl4Var);
            }
            LinkedList linkedList3 = new LinkedList(arrayList);
            this.f352785d = linkedList3;
            this.f352786e = 1;
            if (e6.P3(e6Var, linkedList3, this) == aVar) {
                return aVar;
            }
            linkedList = linkedList3;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            linkedList = (LinkedList) this.f352785d;
            ResultKt.throwOnFailure(obj);
        }
        Context context = this.f352789h;
        e6Var.Q3(context, "showReasonsList-confirm-click", true, context.getResources().getString(R.string.lop));
        StringBuilder sb6 = new StringBuilder("");
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            sb6.append(((cl4) it.next()).getInteger(0));
            sb6.append("#");
        }
        CharSequence charSequenceV = wk5.n0.V(sb6, "#");
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, yc2.q1.E2, ph5.c1.k(new oh5.l("liveId", e6.N3(e6Var)), new oh5.l("feedId", e6.M3(e6Var)), new oh5.l("panel_sence", "1"), new oh5.l("unlike_reason_type_list", charSequenceV.toString())), null, null, null, null, false, 124, null);
        return oh5.f0.f319900a;
    }
}
