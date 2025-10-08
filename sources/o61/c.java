package o61;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f316798d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f316799e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c[] f316800f;

    static {
        c cVar = new c("ORIGIN", 0);
        f316798d = cVar;
        c cVar2 = new c("NO_REFERRER", 1);
        f316799e = cVar2;
        c[] cVarArr = {cVar, cVar2};
        f316800f = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f316800f.clone();
    }
}
