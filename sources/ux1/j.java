package ux1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ j[] f376747d;

    static {
        j[] jVarArr = {new j("EXPOSURE", 0, 0), new j("INOUT", 1, 1), new j("INOUT_WITHOUT_78EVENT", 2, 2)};
        f376747d = jVarArr;
        wh5.b.a(jVarArr);
    }

    public j(String str, int i16, int i17) {
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f376747d.clone();
    }
}
