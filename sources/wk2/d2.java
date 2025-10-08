package wk2;

import android.content.res.Resources;
import android.widget.LinearLayout;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.cu2;
import zd2.c6;

/* loaded from: classes3.dex */
public final class d2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f392843d;

    /* renamed from: e */
    public final /* synthetic */ b4 f392844e;

    /* renamed from: f */
    public final /* synthetic */ qd2.m0 f392845f;

    /* renamed from: g */
    public final /* synthetic */ kotlin.jvm.internal.f0 f392846g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(b4 b4Var, qd2.m0 m0Var, kotlin.jvm.internal.f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f392844e = b4Var;
        this.f392845f = m0Var;
        this.f392846g = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d2(this.f392844e, this.f392845f, this.f392846g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f392843d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            b4 b4Var = this.f392844e;
            zk2.h2 h2Var = b4Var.E;
            if (h2Var != null) {
                qd2.m0 m0Var = this.f392845f;
                cu2 cu2Var = m0Var.f335606v;
                LinearLayout linearLayoutF = b4Var.F();
                kotlin.jvm.internal.o.f(linearLayoutF, "<get-promoteGroup>(...)");
                int i17 = this.f392846g.f292775d;
                c2 c2Var = new c2(b4Var, m0Var);
                this.f392843d = 1;
                String str = "MicroMsg.FinderLiveShoppingViewHolder_" + cu2Var.getString(1) + '_' + cu2Var.getLong(0);
                StringBuilder sb6 = new StringBuilder("showBox ");
                zd2.s5 s5Var = c6.f443643y1;
                LinkedList list = cu2Var.getList(29);
                kotlin.jvm.internal.o.f(list, "getShow_box_items(...)");
                sb6.append(s5Var.a(list));
                sb6.append(", showDiscountSelling:true, leftSpace:");
                sb6.append(i17);
                sb6.append(",promoteGroupWidth:");
                sb6.append(linearLayoutF.getMeasuredWidth());
                sb6.append(",countdownFinish:");
                sb6.append(c2Var.hashCode());
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                LinkedList list2 = cu2Var.getList(29);
                kotlin.jvm.internal.o.f(list2, "getShow_box_items(...)");
                Object objC = h2Var.c("MicroMsg.FinderLiveShoppingViewHolder", list2, true, linearLayoutF, i17, c2Var, this);
                if (objC != aVar) {
                    objC = f0Var;
                }
                if (objC == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
