package tt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class c0 {

    /* renamed from: e, reason: collision with root package name */
    public static final c0 f366873e;

    /* renamed from: f, reason: collision with root package name */
    public static final c0 f366874f;

    /* renamed from: g, reason: collision with root package name */
    public static final c0 f366875g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ c0[] f366876h;

    /* renamed from: d, reason: collision with root package name */
    public final String f366877d;

    static {
        c0 c0Var = new c0("TaskDetail", 0, "/task_detail");
        f366873e = c0Var;
        c0 c0Var2 = new c0("MigrationTypeSelect", 1, "/migration_type_select");
        f366874f = c0Var2;
        c0 c0Var3 = new c0("GuestEntry", 2, "/guest_entry");
        f366875g = c0Var3;
        c0[] c0VarArr = {c0Var, c0Var2, c0Var3};
        f366876h = c0VarArr;
        wh5.b.a(c0VarArr);
    }

    public c0(String str, int i16, String str2) {
        this.f366877d = str2;
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) f366876h.clone();
    }
}
