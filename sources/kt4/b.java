package kt4;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public class b {

    /* renamed from: b, reason: collision with root package name */
    public static final b f294019b = new b("NO_CHANGE");

    /* renamed from: c, reason: collision with root package name */
    public static final b f294020c = new b("INSERT");

    /* renamed from: d, reason: collision with root package name */
    public static final b f294021d = new b("UPDATE");

    /* renamed from: e, reason: collision with root package name */
    public static final b f294022e = new b("DELETE");

    /* renamed from: f, reason: collision with root package name */
    public static final b f294023f = new b("BATCH");

    /* renamed from: a, reason: collision with root package name */
    public final String f294024a;

    public b(String name) {
        o.g(name, "name");
        this.f294024a = name;
    }

    public String toString() {
        return this.f294024a;
    }
}
