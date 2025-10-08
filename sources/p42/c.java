package p42;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f324215d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f324216e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c[] f324217f;

    static {
        c cVar = new c("Finder", 0);
        f324215d = cVar;
        c cVar2 = new c("Other", 1);
        f324216e = cVar2;
        c[] cVarArr = {cVar, cVar2};
        f324217f = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f324217f.clone();
    }
}
