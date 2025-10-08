package j93;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f278651d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f278652e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f278653f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f278654g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f278655h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ c[] f278656i;

    static {
        c cVar = new c("EXPANDED", 0);
        f278651d = cVar;
        c cVar2 = new c("COLLAPSED", 1);
        f278652e = cVar2;
        c cVar3 = new c("ANCHORED", 2);
        f278653f = cVar3;
        c cVar4 = new c("HIDDEN", 3);
        f278654g = cVar4;
        c cVar5 = new c("DRAGGING", 4);
        f278655h = cVar5;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5};
        f278656i = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f278656i.clone();
    }
}
