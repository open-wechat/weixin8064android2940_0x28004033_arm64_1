package xh0;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f423634a = oh5.h.a(e0.f423632d);

    /* renamed from: b, reason: collision with root package name */
    public long f423635b;

    /* renamed from: c, reason: collision with root package name */
    public long f423636c;

    /* renamed from: d, reason: collision with root package name */
    public long f423637d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f423638e;

    public final void a(String step, long j16) {
        kotlin.jvm.internal.o.g(step, "step");
        b().add(new oh5.l(step, Long.valueOf(j16)));
    }

    public final ArrayList b() {
        return (ArrayList) ((oh5.n) this.f423634a).getValue();
    }

    public String toString() {
        if (b().isEmpty()) {
            return "NULL";
        }
        StringBuilder sb6 = new StringBuilder("PlayStep:");
        for (oh5.l lVar : b()) {
            sb6.append("(" + ((String) lVar.f319907d) + ',' + ((Number) lVar.f319908e).longValue() + ')');
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
