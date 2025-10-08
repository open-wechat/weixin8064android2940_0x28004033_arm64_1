package wm4;

/* loaded from: classes13.dex */
public final class p4 {

    /* renamed from: a, reason: collision with root package name */
    public static final p4 f393894a = new p4();

    /* renamed from: b, reason: collision with root package name */
    public static int f393895b = 65;

    /* renamed from: c, reason: collision with root package name */
    public static int f393896c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f393897d = 60;

    /* renamed from: e, reason: collision with root package name */
    public static int f393898e = 100;

    /* renamed from: f, reason: collision with root package name */
    public static int f393899f = 30;

    /* renamed from: g, reason: collision with root package name */
    public static int f393900g;

    /* renamed from: h, reason: collision with root package name */
    public static int f393901h;

    /* renamed from: i, reason: collision with root package name */
    public static di5.p f393902i;

    static {
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("xlab_effect_config");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XLabEffectConfig", "config is : " + f393895b + ", " + f393896c + ", " + f393897d + ", " + f393898e + ", " + f393899f, null);
        f393900g = r4VarH.getInt("start_count", f393900g);
        f393901h = r4VarH.getInt("end_count", f393901h);
        StringBuilder sb6 = new StringBuilder("count track is : ");
        sb6.append(f393900g);
        sb6.append(", ");
        sb6.append(f393901h);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XLabEffectConfig", sb6.toString(), null);
    }

    public final void a(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XLabEffectConfig", "setConfig: " + i16 + ", " + i17, null);
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("xlab_effect_config");
        if (i16 == 0) {
            f393895b = i17;
            r4VarH.putInt("skin_smooth", i17);
        } else if (i16 == 1) {
            f393896c = i17;
            r4VarH.putInt("eye_morph", i17);
        } else if (i16 == 2) {
            f393897d = i17;
            r4VarH.putInt("face_morph", i17);
        } else if (i16 == 3) {
            f393898e = i17;
            r4VarH.putInt("skin_bright", i17);
        } else if (i16 == 4) {
            f393899f = i17;
            r4VarH.putInt("eye_bright", i17);
        }
        di5.p pVar = f393902i;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(i16), Integer.valueOf(i17));
        }
    }
}
