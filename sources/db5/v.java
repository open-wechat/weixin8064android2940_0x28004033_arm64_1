package db5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class v {

    /* renamed from: d, reason: collision with root package name */
    public static final v f209887d;

    /* renamed from: e, reason: collision with root package name */
    public static final v f209888e;

    /* renamed from: f, reason: collision with root package name */
    public static final v f209889f;

    /* renamed from: g, reason: collision with root package name */
    public static final v f209890g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ v[] f209891h;

    static {
        v vVar = new v("NONE", 0);
        f209887d = vVar;
        v vVar2 = new v("START", 1);
        f209888e = vVar2;
        v vVar3 = new v("END", 2);
        f209889f = vVar3;
        v vVar4 = new v("BOTH", 3);
        f209890g = vVar4;
        v[] vVarArr = {vVar, vVar2, vVar3, vVar4};
        f209891h = vVarArr;
        wh5.b.a(vVarArr);
    }

    public v(String str, int i16) {
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f209891h.clone();
    }
}
