package jq;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class r0 {

    /* renamed from: d, reason: collision with root package name */
    public static final r0 f281995d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ r0[] f281996e;

    static {
        r0 r0Var = new r0("Init", 0);
        r0 r0Var2 = new r0("Checking", 1);
        r0 r0Var3 = new r0("Syncing", 2);
        r0 r0Var4 = new r0("WaitWifi", 3);
        r0 r0Var5 = new r0("WaitLoadMore", 4);
        r0 r0Var6 = new r0("End", 5);
        f281995d = r0Var6;
        r0[] r0VarArr = {r0Var, r0Var2, r0Var3, r0Var4, r0Var5, r0Var6};
        f281996e = r0VarArr;
        wh5.b.a(r0VarArr);
    }

    public r0(String str, int i16) {
    }

    public static r0 valueOf(String str) {
        return (r0) Enum.valueOf(r0.class, str);
    }

    public static r0[] values() {
        return (r0[]) f281996e.clone();
    }
}
