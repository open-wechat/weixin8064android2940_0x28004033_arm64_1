package a44;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f977a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static int f978b = 20;

    /* renamed from: c, reason: collision with root package name */
    public static float f979c = 16.0f;

    /* renamed from: d, reason: collision with root package name */
    public static int f980d;

    public final void a() {
        SharedPreferences sharedPreferencesD = a3.d();
        int i16 = sharedPreferencesD != null ? sharedPreferencesD.getInt("current_draw_fps", 20) : 20;
        f978b = i16;
        f979c = (1000.0f / i16) - 20;
        if (i16 == 2) {
            kp.h.b("MicroMsg.DynamicBgSurfaceView", "alvinluo updateAlphaAnimation %d", 1500L);
            lp.f.f298955n = 1500L;
        }
        m2.j("MicroMsg.DynamicBackgroundConfig", "computeSleepTimePerFrame: %f, fps: %d, DEFAULT_DRAW_FPS: %d", Float.valueOf(f979c), Integer.valueOf(f978b), 20);
    }
}
