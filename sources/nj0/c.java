package nj0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f311836d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f311837e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f311838f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c[] f311839g;

    static {
        c cVar = new c("LOADED", 0);
        f311836d = cVar;
        c cVar2 = new c("DECODED", 1);
        f311837e = cVar2;
        c cVar3 = new c("DOWNLOADED", 2);
        f311838f = cVar3;
        c[] cVarArr = {cVar, cVar2, cVar3};
        f311839g = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f311839g.clone();
    }
}
