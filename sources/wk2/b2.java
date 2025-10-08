package wk2;

import android.content.res.Resources;
import android.widget.LinearLayout;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.cu2;
import zd2.c6;

/* loaded from: classes3.dex */
public final class b2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f392793d;

    /* renamed from: e */
    public final /* synthetic */ b4 f392794e;

    /* renamed from: f */
    public final /* synthetic */ qd2.m0 f392795f;

    /* renamed from: g */
    public final /* synthetic */ kotlin.jvm.internal.f0 f392796g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(b4 b4Var, qd2.m0 m0Var, kotlin.jvm.internal.f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f392794e = b4Var;
        this.f392795f = m0Var;
        this.f392796g = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b2(this.f392794e, this.f392795f, this.f392796g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f392793d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            b4 b4Var = this.f392794e;
            zk2.h2 h2Var = b4Var.F;
            if (h2Var != null) {
                qd2.m0 m0Var = this.f392795f;
                cu2 cu2Var = m0Var.f335606v;
                LinearLayout linearLayoutG = b4Var.G();
                kotlin.jvm.internal.o.f(linearLayoutG, "<get-saleInfoGroup>(...)");
                int i17 = this.f392796g.f292775d;
                a2 a2Var = new a2(b4Var, m0Var);
                this.f392793d = 1;
                String str = "MicroMsg.FinderLiveShoppingViewHolder_" + cu2Var.getString(1) + '_' + cu2Var.getLong(0);
                StringBuilder sb6 = new StringBuilder("saleInfo ");
                zd2.s5 s5Var = c6.f443643y1;
                LinkedList list = cu2Var.getList(50);
                kotlin.jvm.internal.o.f(list, "getEvalution_label_list(...)");
                sb6.append(s5Var.a(list));
                sb6.append(", showDiscountSelling:true, leftSpace:");
                sb6.append(i17);
                sb6.append(",promoteGroupWidth:");
                sb6.append(linearLayoutG.getMeasuredWidth());
                sb6.append(",countdownFinish:");
                sb6.append(a2Var.hashCode());
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                LinkedList list2 = cu2Var.getList(50);
                kotlin.jvm.internal.o.f(list2, "getEvalution_label_list(...)");
                Object objC = h2Var.c("MicroMsg.FinderLiveShoppingViewHolder", list2, true, linearLayoutG, i17, a2Var, this);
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
