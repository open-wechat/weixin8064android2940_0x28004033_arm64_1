package rq0;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import io.clipworks.displaysys.DSRenderView;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f347797d;

    /* renamed from: e, reason: collision with root package name */
    public int f347798e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c5 f347799f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(c5 c5Var, Continuation continuation) {
        super(2, continuation);
        this.f347799f = c5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b4(this.f347799f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        c5 c5Var;
        DSRenderView dSRenderView;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f347798e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c5 c5Var2 = this.f347799f;
            WeakReference weakReference = c5Var2.F;
            if (weakReference != null && (dSRenderView = (DSRenderView) weakReference.get()) != null) {
                return dSRenderView;
            }
            y8 y8VarG3 = c5Var2.G3();
            AppCompatActivity activity = c5Var2.getActivity();
            this.f347797d = c5Var2;
            this.f347798e = 1;
            y8VarG3.getClass();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new p7(y8VarG3, activity, null), this);
            if (objG == aVar) {
                return aVar;
            }
            c5Var = c5Var2;
            obj = objG;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5Var = (c5) this.f347797d;
            ResultKt.throwOnFailure(obj);
        }
        DSRenderView dSRenderView2 = (DSRenderView) obj;
        dSRenderView2.setId(View.generateViewId());
        c5Var.F = new WeakReference(dSRenderView2);
        dSRenderView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        c5Var.s4().addView(dSRenderView2);
        return dSRenderView2;
    }
}
