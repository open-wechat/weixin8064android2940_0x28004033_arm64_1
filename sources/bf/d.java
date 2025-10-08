package bf;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class d implements l {

    /* renamed from: a, reason: collision with root package name */
    public static final d f14896a = new d();

    @Override // bf.l
    public void b(a action, int i16, String manufactureName, String deviceName, boolean z16) {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(manufactureName, "manufactureName");
        kotlin.jvm.internal.o.g(deviceName, "deviceName");
        m2.j("MicroMsg.CastContracts", "handleReport, action: " + action + ", deviceCount: " + i16 + ", manufactureName: " + manufactureName + ", deviceName: " + deviceName + ", connectSuccess: " + z16, null);
    }
}
