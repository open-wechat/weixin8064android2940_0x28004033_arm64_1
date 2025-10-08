package j82;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f278527d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f278528e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f278529f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ e[] f278530g;

    static {
        e eVar = new e("ANCHOR_SLOT", 0);
        f278527d = eVar;
        e eVar2 = new e("ONLY_LIVE_SLOT", 1);
        f278528e = eVar2;
        e eVar3 = new e("ONLY_FULL_ANIM_SLOT", 2);
        f278529f = eVar3;
        e[] eVarArr = {eVar, eVar2, eVar3};
        f278530g = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f278530g.clone();
    }
}
