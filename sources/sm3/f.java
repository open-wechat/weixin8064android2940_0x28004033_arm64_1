package sm3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class f implements mm3.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f357500a;

    public f(l lVar) {
        this.f357500a = lVar;
    }

    @Override // mm3.g
    public void a(int i16) {
        l lVar = this.f357500a;
        if (i16 == 0) {
            lVar.Ba(lVar.f357521v);
        } else {
            m2.e("MicroMsg.Rtos.RtosServiceImpl", "onSoResCheck Fail", null);
        }
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "checkNeedStartUp finish", null);
        lVar.f357515p = false;
    }

    @Override // mm3.g
    public void b(int i16) {
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "so download progress " + i16, null);
    }
}
