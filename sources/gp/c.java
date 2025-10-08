package gp;

import android.content.Context;
import com.tencent.mm.autogen.mmdata.rpt.DeviceSupportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y;
import com.tencent.mm.sdk.platformtools.z;

/* loaded from: classes13.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f255087d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f255088e;

    public c(d dVar, Context context) {
        this.f255087d = dVar;
        this.f255088e = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar = this.f255087d;
        try {
            DeviceSupportStruct deviceSupportStruct = new DeviceSupportStruct();
            deviceSupportStruct.f53084u = deviceSupportStruct.b("BuildTag", y.a(z.f182616a, vj0.a.f383346f) + '|' + z.f182620e, true);
            d.ya(dVar, deviceSupportStruct);
            d.aa(dVar, deviceSupportStruct);
            d.da(dVar, deviceSupportStruct);
            d.ga(dVar, deviceSupportStruct);
            d.sa(dVar, deviceSupportStruct);
            d.ma(dVar, deviceSupportStruct, this.f255088e);
            d.fa(dVar, deviceSupportStruct);
            deviceSupportStruct.k();
        } catch (Exception e16) {
            m2.n("MicroMsg.DeviceSupportTask", e16, "print device support error", new Object[0]);
        }
    }
}
