package jh1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class d1 {

    /* renamed from: d, reason: collision with root package name */
    public static final d1 f279930d;

    /* renamed from: e, reason: collision with root package name */
    public static final d1 f279931e;

    /* renamed from: f, reason: collision with root package name */
    public static final d1 f279932f;

    /* renamed from: g, reason: collision with root package name */
    public static final d1 f279933g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ d1[] f279934h;

    static {
        d1 d1Var = new d1("SUCCESS", 0);
        f279930d = d1Var;
        d1 d1Var2 = new d1("PACKAGE_BUSY", 1);
        f279931e = d1Var2;
        d1 d1Var3 = new d1("DEVICE_BUSY_RECOVER", 2);
        f279932f = d1Var3;
        d1 d1Var4 = new d1("DEVICE_BUSY_BACKUP", 3);
        f279933g = d1Var4;
        d1[] d1VarArr = {d1Var, d1Var2, d1Var3, d1Var4};
        f279934h = d1VarArr;
        wh5.b.a(d1VarArr);
    }

    public d1(String str, int i16) {
    }

    public static d1 valueOf(String str) {
        return (d1) Enum.valueOf(d1.class, str);
    }

    public static d1[] values() {
        return (d1[]) f279934h.clone();
    }
}
