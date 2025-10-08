package vh5;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class k extends j implements kotlin.jvm.internal.k {

    /* renamed from: d, reason: collision with root package name */
    public final int f381889d;

    public k(int i16, Continuation continuation) {
        super(continuation);
        this.f381889d = i16;
    }

    @Override // kotlin.jvm.internal.k
    public int getArity() {
        return this.f381889d;
    }

    @Override // vh5.a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strH = i0.f292783a.h(this);
        o.f(strH, "renderLambdaToString(...)");
        return strH;
    }
}
