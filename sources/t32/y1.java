package t32;

import gl.w4;

/* loaded from: classes2.dex */
public final class y1 extends w4 {

    /* renamed from: p */
    public static final ht4.e0 f360541p = w4.initAutoDBInfo(y1.class);

    public boolean equals(Object obj) {
        return (obj instanceof y1) && ((y1) obj).systemRowid == this.systemRowid;
    }

    @Override // gl.w4, ht4.f0
    public ht4.e0 getDBInfo() {
        ht4.e0 info = f360541p;
        kotlin.jvm.internal.o.f(info, "info");
        return info;
    }

    public int hashCode() {
        return (int) this.systemRowid;
    }
}
