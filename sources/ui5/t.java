package ui5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static final t f373315d;

    /* renamed from: e, reason: collision with root package name */
    public static final t f373316e;

    /* renamed from: f, reason: collision with root package name */
    public static final t f373317f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ t[] f373318g;

    static {
        t tVar = new t("RUNTIME", 0);
        f373315d = tVar;
        t tVar2 = new t("BINARY", 1);
        f373316e = tVar2;
        t tVar3 = new t("SOURCE", 2);
        f373317f = tVar3;
        t[] tVarArr = {tVar, tVar2, tVar3};
        f373318g = tVarArr;
        wh5.b.a(tVarArr);
    }

    public t(String str, int i16) {
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f373318g.clone();
    }
}
