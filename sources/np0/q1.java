package np0;

import com.tencent.maas.base.MJID;

/* loaded from: classes6.dex */
public final class q1 implements com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j2 f313192a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MJID f313193b;

    public q1(j2 j2Var, MJID mjid) {
        this.f313192a = j2Var;
        this.f313193b = mjid;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.o
    public void onResult(Object result) {
        pq0.a0 a0VarT4;
        pq0.q qVarF;
        kotlin.jvm.internal.o.g(result, "result");
        boolean zB = kotlin.jvm.internal.o.b(result instanceof Boolean ? (Boolean) result : null, Boolean.TRUE);
        j2 j2Var = this.f313192a;
        j2Var.getClass();
        MJID narrationSegmentID = this.f313193b;
        kotlin.jvm.internal.o.g(narrationSegmentID, "narrationSegmentID");
        if (!j2Var.R3() || !zB || (a0VarT4 = j2Var.t4()) == null || (qVarF = pq0.i0.f(a0VarT4, narrationSegmentID)) == null) {
            return;
        }
        j2Var.B3().O3(qo0.d.f338338q, qVarF.f329847a, new r(j2Var));
    }
}
