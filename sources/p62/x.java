package p62;

import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f325206d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f325207e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f325208f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f325209g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(a0 a0Var, FrameLayout frameLayout, String str, Continuation continuation) {
        super(2, continuation);
        this.f325207e = a0Var;
        this.f325208f = frameLayout;
        this.f325209g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f325207e, this.f325208f, this.f325209g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f325206d;
        a0 a0Var = this.f325207e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAllowanceGiftPagViewCallback", "#onPagAnimationStart scope launch", null);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f325208f, "translationX", (nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x / 2) - s65.x.a(a0Var.f324601d.getContext(), 36.0f), 0.0f);
            objectAnimatorOfFloat.setDuration(250L);
            objectAnimatorOfFloat.start();
            View view = a0Var.f324601d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftPagViewCallback$onPagAnimationStart$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftPagViewCallback$onPagAnimationStart$1$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f325206d = 1;
            if (kotlinx.coroutines.j1.b(1250L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f325206d = 2;
        if (a0.a(this.f325209g, a0Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
