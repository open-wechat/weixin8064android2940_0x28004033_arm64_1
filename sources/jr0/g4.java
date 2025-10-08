package jr0;

import android.view.SurfaceView;
import android.view.View;

/* loaded from: classes4.dex */
public final class g4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final g4 f282599d = new g4();

    public g4() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View child = (View) obj;
        kotlin.jvm.internal.o.g(child, "child");
        return Boolean.valueOf(!(child instanceof SurfaceView));
    }
}
