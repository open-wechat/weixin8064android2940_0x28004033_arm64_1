package ua2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f371652d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f371653e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ e[] f371654f;

    static {
        e eVar = new e("Circle", 0);
        f371652d = eVar;
        e eVar2 = new e("Rect", 1);
        f371653e = eVar2;
        e[] eVarArr = {eVar, eVar2};
        f371654f = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f371654f.clone();
    }
}
