package nm3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.UUID;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class j {

    /* renamed from: e */
    public static final UUID f312769e = UUID.fromString("0000FEEA-0000-1000-8000-00805F9B34FB");

    /* renamed from: a */
    public final g f312770a;

    /* renamed from: b */
    public f f312771b;

    /* renamed from: c */
    public h f312772c;

    /* renamed from: d */
    public i f312773d;

    public j(String mac, g mCallback) {
        o.g(mac, "mac");
        o.g(mCallback, "mCallback");
        this.f312770a = mCallback;
    }

    public final void a() {
        m2.j("MicroMsg.Rtos.RtosBluetoothSession", "disconnect", null);
        f fVar = this.f312771b;
        if (fVar != null) {
            fVar.a();
        }
        this.f312771b = null;
        h hVar = this.f312772c;
        if (hVar != null) {
            m2.j("MicroMsg.Rtos.RecvThread", "RecvRunnable cancel", null);
            if (hVar.f312761g) {
                m2.s("MicroMsg.Rtos.RecvThread", "Cancel is done aready, just leave", null);
            } else {
                hVar.f312761g = true;
            }
        }
        this.f312772c = null;
        i iVar = this.f312773d;
        if (iVar != null) {
            iVar.a();
        }
        this.f312773d = null;
    }
}
