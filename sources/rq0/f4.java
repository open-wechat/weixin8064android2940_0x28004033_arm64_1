package rq0;

import android.view.ViewGroup;
import android.view.ViewParent;
import io.clipworks.displaysys.DSRenderView;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f347921d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Continuation f347922e;

    public f4(c5 c5Var, Continuation continuation) {
        this.f347921d = c5Var;
        this.f347922e = continuation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DSRenderView dSRenderView;
        c5 c5Var = this.f347921d;
        WeakReference weakReference = c5Var.F;
        if (weakReference != null && (dSRenderView = (DSRenderView) weakReference.get()) != null) {
            ViewParent parent = dSRenderView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(dSRenderView);
            }
        }
        c5Var.F = null;
        Result.Companion companion = Result.INSTANCE;
        this.f347922e.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
    }
}
