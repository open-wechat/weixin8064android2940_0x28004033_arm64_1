package kb3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class v {

    /* renamed from: d, reason: collision with root package name */
    public static final v f288251d;

    /* renamed from: e, reason: collision with root package name */
    public static final v f288252e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ v[] f288253f;

    static {
        v vVar = new v("MOVE", 0);
        f288251d = vVar;
        v vVar2 = new v("END", 1);
        f288252e = vVar2;
        v[] vVarArr = {vVar, vVar2};
        f288253f = vVarArr;
        wh5.b.a(vVarArr);
    }

    public v(String str, int i16) {
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f288253f.clone();
    }
}
