package rt4;

import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class a extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f349560d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        try {
            if (qt4.a.f340144a.a()) {
                return Class.forName("com.hihonor.android.security.riskdetect.DeviceHealthDetect");
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
