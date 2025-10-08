package fk2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class y2 {

    /* renamed from: e, reason: collision with root package name */
    public static final y2 f230700e;

    /* renamed from: f, reason: collision with root package name */
    public static final y2 f230701f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ y2[] f230702g;

    /* renamed from: d, reason: collision with root package name */
    public final int f230703d;

    static {
        y2 y2Var = new y2("ACTION_BUTTON", 0, com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX);
        f230700e = y2Var;
        y2 y2Var2 = new y2("BOTTOM_BAR", 1, 160);
        f230701f = y2Var2;
        y2[] y2VarArr = {y2Var, y2Var2};
        f230702g = y2VarArr;
        wh5.b.a(y2VarArr);
    }

    public y2(String str, int i16, int i17) {
        this.f230703d = i17;
    }

    public static y2 valueOf(String str) {
        return (y2) Enum.valueOf(y2.class, str);
    }

    public static y2[] values() {
        return (y2[]) f230702g.clone();
    }
}
