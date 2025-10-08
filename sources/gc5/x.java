package gc5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class x {

    /* renamed from: d, reason: collision with root package name */
    public static final x f237459d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ x[] f237460e;

    static {
        x xVar = new x("Android", 0);
        x xVar2 = new x("CrossPlatform", 1);
        f237459d = xVar2;
        x[] xVarArr = {xVar, xVar2};
        f237460e = xVarArr;
        wh5.b.a(xVarArr);
    }

    public x(String str, int i16) {
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) f237460e.clone();
    }
}
