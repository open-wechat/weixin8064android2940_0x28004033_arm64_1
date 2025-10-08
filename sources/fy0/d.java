package fy0;

import android.view.Choreographer;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public final class d {

    /* renamed from: a */
    public final WeakReference f234029a;

    /* renamed from: b */
    public final Choreographer f234030b;

    /* renamed from: c */
    public final Choreographer.FrameCallback f234031c;

    /* renamed from: d */
    public volatile boolean f234032d;

    public d(WeakReference weakReference) {
        this.f234029a = weakReference;
        Choreographer choreographer = Choreographer.getInstance();
        kotlin.jvm.internal.o.f(choreographer, "getInstance(...)");
        this.f234030b = choreographer;
        this.f234031c = new c(this);
    }
}
