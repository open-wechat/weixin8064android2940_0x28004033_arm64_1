package sl0;

import android.hardware.display.DisplayManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wxmm.v2helper;

/* loaded from: classes13.dex */
public abstract class f implements DisplayManager.DisplayListener, ql0.y, ql0.z, ql0.b0, ql0.a0 {

    /* renamed from: e */
    public vl0.i f357097e;

    /* renamed from: i */
    public final DisplayManager f357101i;

    /* renamed from: d */
    public final int f357096d = hashCode();

    /* renamed from: f */
    public final oh5.g f357098f = oh5.h.a(e.f357090d);

    /* renamed from: g */
    public final oh5.g f357099g = oh5.h.a(new d(this));

    /* renamed from: h */
    public volatile long f357100h = -1;

    public f() {
        Object systemService = a3.f181960a.getSystemService("display");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
        this.f357101i = (DisplayManager) systemService;
    }

    public final ql0.x k() {
        return (ql0.x) ((oh5.n) this.f357099g).getValue();
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayAdded(int i16) {
        m2.j("MicroMsg.Camera.CameraKit", "Display #" + i16 + " added.", null);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayChanged(int i16) {
        m2.j("MicroMsg.Camera.CameraKit", "Display #" + i16 + " changed.", null);
        if (this.f357097e == null) {
            return;
        }
        if (System.currentTimeMillis() - this.f357100h < 1000) {
            m2.e("MicroMsg.Camera.CameraKit", "jump onDisplayChanged", null);
            return;
        }
        vl0.i iVar = this.f357097e;
        kotlin.jvm.internal.o.d(iVar);
        int iD = iVar.d();
        vl0.i iVar2 = this.f357097e;
        kotlin.jvm.internal.o.d(iVar2);
        if (k().f337972m.f4317d != ((((vl0.f) iVar2).A() - iD) + v2helper.VOIP_ENC_HEIGHT_LV1) % v2helper.VOIP_ENC_HEIGHT_LV1) {
            this.f357100h = System.currentTimeMillis();
            m0 m0Var = (m0) this;
            m2.j("MicroMsg.Camera.CameraKit", "updateScreenRotate", null);
            m0Var.m("updateScreenRotate", new k0(m0Var, null));
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayRemoved(int i16) {
        m2.j("MicroMsg.Camera.CameraKit", "Display #" + i16 + " removed.", null);
    }
}
