package rt4;

import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d f349565d = new d();

    public d() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        try {
            if (qt4.a.f340144a.a()) {
                return Class.forName("com.hihonor.android.security.riskdetect.RiskAppDetect");
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
