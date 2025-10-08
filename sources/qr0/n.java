package qr0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final n f339203d;

    /* renamed from: e, reason: collision with root package name */
    public static final n f339204e;

    /* renamed from: f, reason: collision with root package name */
    public static final n f339205f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ n[] f339206g;

    static {
        n nVar = new n("Idle", 0);
        f339203d = nVar;
        n nVar2 = new n("DraggingItem", 1);
        f339204e = nVar2;
        n nVar3 = new n("Scaling", 2);
        f339205f = nVar3;
        n[] nVarArr = {nVar, nVar2, nVar3};
        f339206g = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16) {
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f339206g.clone();
    }
}
