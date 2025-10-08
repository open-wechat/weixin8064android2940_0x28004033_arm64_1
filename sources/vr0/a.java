package vr0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f385586d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f385587e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f385588f;

    static {
        a aVar = new a("Finder", 0);
        f385586d = aVar;
        a aVar2 = new a("Sns", 1);
        f385587e = aVar2;
        a[] aVarArr = {aVar, aVar2};
        f385588f = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f385588f.clone();
    }
}
