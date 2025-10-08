package o62;

import com.tencent.mm.view.MMPAGView;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import oh5.f0;
import s65.v1;

/* loaded from: classes3.dex */
public final class g implements v1 {

    /* renamed from: d, reason: collision with root package name */
    public final Continuation f316831d;

    public g(Continuation cont) {
        kotlin.jvm.internal.o.g(cont, "cont");
        this.f316831d = cont;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        if (mMPAGView != null) {
            mMPAGView.i(this);
        }
        Result.Companion companion = Result.INSTANCE;
        this.f316831d.resumeWith(Result.m311constructorimpl(f0.f319900a));
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
