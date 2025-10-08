package ju0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f284154d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f284155e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f284156f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c[] f284157g;

    static {
        c cVar = new c("PICTURE", 0);
        f284154d = cVar;
        c cVar2 = new c("VIDEO", 1);
        f284155e = cVar2;
        c cVar3 = new c("OTHERS", 2);
        f284156f = cVar3;
        c[] cVarArr = {cVar, cVar2, cVar3};
        f284157g = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f284157g.clone();
    }
}
