package kj5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final n f290763d;

    /* renamed from: e, reason: collision with root package name */
    public static final n f290764e;

    /* renamed from: f, reason: collision with root package name */
    public static final n f290765f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ n[] f290766g;

    static {
        n nVar = new n("FORCE_FLEXIBILITY", 0);
        f290763d = nVar;
        n nVar2 = new n("NULLABLE", 1);
        f290764e = nVar2;
        n nVar3 = new n("NOT_NULL", 2);
        f290765f = nVar3;
        n[] nVarArr = {nVar, nVar2, nVar3};
        f290766g = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16) {
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f290766g.clone();
    }
}
