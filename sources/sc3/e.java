package sc3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes9.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f354766d;

    public e(g gVar) {
        this.f354766d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (x8.K0(j1.u().d().v(y2.USERINFO_NFC_CPU_CARD_CONFIG_STRING, null))) {
            this.f354766d.da().c();
            return;
        }
        ((ko3.i) ((lo3.e) n0.c(lo3.e.class))).sa("getCpuCardConfig", 24, new lo3.f() { // from class: sc3.e$$a
            @Override // lo3.f
            public final void a(String str, long j16, long j17) {
                this.f354767a.f354766d.da().c();
            }
        }, true, false);
    }
}
