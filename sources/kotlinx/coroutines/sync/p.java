package kotlinx.coroutines.sync;

import kotlinx.coroutines.internal.l0;
import kotlinx.coroutines.internal.m0;

/* loaded from: classes12.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final int f293316a = m0.b("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);

    /* renamed from: b, reason: collision with root package name */
    public static final l0 f293317b = new l0("PERMIT");

    /* renamed from: c, reason: collision with root package name */
    public static final l0 f293318c = new l0("TAKEN");

    /* renamed from: d, reason: collision with root package name */
    public static final l0 f293319d = new l0("BROKEN");

    /* renamed from: e, reason: collision with root package name */
    public static final l0 f293320e = new l0("CANCELLED");

    /* renamed from: f, reason: collision with root package name */
    public static final int f293321f = m0.b("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);
}
