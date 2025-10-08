package sj4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ c[] f356817d;

    static {
        c[] cVarArr = {new c("None", 0, 0), new c("ClosePrefetchKeepA8key", 1, 1), new c("ClosePrefetchAndA8key", 2, 2)};
        f356817d = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16, int i17) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f356817d.clone();
    }
}
