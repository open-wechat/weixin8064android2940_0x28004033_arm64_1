package cj2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f24027d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f24028e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f24029f;

    static {
        a aVar = new a("Normal", 0);
        f24027d = aVar;
        a aVar2 = new a("WxForeground", 1);
        f24028e = aVar2;
        a[] aVarArr = {aVar, aVar2};
        f24029f = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f24029f.clone();
    }
}
