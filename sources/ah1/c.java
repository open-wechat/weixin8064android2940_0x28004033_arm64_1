package ah1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a */
    public static final c f3319a = new c();

    /* renamed from: b */
    public static volatile int f3320b;

    /* renamed from: c */
    public static boolean f3321c;

    /* renamed from: d */
    public static volatile boolean f3322d;

    public final synchronized void a() {
        m2.j("MM.RoamBackup.GlobalHolder", "[initialize] isInitialized=" + f3322d, null);
        if (f3322d) {
            return;
        }
        f3322d = true;
        com.tencent.wechat.aff.affroam.u0.f202607a = a.f3305a;
        com.tencent.mm.plugin.backup.roambackup.u.f87310a.d();
    }
}
