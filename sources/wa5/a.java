package wa5;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class a implements j {

    /* renamed from: a, reason: collision with root package name */
    public static final a f390228a = new a();

    public void a(i level, String tag, String msg, Throwable th6) {
        kotlin.jvm.internal.o.g(level, "level");
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(msg, "msg");
        int iOrdinal = level.ordinal();
        if (iOrdinal == 2) {
            m2.j(tag, msg, th6);
            return;
        }
        if (iOrdinal == 3) {
            m2.s(tag, msg, th6);
        } else if (iOrdinal == 4) {
            m2.e(tag, msg, th6);
        } else {
            if (iOrdinal != 5) {
                return;
            }
            m2.f(tag, msg, th6);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return -1534854491;
    }

    public String toString() {
        return "AndroidLogPipeline";
    }
}
