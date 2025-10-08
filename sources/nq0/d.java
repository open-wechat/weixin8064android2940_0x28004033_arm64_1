package nq0;

import java.util.EnumSet;
import kotlin.jvm.internal.o;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f313319d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f313320e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f313321f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d[] f313322g;

    static {
        d dVar = new d("None", 0);
        f313319d = dVar;
        d dVar2 = new d("NoAnimation", 1);
        f313320e = dVar2;
        d dVar3 = new d("Layout", 2);
        f313321f = dVar3;
        d[] dVarArr = {dVar, dVar2, dVar3};
        f313322g = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f313322g.clone();
    }

    public final EnumSet a(d other) {
        o.g(other, "other");
        EnumSet enumSetOf = EnumSet.of(this, other);
        o.f(enumSetOf, "of(...)");
        return enumSetOf;
    }
}
