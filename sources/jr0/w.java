package jr0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class w {

    /* renamed from: d, reason: collision with root package name */
    public static final w f282985d;

    /* renamed from: e, reason: collision with root package name */
    public static final w f282986e;

    /* renamed from: f, reason: collision with root package name */
    public static final w f282987f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ w[] f282988g;

    static {
        w wVar = new w("ALBUM", 0);
        f282985d = wVar;
        w wVar2 = new w("FRONT_CAMERA", 1);
        f282986e = wVar2;
        w wVar3 = new w("BACK_CAMERA", 2);
        f282987f = wVar3;
        w[] wVarArr = {wVar, wVar2, wVar3};
        f282988g = wVarArr;
        wh5.b.a(wVarArr);
    }

    public w(String str, int i16) {
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) f282988g.clone();
    }
}
