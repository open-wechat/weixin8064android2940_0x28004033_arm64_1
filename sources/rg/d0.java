package rg;

import android.view.Choreographer;

/* loaded from: classes10.dex */
public final class d0 implements Choreographer.FrameCallback {

    /* renamed from: e, reason: collision with root package name */
    public static Class f345256e;

    /* renamed from: d, reason: collision with root package name */
    public final Choreographer.FrameCallback f345257d;

    public d0(Choreographer.FrameCallback callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f345257d = callback;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00d3  */
    @Override // android.view.Choreographer.FrameCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void doFrame(long r11) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rg.d0.doFrame(long):void");
    }

    public boolean equals(Object obj) {
        return kotlin.jvm.internal.o.b(this.f345257d, obj);
    }

    public int hashCode() {
        return this.f345257d.hashCode();
    }
}
