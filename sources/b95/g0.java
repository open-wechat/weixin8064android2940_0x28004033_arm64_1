package b95;

import android.util.Size;
import com.tencent.matrix.lifecycle.owners.ProcessUIResumedStateOwner;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tavkit.component.TAVExporter;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import u75.t2;

/* loaded from: classes13.dex */
public final class g0 implements pd4.d {

    /* renamed from: e */
    public boolean f13580e;

    /* renamed from: f */
    public rd4.a f13581f;

    /* renamed from: h */
    public di5.p f13583h;

    /* renamed from: i */
    public di5.p f13584i;

    /* renamed from: m */
    public di5.u f13585m;

    /* renamed from: n */
    public volatile boolean f13586n;

    /* renamed from: o */
    public volatile boolean f13587o;

    /* renamed from: p */
    public int f13588p;

    /* renamed from: q */
    public boolean f13589q;

    /* renamed from: r */
    public boolean f13590r;

    /* renamed from: d */
    public final x0 f13579d = y0.a(p1.f293216c.plus(r3.a(null, 1, null)));

    /* renamed from: g */
    public int f13582g = -1;

    @Override // pd4.d
    public void Z(int i16, int i17) {
        b0 b0Var = new b0(i16, i17, this, null);
        if (this.f13582g >= 0) {
            kotlinx.coroutines.l.d(this.f13579d, null, null, new a0(b0Var, null), 3, null);
            return;
        }
        m2.e("MicroMsg.ILinkVoIPCameraHelper", "onCameraPreviewApply: cur mid id " + this.f13582g, null);
        this.f13583h = b0Var;
    }

    public final void a(int i16) {
        Size size;
        Size size2;
        m2.j("MicroMsg.ILinkVoIPCameraHelper", "bindMid() called with: mid = " + i16 + ", oldMid = " + this.f13582g, null);
        int i17 = this.f13582g;
        if (i17 == -1 || i17 == i16) {
            this.f13582g = i16;
            if (this.f13583h != null) {
                m2.s("MicroMsg.ILinkVoIPCameraHelper", "bindMid: run block", null);
                kotlinx.coroutines.l.d(this.f13579d, null, null, new y(this, null), 3, null);
                return;
            }
            return;
        }
        this.f13582g = i16;
        if (b()) {
            rd4.a aVar = this.f13581f;
            int height = 0;
            int width = (aVar == null || (size2 = aVar.f344464f) == null) ? 0 : size2.getWidth();
            rd4.a aVar2 = this.f13581f;
            if (aVar2 != null && (size = aVar2.f344464f) != null) {
                height = size.getHeight();
            }
            Z(width, height);
        }
    }

    public final boolean b() {
        rd4.a aVar = this.f13581f;
        boolean z16 = aVar != null ? aVar.f344468j : false;
        m2.j("MicroMsg.ILinkVoIPCameraHelper", "cameraOn: " + z16 + ", switching " + this.f13586n, null);
        return z16 || this.f13586n;
    }

    public final void c(boolean z16) {
        m2.j("MicroMsg.ILinkVoIPCameraHelper", "pauseCam: new value " + z16, null);
        this.f13580e = z16;
    }

    public final boolean e(boolean z16) {
        StringBuilder sb6 = new StringBuilder("startCamera: callFromResume ");
        sb6.append(z16);
        sb6.append(" bFaceFirst:");
        rd4.a aVar = this.f13581f;
        sb6.append(aVar != null ? Boolean.valueOf(aVar.f344459a) : null);
        m2.j("MicroMsg.ILinkVoIPCameraHelper", sb6.toString(), null);
        if (!z16 && !ProcessUIResumedStateOwner.INSTANCE.isForeground()) {
            m2.j("MicroMsg.ILinkVoIPCameraHelper", "startCamera: not in foreground, delay open cam", null);
            this.f13587o = true;
            return false;
        }
        rd4.a aVar2 = this.f13581f;
        boolean z17 = aVar2 != null ? aVar2.f344459a : true;
        if (aVar2 != null) {
            m2.s("MicroMsg.ILinkVoIPCameraHelper", "startCamera: release capture first", null);
            rd4.a aVar3 = this.f13581f;
            if (aVar3 != null) {
                aVar3.e();
            }
            this.f13581f = null;
        }
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f292775d = 1280;
        kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
        f0Var2.f292775d = TAVExporter.VIDEO_EXPORT_WIDTH;
        t2 t2Var = t2.f371180d;
        if (t2.f371190q) {
            f0Var.f292775d = 640;
            f0Var2.f292775d = 480;
        }
        kotlinx.coroutines.l.d(this.f13579d, null, null, new d0(this, z17, f0Var, f0Var2, null), 3, null);
        return true;
    }

    public final void f() {
        rd4.a aVar = this.f13581f;
        boolean z16 = false;
        boolean z17 = aVar != null ? aVar.f344468j : false;
        boolean z18 = aVar != null ? aVar.f344459a : true;
        m2.j("MicroMsg.ILinkVoIPCameraHelper", "updateFlutterCameraState: camOn " + z17 + " faceCam " + z18 + ' ', null);
        com.tencent.mm.plugin.voipmp.platform.f0 f0Var = com.tencent.mm.plugin.voipmp.platform.f0.f167272b;
        if (!this.f13580e && z17) {
            z16 = true;
        }
        f0Var.o(z16, z18, f0.f13576a);
    }

    @Override // pd4.d
    public void r() {
        m2.e("MicroMsg.ILinkVoIPCameraHelper", "onCameraError: onCameraError", null);
        this.f13587o = true;
    }
}
