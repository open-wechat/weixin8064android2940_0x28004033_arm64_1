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
public final class u7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f353383d;

    /* renamed from: e, reason: collision with root package name */
    public int f353384e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedList f353385f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z7 f353386g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f353387h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f353388i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7(LinkedList linkedList, z7 z7Var, int i16, Context context, Continuation continuation) {
        super(2, continuation);
        this.f353385f = linkedList;
        this.f353386g = z7Var;
        this.f353387h = i16;
        this.f353388i = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u7(this.f353385f, this.f353386g, this.f353387h, this.f353388i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LinkedList linkedList;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353384e;
        int i17 = this.f353387h;
        z7 z7Var = this.f353386g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedList<dl4> linkedList2 = this.f353385f;
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList2, 10));
            for (dl4 dl4Var : linkedList2) {
                cl4 cl4Var = new cl4();
                cl4Var.set(0, Integer.valueOf(dl4Var.getInteger(0)));
                cl4Var.set(1, dl4Var.getString(2));
                arrayList.add(cl4Var);
            }
            LinkedList linkedList3 = new LinkedList(arrayList);
            this.f353383d = linkedList3;
            this.f353384e = 1;
            if (z7.P3(z7Var, i17, linkedList3, this) == aVar) {
                return aVar;
            }
            linkedList = linkedList3;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            linkedList = (LinkedList) this.f353383d;
            ResultKt.throwOnFailure(obj);
        }
        Context context = this.f353388i;
        z7Var.R3(context, "LiveQuestBottomSheet-confirm", true, context.getResources().getString(R.string.lop));
        StringBuilder sb6 = new StringBuilder("");
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            sb6.append(((cl4) it.next()).getInteger(0));
            sb6.append("#");
        }
        CharSequence charSequenceV = wk5.n0.V(sb6, "#");
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, yc2.q1.F2, ph5.c1.k(new oh5.l("liveId", z7.N3(z7Var)), new oh5.l("feedId", z7.M3(z7Var)), new oh5.l("panel_sence", "1"), new oh5.l("unlike_reason_type_list", charSequenceV.toString()), new oh5.l("survey_select", String.valueOf(i17))), null, null, null, null, false, 124, null);
        return oh5.f0.f319900a;
    }
}
