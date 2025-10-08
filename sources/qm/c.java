package qm;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class c {

    /* renamed from: e, reason: collision with root package name */
    public static final c f338052e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f338053f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f338054g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ c[] f338055h;

    /* renamed from: d, reason: collision with root package name */
    public final int f338056d;

    static {
        c cVar = new c("Other", 0, 0);
        f338052e = cVar;
        c cVar2 = new c("Self", 1, 1);
        f338053f = cVar2;
        c cVar3 = new c("FileHelper", 2, 2);
        f338054g = cVar3;
        c[] cVarArr = {cVar, cVar2, cVar3};
        f338055h = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16, int i17) {
        this.f338056d = i17;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f338055h.clone();
    }
}
