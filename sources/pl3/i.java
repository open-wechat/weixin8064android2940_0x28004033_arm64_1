package pl3;

import android.os.HandlerThread;
import android.os.Looper;
import android.util.Printer;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: j */
    public static final f f328217j = new f(null);

    /* renamed from: k */
    public static final oh5.g f328218k = oh5.h.a(d.f328176d);

    /* renamed from: l */
    public static final oh5.g f328219l = oh5.h.a(e.f328183d);

    /* renamed from: a */
    public HandlerThread f328220a;

    /* renamed from: b */
    public com.tencent.mm.sdk.platformtools.q3 f328221b;

    /* renamed from: c */
    public final Thread f328222c;

    /* renamed from: d */
    public Runnable f328223d;

    /* renamed from: e */
    public long f328224e;

    /* renamed from: f */
    public b f328225f;

    /* renamed from: g */
    public long f328226g;

    /* renamed from: h */
    public boolean f328227h;

    /* renamed from: i */
    public final Printer f328228i;

    public i() {
        Thread thread = Looper.getMainLooper().getThread();
        kotlin.jvm.internal.o.f(thread, "getThread(...)");
        this.f328222c = thread;
        this.f328226g = 32L;
        this.f328228i = new g(this);
    }
}
