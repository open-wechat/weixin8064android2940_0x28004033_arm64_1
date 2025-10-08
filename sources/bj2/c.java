package bj2;

import androidx.lifecycle.y;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q2;

/* loaded from: classes2.dex */
public final class c extends rp2.a {

    /* renamed from: g, reason: collision with root package name */
    public final String f16469g;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(di5.a initTask, q2 q2Var, y yVar, int i16, kotlin.jvm.internal.i iVar) {
        q2Var = (i16 & 2) != 0 ? null : q2Var;
        yVar = (i16 & 4) != 0 ? null : yVar;
        o.g(initTask, "initTask");
        super(initTask, q2Var, yVar);
        this.f16469g = "FinderGetRelativeFutureTask";
    }

    @Override // iq1.l
    public jq1.d a() {
        return new b((String) c());
    }

    @Override // iq1.l
    public String f() {
        return this.f16469g;
    }
}
