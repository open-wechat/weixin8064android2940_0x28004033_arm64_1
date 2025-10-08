package g62;

import androidx.transition.Transition;
import kotlin.Result;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q;
import n5.d1;

/* loaded from: classes10.dex */
public final class g extends d1 {

    /* renamed from: d */
    public final /* synthetic */ q f236198d;

    public g(q qVar) {
        this.f236198d = qVar;
    }

    @Override // n5.b1
    public void d(Transition transition) {
        o.g(transition, "transition");
        Result.Companion companion = Result.INSTANCE;
        this.f236198d.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
    }
}
