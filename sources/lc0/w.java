package lc0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class w {

    /* renamed from: d, reason: collision with root package name */
    public static final w f297422d;

    /* renamed from: e, reason: collision with root package name */
    public static final w f297423e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ w[] f297424f;

    static {
        w wVar = new w("SEGMENT_NONE", 0);
        f297422d = wVar;
        w wVar2 = new w("SEGMENT_BLUR", 1);
        w wVar3 = new w("SEGMENT_FOCUS", 2);
        w wVar4 = new w("SEGMENT_GLASS", 3);
        f297423e = wVar4;
        w[] wVarArr = {wVar, wVar2, wVar3, wVar4, new w("SEGMENT_GLASS_PENSE", 4)};
        f297424f = wVarArr;
        wh5.b.a(wVarArr);
    }

    public w(String str, int i16) {
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) f297424f.clone();
    }
}
