package vi3;

import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f382749d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ em0.f f382750e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f382751f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(z1 z1Var, em0.f fVar, float f16) {
        super(1);
        this.f382749d = z1Var;
        this.f382750e = fVar;
        this.f382751f = f16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordFrameShaderPlugin", "requestEffect effectBitmap:" + bitmap, null);
        z1 z1Var = this.f382749d;
        z1Var.c().setImageBitmap(bitmap);
        z1Var.c().setVisibility(0);
        li3.a aVar = z1Var.f382802e;
        Object obj2 = aVar.f298283e;
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type android.view.View");
        View view = (View) obj2;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordFrameShaderPlugin$showFrameShader$1$1$1", "invoke", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordFrameShaderPlugin$showFrameShader$1$1$1", "invoke", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean zB3 = aVar.B3(6);
        em0.j jVar = aVar.f298283e;
        if (zB3 || aVar.B3(5)) {
            Object value = ((oh5.n) z1Var.f382804g).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            View view2 = (View) value;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordFrameShaderPlugin$showFrameShader$1$1$1", "invoke", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordFrameShaderPlugin$showFrameShader$1$1$1", "invoke", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            kotlin.jvm.internal.o.e(jVar, "null cannot be cast to non-null type com.tencent.mm.media.camera.view.ICameraAdvancedUsage");
            ((em0.h) jVar).d();
        }
        em0.f fVar = this.f382750e;
        jVar.setCameraViewRatio(fVar);
        kotlin.jvm.internal.o.e(jVar, "null cannot be cast to non-null type android.view.View");
        ((View) jVar).requestLayout();
        z1.a(z1Var, fVar, this.f382751f);
        return oh5.f0.f319900a;
    }
}
