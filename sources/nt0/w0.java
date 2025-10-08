package nt0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class w0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ w0[] f314515d;

    static {
        w0[] w0VarArr = {new w0("RECOMMEND_FEEDS_UNDEFINED", 0, 0), new w0("RECOMMEND_FEEDS_CLOSE", 1, 1), new w0("RECOMMEND_FEEDS_OPEN", 2, 2)};
        f314515d = w0VarArr;
        wh5.b.a(w0VarArr);
    }

    public w0(String str, int i16, int i17) {
    }

    public static w0 valueOf(String str) {
        return (w0) Enum.valueOf(w0.class, str);
    }

    public static w0[] values() {
        return (w0[]) f314515d.clone();
    }
}
