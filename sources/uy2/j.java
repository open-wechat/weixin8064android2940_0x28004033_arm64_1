package uy2;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class j implements d4 {

    /* renamed from: d */
    public final /* synthetic */ boolean f376901d;

    /* renamed from: e */
    public final /* synthetic */ l f376902e;

    public j(l lVar, boolean z16) {
        this.f376902e = lVar;
        this.f376901d = z16;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        boolean z16 = this.f376901d;
        l lVar = this.f376902e;
        if (z16) {
            m2.j("MicroMsg.IPCallSensorManager", "light screen", null);
            k kVar = lVar.f376907h;
            if (kVar != null) {
                ((d) kVar).a(false);
            }
        } else {
            m2.j("MicroMsg.IPCallSensorManager", "off screen", null);
            k kVar2 = lVar.f376907h;
            if (kVar2 != null) {
                ((d) kVar2).a(true);
            }
        }
        return false;
    }
}
