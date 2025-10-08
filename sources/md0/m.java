package md0;

import android.view.View;
import com.tencent.mm.flutter.ui.FlutterViewEngine;

/* loaded from: classes12.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FlutterViewEngine f303909d;

    public m(FlutterViewEngine flutterViewEngine) {
        this.f303909d = flutterViewEngine;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FlutterViewEngine flutterViewEngine = this.f303909d;
        int childCount = flutterViewEngine.c().getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = flutterViewEngine.c().getChildAt(i16);
            if (kotlin.jvm.internal.o.b(childAt, flutterViewEngine.f64141p)) {
                flutterViewEngine.c().removeView(childAt);
            }
        }
        flutterViewEngine.f64141p = null;
    }
}
