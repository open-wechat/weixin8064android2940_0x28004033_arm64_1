package jq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f282021d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f282022e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f282023f;

    static {
        a aVar = new a("Enable", 0);
        f282021d = aVar;
        a aVar2 = new a("Disable", 1);
        f282022e = aVar2;
        a[] aVarArr = {aVar, aVar2};
        f282023f = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f282023f.clone();
    }
}
