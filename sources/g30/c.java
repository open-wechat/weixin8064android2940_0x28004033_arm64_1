package g30;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f235335d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f235336e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f235337f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c[] f235338g;

    static {
        c cVar = new c("Success", 0);
        f235335d = cVar;
        c cVar2 = new c("PrepareError", 1);
        f235336e = cVar2;
        c cVar3 = new c("DBError", 2);
        f235337f = cVar3;
        c[] cVarArr = {cVar, cVar2, cVar3, new c("Error", 3)};
        f235338g = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f235338g.clone();
    }
}
