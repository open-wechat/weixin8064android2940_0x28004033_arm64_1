package wi1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f392190d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f392191e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c[] f392192f;

    static {
        c cVar = new c("LOGIN_UIN_SAME", 0, 0);
        f392190d = cVar;
        c cVar2 = new c("NO_LOGIN", 1, 1);
        f392191e = cVar2;
        c[] cVarArr = {cVar, cVar2, new c("NONE", 2, 99)};
        f392192f = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16, int i17) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f392192f.clone();
    }
}
