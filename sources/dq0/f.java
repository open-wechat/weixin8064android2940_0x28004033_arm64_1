package dq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f215435d;

    /* renamed from: e, reason: collision with root package name */
    public static final f f215436e;

    /* renamed from: f, reason: collision with root package name */
    public static final f f215437f;

    /* renamed from: g, reason: collision with root package name */
    public static final f f215438g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ f[] f215439h;

    static {
        f fVar = new f("TITLE", 0);
        f215435d = fVar;
        f fVar2 = new f("DESCRIPTION", 1);
        f215436e = fVar2;
        f fVar3 = new f("FANCY_TEXT", 2);
        f215437f = fVar3;
        f fVar4 = new f("CAPTION", 3);
        f215438g = fVar4;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4};
        f215439h = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f215439h.clone();
    }
}
