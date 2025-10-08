package sh0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class v {

    /* renamed from: e, reason: collision with root package name */
    public static final v f356151e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ v[] f356152f;

    /* renamed from: d, reason: collision with root package name */
    public final int f356153d;

    static {
        v vVar = new v("SEIMode_OFF", 0, 0);
        v vVar2 = new v("SEIMode_GAMEREPORT", 1, 1);
        v vVar3 = new v("SEIMode_SUBTITLE", 2, 2);
        v vVar4 = new v("SEIMode_LINKMIC", 3, 4);
        v vVar5 = new v("SEIMode_OWD", 4, 8);
        v vVar6 = new v("SEIMode_ANCHOR_INFO", 5, 16);
        f356151e = vVar6;
        v[] vVarArr = {vVar, vVar2, vVar3, vVar4, vVar5, vVar6, new v("SEIMODE_GESTUREINFO", 6, 32), new v("SEIMODE_ANCHOR_MASK", 7, 128), new v("SEIMODE_KTV_SINGER", 8, 256)};
        f356152f = vVarArr;
        wh5.b.a(vVarArr);
    }

    public v(String str, int i16, int i17) {
        this.f356153d = i17;
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) f356152f.clone();
    }

    public final int h() {
        return this.f356153d;
    }
}
