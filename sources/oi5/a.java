package oi5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f320090d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f320091e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f320092f;

    static {
        a aVar = new a("CALL_BY_NAME", 0);
        f320090d = aVar;
        a aVar2 = new a("POSITIONAL_CALL", 1);
        f320091e = aVar2;
        a[] aVarArr = {aVar, aVar2};
        f320092f = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f320092f.clone();
    }
}
