package b62;

import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public x0 f12766a;

    /* renamed from: b, reason: collision with root package name */
    public x0 f12767b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f12768c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f12769d;

    public c(ViewGroup parentView) {
        o.g(parentView, "parentView");
        this.f12766a = y0.a(p1.f293216c);
        this.f12767b = y0.a(b0.f293133a);
        this.f12768c = new LinkedHashMap();
        this.f12769d = new Handler(Looper.getMainLooper());
        new LinearInterpolator();
    }
}
