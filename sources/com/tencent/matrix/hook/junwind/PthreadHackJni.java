package com.tencent.matrix.hook.junwind;

import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import gh.f;
import java.util.Map;
import kotlin.Metadata;
import oh5.g;
import oh5.h;
import oh5.l;
import oh5.n;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0018\n\u0002\b\f\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002%&J\t\u0010\u0003\u001a\u00020\u0002H\u0087 J\u0011\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0087 J\u0011\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0087 J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000bH\u0087 J\u0013\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u0002H\u0087 J!\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0087 J\u0011\u0010\u0013\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0087 J\u0011\u0010\u0014\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0087 J\u0011\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0087 J\u0011\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0087 J!\u0010\u0017\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0087 J\u0011\u0010\u0018\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0087 J\u0019\u0010\u001a\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0002H\u0087 J\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\b\u001a\u00020\u0002H\u0087 J\u001b\u0010\u001e\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001bH\u0087 J\t\u0010\u001f\u001a\u00020\u0002H\u0087 J\u0011\u0010!\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0002H\u0087 J\t\u0010\"\u001a\u00020\u0002H\u0087 J\u0019\u0010#\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0087 J\t\u0010$\u001a\u00020\u0002H\u0087 \u00a8\u0006'"}, d2 = {"Lcom/tencent/matrix/hook/junwind/PthreadHackJni;", "", "", "nativeLoadThreadListLock", "", "lock", "Loh5/f0;", "nativeLockThreadList", "tid", "", "nativeGetPthreadHandle", "", "Lcom/tencent/matrix/hook/junwind/PthreadHackJni$PthreadInfo;", "nativeListPthread", "nativeGetPthreadInfo", "pthreadHandle", "policy", DownloadInfo.PRIORITY, "nativeSetPthreadPriority", "nativeGetTidSchedPolicy", "nativeGetTidSchedPriority", "nativeGetSchedPriorityMin", "nativeGetSchedPriorityMax", "nativeSetTidSchedPolicy", "nativeGetTidNice", "nice", "nativeSetTidNice", "", "nativeGetTidAffinity", "cpuCores", "nativeSetTidAffinity", "nativeGetErrno", "error", "nativeSetErrno", "nativeGetCpuCore", "nativeTestCreateThreadWithAttr", "nativeTestGetThreadTid", "PthreadInfo", "gh/e", "matrix-hooks_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes8.dex */
public final class PthreadHackJni {

    /* renamed from: c, reason: collision with root package name */
    public static final PthreadHackJni f34067c = new PthreadHackJni();

    /* renamed from: a, reason: collision with root package name */
    public static final g f34065a = h.a(f.f247102d);

    /* renamed from: b, reason: collision with root package name */
    public static int f34066b = -1;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u00a2\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0006\n\u0004\b\b\u0010\u0007\u00a8\u0006\r"}, d2 = {"Lcom/tencent/matrix/hook/junwind/PthreadHackJni$PthreadInfo;", "", "", "pthread", "J", "", "policy", "I", DownloadInfo.PRIORITY, "<init>", "(JII)V", "Companion", "com/tencent/matrix/hook/junwind/a", "matrix-hooks_release"}, k = 1, mv = {1, 4, 2})
    public static final class PthreadInfo {
        public static final a Companion = new a(null);
        public static final int SCHED_BATCH = 3;
        public static final int SCHED_DEADLINE = 6;
        public static final int SCHED_FIFO = 1;
        public static final int SCHED_IDLE = 5;
        public static final int SCHED_NORMAL = 0;
        public static final int SCHED_RR = 2;
        public int policy;
        public int priority;
        public long pthread;

        public PthreadInfo(long j16, int i16, int i17) {
            this.pthread = j16;
            this.policy = i16;
            this.priority = i17;
        }
    }

    public static final boolean[] b(int i16) {
        f34067c.a();
        return nativeGetTidAffinity(i16);
    }

    public static final l c(int i16) {
        f34067c.a();
        return new l(Integer.valueOf(nativeGetTidSchedPolicy(i16)), Integer.valueOf(nativeGetTidSchedPriority(i16)));
    }

    public static final boolean d() {
        boolean z16 = JUnwindJni.f34058a;
        return JUnwindJni.f34058a && f34066b == 0;
    }

    public static final void e(boolean z16) {
        f34067c.a();
        g gVar = f34065a;
        if (z16) {
            Boolean bool = (Boolean) ((ThreadLocal) ((n) gVar).getValue()).get();
            if (bool != null) {
                bool.booleanValue();
            }
            ((ThreadLocal) ((n) gVar).getValue()).set(Boolean.TRUE);
        } else {
            ((ThreadLocal) ((n) gVar).getValue()).set(Boolean.FALSE);
        }
        nativeLockThreadList(z16);
    }

    public static final int f(int i16, boolean[] zArr) {
        f34067c.a();
        return nativeSetTidAffinity(i16, zArr);
    }

    public static final native int nativeGetCpuCore();

    public static final native int nativeGetErrno();

    public static final native long nativeGetPthreadHandle(int tid);

    public static final native PthreadInfo nativeGetPthreadInfo(int tid);

    public static final native int nativeGetSchedPriorityMax(int policy);

    public static final native int nativeGetSchedPriorityMin(int policy);

    public static final native boolean[] nativeGetTidAffinity(int tid);

    public static final native int nativeGetTidNice(int tid);

    public static final native int nativeGetTidSchedPolicy(int tid);

    public static final native int nativeGetTidSchedPriority(int tid);

    public static final native Map<Integer, PthreadInfo> nativeListPthread();

    public static final native int nativeLoadThreadListLock();

    public static final native void nativeLockThreadList(boolean z16);

    public static final native int nativeSetErrno(int error);

    public static final native int nativeSetPthreadPriority(long pthreadHandle, int policy, int priority);

    public static final native int nativeSetTidAffinity(int tid, boolean[] cpuCores);

    public static final native int nativeSetTidNice(int tid, int nice);

    public static final native int nativeSetTidSchedPolicy(int tid, int policy, int priority);

    public static final native int nativeTestCreateThreadWithAttr(int policy, int priority);

    public static final native int nativeTestGetThreadTid();

    public final void a() {
        if (!d()) {
            throw new RuntimeException("Check #isSupported() before calling!");
        }
    }
}
