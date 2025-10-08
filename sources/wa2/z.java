package wa2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class z {

    /* renamed from: d, reason: collision with root package name */
    public static final z f390198d;

    /* renamed from: e, reason: collision with root package name */
    public static final z f390199e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ z[] f390200f;

    static {
        z zVar = new z("ATTACH_LEFT", 0);
        f390198d = zVar;
        z zVar2 = new z("AUTO", 1);
        f390199e = zVar2;
        z[] zVarArr = {zVar, zVar2};
        f390200f = zVarArr;
        wh5.b.a(zVarArr);
    }

    public z(String str, int i16) {
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f390200f.clone();
    }
}
