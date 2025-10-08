package sq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f357914d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f357915e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f357916f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f357917g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f357918h;

    /* renamed from: i, reason: collision with root package name */
    public static final c f357919i;

    /* renamed from: m, reason: collision with root package name */
    public static final c f357920m;

    /* renamed from: n, reason: collision with root package name */
    public static final c f357921n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ c[] f357922o;

    static {
        c cVar = new c("UNDEFINED", 0);
        f357914d = cVar;
        c cVar2 = new c("PREPARE", 1);
        f357915e = cVar2;
        c cVar3 = new c("PREPARED", 2);
        f357916f = cVar3;
        c cVar4 = new c("STARTED", 3);
        f357917g = cVar4;
        c cVar5 = new c("EXPORTING", 4);
        f357918h = cVar5;
        c cVar6 = new c("PREPARE_CANCELED", 5);
        f357919i = cVar6;
        c cVar7 = new c("CANCELED", 6);
        f357920m = cVar7;
        c cVar8 = new c("COMPLETED", 7);
        f357921n = cVar8;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8};
        f357922o = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f357922o.clone();
    }
}
