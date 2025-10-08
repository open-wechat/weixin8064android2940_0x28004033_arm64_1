package vi3;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class x1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f382762d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ em0.f f382763e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f382764f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(z1 z1Var, em0.f fVar, float f16, Continuation continuation) {
        super(2, continuation);
        this.f382762d = z1Var;
        this.f382763e = fVar;
        this.f382764f = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x1(this.f382762d, this.f382763e, this.f382764f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x1 x1Var = (x1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        x1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        z1 z1Var = this.f382762d;
        z1Var.c().setVisibility(0);
        li3.a aVar2 = z1Var.f382802e;
        Object obj2 = aVar2.f298283e;
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type android.view.View");
        View view = (View) obj2;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordFrameShaderPlugin$showFrameShader$1$2$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordFrameShaderPlugin$showFrameShader$1$2$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (aVar2.B3(6) || aVar2.B3(5)) {
            Object value = ((oh5.n) z1Var.f382804g).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            View view2 = (View) value;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordFrameShaderPlugin$showFrameShader$1$2$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordFrameShaderPlugin$showFrameShader$1$2$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            em0.j jVar = aVar2.f298283e;
            kotlin.jvm.internal.o.e(jVar, "null cannot be cast to non-null type com.tencent.mm.media.camera.view.ICameraAdvancedUsage");
            ((em0.h) jVar).d();
        }
        em0.j jVar2 = aVar2.f298283e;
        em0.f fVar = this.f382763e;
        jVar2.setCameraViewRatio(fVar);
        Object obj3 = aVar2.f298283e;
        kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type android.view.View");
        ((View) obj3).requestLayout();
        z1.a(z1Var, fVar, this.f382764f);
        return oh5.f0.f319900a;
    }
}
