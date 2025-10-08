package s85;

import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final r1 f353976d = new r1();

    public r1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = a3.f181960a.getSystemService("power");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        return ((PowerManager) systemService).newWakeLock(536870922, "ILinkVoIPSmallView");
    }
}
