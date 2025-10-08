package qf1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class w {

    /* renamed from: d, reason: collision with root package name */
    public static final w f336492d;

    /* renamed from: e, reason: collision with root package name */
    public static final w f336493e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ w[] f336494f;

    static {
        w wVar = new w("Finder", 0);
        f336492d = wVar;
        w wVar2 = new w("Biz", 1);
        f336493e = wVar2;
        w[] wVarArr = {wVar, wVar2};
        f336494f = wVarArr;
        wh5.b.a(wVarArr);
    }

    public w(String str, int i16) {
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) f336494f.clone();
    }
}
