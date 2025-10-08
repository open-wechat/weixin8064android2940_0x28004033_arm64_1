package lh1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kh1.v;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ih1.d f298103d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kh1.h f298104e;

    public f(ih1.d dVar, kh1.h hVar) {
        this.f298103d = dVar;
        this.f298104e = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ih1.d device = this.f298103d;
        o.g(device, "device");
        String strE = b.f298093a.e(device.f270026f);
        m2.j("DirectDiskDeviceDelegate", "Try save new device. device=" + device + ", accessRoot=" + strE, null);
        boolean zH = false;
        if (strE == null || strE.length() == 0) {
            String str = z.f182616a;
        } else {
            zH = v.f289500a.h(device, new d(strE));
        }
        ue.e.e(new e(device, zH, this.f298104e));
    }
}
