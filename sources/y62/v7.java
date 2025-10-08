package y62;

import com.tencent.mm.view.MMPAGView;
import kotlin.Result;

/* loaded from: classes9.dex */
public final class v7 implements s65.v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b8 f431969d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f431970e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f431971f;

    public v7(b8 b8Var, kotlin.jvm.internal.c0 c0Var, kotlinx.coroutines.q qVar) {
        this.f431969d = b8Var;
        this.f431970e = c0Var;
        this.f431971f = qVar;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        b8 b8Var = this.f431969d;
        com.tencent.mm.sdk.platformtools.m2.j(b8Var.f430276m, "start hot comment animation, onAnimationCancel", null);
        kotlin.jvm.internal.c0 c0Var = this.f431970e;
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        MMPAGView mMPAGView2 = b8Var.f430282s;
        if (mMPAGView2 != null) {
            mMPAGView2.i(this);
        }
        Result.Companion companion = Result.INSTANCE;
        this.f431971f.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        b8 b8Var = this.f431969d;
        com.tencent.mm.sdk.platformtools.m2.j(b8Var.f430276m, "start hot comment animation, onAnimationEnd", null);
        kotlin.jvm.internal.c0 c0Var = this.f431970e;
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        MMPAGView mMPAGView2 = b8Var.f430282s;
        if (mMPAGView2 != null) {
            mMPAGView2.i(this);
        }
        Result.Companion companion = Result.INSTANCE;
        this.f431971f.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
