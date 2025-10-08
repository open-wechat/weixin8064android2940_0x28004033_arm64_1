package ia4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final n f268992d;

    /* renamed from: e, reason: collision with root package name */
    public static final n f268993e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ n[] f268994f;

    static {
        n nVar = new n("MODE_ONLY_PANEL", 0);
        f268992d = nVar;
        n nVar2 = new n("MODE_WITH_KEYBOARD", 1);
        f268993e = nVar2;
        n[] nVarArr = {nVar, nVar2};
        f268994f = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16) {
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f268994f.clone();
    }
}
