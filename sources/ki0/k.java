package ki0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final k f289631d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f289632e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f289633f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ k[] f289634g;

    static {
        k kVar = new k("None", 0);
        f289631d = kVar;
        k kVar2 = new k("WaitingStartResult", 1);
        f289632e = kVar2;
        k kVar3 = new k("WaitingUpdateResult", 2);
        f289633f = kVar3;
        k[] kVarArr = {kVar, kVar2, kVar3};
        f289634g = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f289634g.clone();
    }
}
