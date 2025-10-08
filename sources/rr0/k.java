package rr0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final k f348668d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f348669e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ k[] f348670f;

    static {
        k kVar = new k("NormalTrim", 0);
        f348668d = kVar;
        k kVar2 = new k("AutoScrollTrim", 1);
        f348669e = kVar2;
        k[] kVarArr = {kVar, kVar2};
        f348670f = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f348670f.clone();
    }
}
