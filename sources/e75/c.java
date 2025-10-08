package e75;

import android.view.MotionEvent;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public float f219573a;

    /* renamed from: b, reason: collision with root package name */
    public float f219574b;

    public c(MotionEvent event) {
        o.g(event, "event");
        this.f219573a = event.getX();
        this.f219574b = event.getY();
    }
}
