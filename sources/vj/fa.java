package vj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class fa {

    /* renamed from: e, reason: collision with root package name */
    public static final fa f383056e;

    /* renamed from: f, reason: collision with root package name */
    public static final fa f383057f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ fa[] f383058g;

    /* renamed from: d, reason: collision with root package name */
    public final int f383059d;

    static {
        fa faVar = new fa("wecoin", 0, 1);
        f383056e = faVar;
        fa faVar2 = new fa("bind_qqmusic_vip", 1, 2);
        f383057f = faVar2;
        fa[] faVarArr = {faVar, faVar2};
        f383058g = faVarArr;
        wh5.b.a(faVarArr);
    }

    public fa(String str, int i16, int i17) {
        this.f383059d = i17;
    }

    public static fa valueOf(String str) {
        return (fa) Enum.valueOf(fa.class, str);
    }

    public static fa[] values() {
        return (fa[]) f383058g.clone();
    }
}
