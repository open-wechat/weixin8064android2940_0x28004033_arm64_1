package qb2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class pa {

    /* renamed from: d, reason: collision with root package name */
    public static final pa f334795d;

    /* renamed from: e, reason: collision with root package name */
    public static final pa f334796e;

    /* renamed from: f, reason: collision with root package name */
    public static final pa f334797f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ pa[] f334798g;

    static {
        pa paVar = new pa("OnPause", 0);
        f334795d = paVar;
        pa paVar2 = new pa("OnStop", 1);
        f334796e = paVar2;
        pa paVar3 = new pa("GainFail", 2);
        f334797f = paVar3;
        pa[] paVarArr = {paVar, paVar2, paVar3};
        f334798g = paVarArr;
        wh5.b.a(paVarArr);
    }

    public pa(String str, int i16) {
    }

    public static pa valueOf(String str) {
        return (pa) Enum.valueOf(pa.class, str);
    }

    public static pa[] values() {
        return (pa[]) f334798g.clone();
    }
}
