package hr4;

import android.content.Context;

/* loaded from: classes11.dex */
public class a0 {

    /* renamed from: i, reason: collision with root package name */
    public static boolean f264559i;

    /* renamed from: a, reason: collision with root package name */
    public int f264560a;

    /* renamed from: b, reason: collision with root package name */
    public int f264561b;

    /* renamed from: c, reason: collision with root package name */
    public long f264562c;

    /* renamed from: d, reason: collision with root package name */
    public long f264563d;

    /* renamed from: e, reason: collision with root package name */
    public long f264564e;

    /* renamed from: f, reason: collision with root package name */
    public long f264565f;

    /* renamed from: g, reason: collision with root package name */
    public long f264566g;

    /* renamed from: h, reason: collision with root package name */
    public final x f264567h;

    public a0(Context context) {
        w wVar = new w(context, "recovery_setting");
        this.f264567h = wVar;
        wVar.a();
        f264559i = wVar.getBoolean("setting_debug_mode", false);
        this.f264560a = Math.max(wVar.getInt("setting_threshold_1", 3), 2);
        int iMax = Math.max(wVar.getInt("setting_threshold_2", 5), 3);
        this.f264561b = iMax;
        int i16 = this.f264560a;
        if (iMax < i16) {
            this.f264561b = i16;
        }
        this.f264562c = Math.max(wVar.getLong("setting_crash_interval", 10000L), 5000L);
        this.f264563d = Math.max(wVar.getLong("setting_crash_interval_sub", 30000L), 5000L);
        this.f264564e = Math.max(wVar.getLong("setting_crash_minimal_interval", 1000L), 0L);
        this.f264565f = Math.max(wVar.getLong("setting_reset_delay", 5000L), 1000L);
        this.f264566g = Math.max(wVar.getLong("setting_app_exit_info_interval", 1800000L), 0L);
    }

    public void a() {
        w wVar = (w) this.f264567h;
        wVar.putBoolean("setting_debug_mode", f264559i);
        wVar.putInt("setting_threshold_1", this.f264560a);
        wVar.putInt("setting_threshold_2", this.f264561b);
        wVar.putLong("setting_crash_interval", this.f264562c);
        wVar.putLong("setting_crash_interval_sub", this.f264563d);
        wVar.putLong("setting_crash_minimal_interval", this.f264564e);
        wVar.putLong("setting_reset_delay", this.f264565f);
        wVar.putLong("setting_app_exit_info_interval", this.f264566g);
        wVar.c();
    }
}
