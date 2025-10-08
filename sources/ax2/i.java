package ax2;

import android.app.KeyguardManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i f10238d = new i();

    public i() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = a3.f181960a.getSystemService("keyguard");
        if (systemService instanceof KeyguardManager) {
            return (KeyguardManager) systemService;
        }
        return null;
    }
}
