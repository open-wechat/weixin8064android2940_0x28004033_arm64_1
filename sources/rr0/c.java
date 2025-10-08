package rr0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f348657d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f348658e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f348659f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c[] f348660g;

    static {
        c cVar = new c("TouchLeft", 0);
        f348657d = cVar;
        c cVar2 = new c("TouchRight", 1);
        f348658e = cVar2;
        c cVar3 = new c("LongPressDrag", 2);
        f348659f = cVar3;
        c[] cVarArr = {cVar, cVar2, cVar3};
        f348660g = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f348660g.clone();
    }
}
