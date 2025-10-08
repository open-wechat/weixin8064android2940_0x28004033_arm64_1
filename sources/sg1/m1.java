package sg1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class m1 implements com.tencent.wechat.aff.migration.b {

    /* renamed from: a, reason: collision with root package name */
    public final String f355884a = "MM.Mig.MigrationProviderImpl";

    /* renamed from: b, reason: collision with root package name */
    public boolean f355885b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f355886c;

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.wechat.aff.migration.a f355887d;

    public static final void a(m1 m1Var) {
        if (m1Var.f355886c) {
            return;
        }
        synchronized (m1Var) {
            if (m1Var.f355886c) {
                return;
            }
            m1Var.f355886c = true;
            m2.j(m1Var.f355884a, "startRecover", null);
            ((rd5.t0) rd5.t0.f344539d).q(yg1.i.f436607d, "RoamBackup.MediaPullObserver");
        }
    }
}
