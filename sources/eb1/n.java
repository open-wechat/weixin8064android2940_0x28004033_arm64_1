package eb1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final n f220066d;

    /* renamed from: e, reason: collision with root package name */
    public static final n f220067e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ n[] f220068f;

    static {
        n nVar = new n("NONE", 0);
        n nVar2 = new n("SILENT", 1);
        f220066d = nVar2;
        n nVar3 = new n("WITH_CONFIRM_DIALOG", 2);
        f220067e = nVar3;
        n[] nVarArr = {nVar, nVar2, nVar3};
        f220068f = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16) {
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f220068f.clone();
    }
}
