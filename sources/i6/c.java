package i6;

import java.util.concurrent.Executor;

/* loaded from: classes11.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static final c f267142b = new c();

    /* renamed from: c, reason: collision with root package name */
    public static final int f267143c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f267144d;

    /* renamed from: a, reason: collision with root package name */
    public final Executor f267145a = new b(null);

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f267143c = iAvailableProcessors + 1;
        f267144d = (iAvailableProcessors * 2) + 1;
    }
}
