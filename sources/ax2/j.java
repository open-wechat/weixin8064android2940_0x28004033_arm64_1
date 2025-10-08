package ax2;

import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final j f10239d = new j();

    public j() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = a3.f181960a.getSystemService("power");
        if (systemService instanceof PowerManager) {
            return (PowerManager) systemService;
        }
        return null;
    }
}
