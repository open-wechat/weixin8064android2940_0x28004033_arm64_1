package uw0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class p0 {

    /* renamed from: d, reason: collision with root package name */
    public static final p0 f376347d;

    /* renamed from: e, reason: collision with root package name */
    public static final p0 f376348e;

    /* renamed from: f, reason: collision with root package name */
    public static final p0 f376349f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ p0[] f376350g;

    static {
        p0 p0Var = new p0("Normal", 0);
        f376347d = p0Var;
        p0 p0Var2 = new p0("SingleMode", 1);
        f376348e = p0Var2;
        p0 p0Var3 = new p0("SingleVoiceMode", 2);
        f376349f = p0Var3;
        p0[] p0VarArr = {p0Var, p0Var2, p0Var3};
        f376350g = p0VarArr;
        wh5.b.a(p0VarArr);
    }

    public p0(String str, int i16) {
    }

    public static p0 valueOf(String str) {
        return (p0) Enum.valueOf(p0.class, str);
    }

    public static p0[] values() {
        return (p0[]) f376350g.clone();
    }
}
