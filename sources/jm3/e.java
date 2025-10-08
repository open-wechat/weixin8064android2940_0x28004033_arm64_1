package jm3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f281267d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f281268e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f281269f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ e[] f281270g;

    static {
        e eVar = new e("PLAY", 0);
        f281267d = eVar;
        e eVar2 = new e("SWITCH", 1);
        f281268e = eVar2;
        e eVar3 = new e("SWITCH_DEFAULT", 2);
        f281269f = eVar3;
        e[] eVarArr = {eVar, eVar2, eVar3, new e("MORE", 3)};
        f281270g = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f281270g.clone();
    }
}
