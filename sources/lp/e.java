package lp;

import android.view.View;
import com.tencent.mm.dynamicbackground.view.GameGLSurfaceView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f298954d;

    public e(f fVar) {
        this.f298954d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.f298954d;
        View view = fVar.f298960e;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/dynamicbackground/view/DynamicBackgroundGLSurfaceView$GLRenderer$onDrawFrame$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/dynamicbackground/view/DynamicBackgroundGLSurfaceView$GLRenderer$onDrawFrame$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = fVar.f298960e;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/dynamicbackground/view/DynamicBackgroundGLSurfaceView$GLRenderer$onDrawFrame$2", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/dynamicbackground/view/DynamicBackgroundGLSurfaceView$GLRenderer$onDrawFrame$2", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        kp.h.b("MicroMsg.DynamicBgSurfaceView", "alvinluo showGradientView", new Object[0]);
        GameGLSurfaceView gameGLSurfaceView = fVar.f298964i;
        if (gameGLSurfaceView != null) {
            gameGLSurfaceView.postDelayed(new d(this), 50L);
        }
    }
}
