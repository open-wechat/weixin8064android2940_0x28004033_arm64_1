package u75;

import android.os.PowerManager;

/* loaded from: classes6.dex */
public final class r2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final r2 f371149d = new r2();

    public r2() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("power");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        return ((PowerManager) systemService).newWakeLock(536870922, "ILinkVoIPSmallView");
    }
}
