package t23;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f360344d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f360345e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f360346f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f360347g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f360348h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ c[] f360349i;

    static {
        c cVar = new c("NONE", 0);
        f360344d = cVar;
        c cVar2 = new c("PORTRAIT", 1);
        f360345e = cVar2;
        c cVar3 = new c("LANDSCAPE", 2);
        f360346f = cVar3;
        c cVar4 = new c("REVERSE_PORTRAIT", 3);
        f360347g = cVar4;
        c cVar5 = new c("REVERSE_LANDSCAPE", 4);
        f360348h = cVar5;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5};
        f360349i = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f360349i.clone();
    }
}
