package no0;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.p0;

/* loaded from: classes5.dex */
public final class e {

    /* renamed from: c, reason: collision with root package name */
    public static final e f312945c;

    /* renamed from: d, reason: collision with root package name */
    public static final e f312946d;

    /* renamed from: a, reason: collision with root package name */
    public final List f312947a;

    /* renamed from: b, reason: collision with root package name */
    public final String f312948b;

    static {
        p0 p0Var = p0.f327427d;
        f312945c = new e(p0Var, "EMPTY");
        f312946d = new e(p0Var, NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN);
    }

    public e(List options, String name) {
        o.g(options, "options");
        o.g(name, "name");
        this.f312947a = options;
        this.f312948b = name;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o.b(this.f312947a, eVar.f312947a) && o.b(this.f312948b, eVar.f312948b);
    }

    public int hashCode() {
        return (this.f312947a.hashCode() * 31) + this.f312948b.hashCode();
    }

    public String toString() {
        return "HandleBoxShowOption(options=" + this.f312947a + ", name=" + this.f312948b + ')';
    }
}
