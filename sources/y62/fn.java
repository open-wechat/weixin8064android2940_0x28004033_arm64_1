package y62;

import android.content.res.Resources;
import kotlin.coroutines.Continuation;
import wq4.go1;

/* loaded from: classes3.dex */
public final class fn implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qn f430654d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f430655e;

    public fn(qn qnVar, kotlin.jvm.internal.h0 h0Var) {
        this.f430654d = qnVar;
        this.f430655e = h0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
        go1 go1Var = (go1) obj;
        if (go1Var != null) {
            qn qnVar = this.f430654d;
            com.tencent.mm.plugin.finder.live.widget.ep epVar = qnVar.f431557u;
            if (epVar != null) {
                epVar.Q(go1Var);
            }
            ((kotlinx.coroutines.flow.g3) ((zd2.z0) qnVar.getStore().business(zd2.z0.class)).f444363g).i(Boolean.FALSE);
            kotlinx.coroutines.q2 q2Var = (kotlinx.coroutines.q2) this.f430655e.f292782d;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
