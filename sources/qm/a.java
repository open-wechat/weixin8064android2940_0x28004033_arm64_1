package qm;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final a f338044e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f338045f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ a[] f338046g;

    /* renamed from: d, reason: collision with root package name */
    public final int f338047d;

    static {
        a aVar = new a("SingleChat", 0, 1);
        f338044e = aVar;
        a aVar2 = new a("ChatRoom", 1, 2);
        f338045f = aVar2;
        a[] aVarArr = {aVar, aVar2};
        f338046g = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, int i17) {
        this.f338047d = i17;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f338046g.clone();
    }
}
