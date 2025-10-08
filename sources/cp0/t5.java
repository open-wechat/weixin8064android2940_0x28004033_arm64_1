package cp0;

import com.tencent.maas.model.time.MJTime;
import rq0.y8;

/* loaded from: classes12.dex */
public final class t5 implements l4 {

    /* renamed from: a */
    public final /* synthetic */ q6 f205047a;

    public t5(q6 q6Var) {
        this.f205047a = q6Var;
    }

    public void a() {
        pq0.r rVarN;
        q6 q6Var = this.f205047a;
        pq0.a0 a0VarO4 = q6Var.o4();
        if (a0VarO4 == null || (rVarN = a0VarO4.n()) == null) {
            return;
        }
        MJTime mJTimeAdd = rVarN.h().add(q6Var.m4());
        y8 y8VarG3 = q6Var.G3();
        kotlin.jvm.internal.o.d(mJTimeAdd);
        y8VarG3.getClass();
        y8VarG3.S = mJTimeAdd;
    }
}
