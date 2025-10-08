package pb3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f326400d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f326401e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f326402f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f326403g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ c[] f326404h;

    static {
        c cVar = new c("Insert", 0);
        f326400d = cVar;
        c cVar2 = new c("Remove", 1);
        f326401e = cVar2;
        c cVar3 = new c("Move", 2);
        f326402f = cVar3;
        c cVar4 = new c("Change", 3);
        f326403g = cVar4;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4};
        f326404h = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f326404h.clone();
    }
}
