package cz;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final j f206949d;

    /* renamed from: e, reason: collision with root package name */
    public static final j f206950e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f206951f;

    /* renamed from: g, reason: collision with root package name */
    public static final j f206952g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ j[] f206953h;

    static {
        j jVar = new j("Unknown", 0);
        f206949d = jVar;
        j jVar2 = new j("Running", 1);
        f206950e = jVar2;
        j jVar3 = new j("Failed", 2);
        f206951f = jVar3;
        j jVar4 = new j("Success", 3);
        f206952g = jVar4;
        j[] jVarArr = {jVar, jVar2, jVar3, jVar4};
        f206953h = jVarArr;
        wh5.b.a(jVarArr);
    }

    public j(String str, int i16) {
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f206953h.clone();
    }
}
