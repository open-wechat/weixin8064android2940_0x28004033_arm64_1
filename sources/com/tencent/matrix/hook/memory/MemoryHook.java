package com.tencent.matrix.hook.memory;

import eh.a;
import eh.b;
import java.util.HashSet;
import java.util.Set;
import vi.j;

/* loaded from: classes11.dex */
public class MemoryHook extends b {

    /* renamed from: k, reason: collision with root package name */
    public static final MemoryHook f34079k = new MemoryHook();

    /* renamed from: d, reason: collision with root package name */
    public int f34082d;

    /* renamed from: e, reason: collision with root package name */
    public int f34083e;

    /* renamed from: g, reason: collision with root package name */
    public boolean f34085g;

    /* renamed from: i, reason: collision with root package name */
    public boolean f34087i;

    /* renamed from: b, reason: collision with root package name */
    public final Set f34080b = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    public final Set f34081c = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public int f34084f = 10485760;

    /* renamed from: h, reason: collision with root package name */
    public final int f34086h = 524288;

    /* renamed from: j, reason: collision with root package name */
    public boolean f34088j = false;

    private native void dumpNative(String str, String str2);

    private native void enableJavaStacktraceNative(boolean z16);

    private native void enableMmapHookNative(boolean z16);

    private native void enableStacktraceNative(boolean z16);

    private native void installHooksNative(String[] strArr, String[] strArr2, boolean z16);

    private native void setJavaStacktraceThresholdNative(int i16);

    private native void setStacktraceLogThresholdNative(int i16);

    private native void setTracingAllocSizeRangeNative(int i16, int i17);

    @Override // eh.b
    public String a() {
        return "matrix-memoryhook";
    }

    @Override // eh.b
    public boolean b() {
        int i16;
        int i17 = this.f34082d;
        if (i17 < 0 || ((i16 = this.f34083e) != 0 && i16 < i17)) {
            throw new IllegalArgumentException("sizes should not be negative and maxSize should be 0 or greater than minSize: min = " + this.f34082d + ", max = " + this.f34083e);
        }
        j.a("Matrix.MemoryHook", "enable mmap? " + this.f34087i, new Object[0]);
        enableMmapHookNative(this.f34087i);
        setTracingAllocSizeRangeNative(this.f34082d, this.f34083e);
        setStacktraceLogThresholdNative(this.f34084f);
        enableStacktraceNative(this.f34085g);
        enableJavaStacktraceNative(false);
        setJavaStacktraceThresholdNative(this.f34086h);
        return true;
    }

    @Override // eh.b
    public boolean c(boolean z16) {
        if (!this.f34088j) {
            j.c("Matrix.MemoryHook", "#onHook, installHooksNative: debug=" + z16, new Object[0]);
            installHooksNative((String[]) ((HashSet) this.f34080b).toArray(new String[0]), (String[]) ((HashSet) this.f34081c).toArray(new String[0]), z16);
            this.f34088j = true;
        }
        return true;
    }

    public void d(String str, String str2) {
        if (this.f221298a == a.COMMIT_SUCCESS) {
            dumpNative(str, str2);
        }
    }
}
