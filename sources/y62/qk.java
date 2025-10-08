package y62;

import android.widget.FrameLayout;
import com.tencent.mm.view.MMPAGView;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class qk implements s65.v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wk f431544d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f431545e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Continuation f431546f;

    public qk(wk wkVar, kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        this.f431544d = wkVar;
        this.f431545e = c0Var;
        this.f431546f = continuation;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
        wk wkVar = this.f431544d;
        FrameLayout frameLayout = wkVar.f432082s;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        MMPAGView mMPAGView2 = wkVar.f432083t;
        if (mMPAGView2 != null) {
            mMPAGView2.i(this);
        }
        kotlin.jvm.internal.c0 c0Var = this.f431545e;
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        this.f431546f.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        FrameLayout frameLayout = this.f431544d.f432082s;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setVisibility(0);
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
        wk wkVar = this.f431544d;
        FrameLayout frameLayout = wkVar.f432082s;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        MMPAGView mMPAGView2 = wkVar.f432083t;
        if (mMPAGView2 != null) {
            mMPAGView2.i(this);
        }
        kotlin.jvm.internal.c0 c0Var = this.f431545e;
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        this.f431546f.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
