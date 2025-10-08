package mq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f306192d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ e[] f306193e;

    static {
        e eVar = new e("Framewise", 0);
        e eVar2 = new e("Normal", 1);
        f306192d = eVar2;
        e[] eVarArr = {eVar, eVar2, new e("Global", 2), new e("Thumbnail", 3)};
        f306193e = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f306193e.clone();
    }
}
