package ak;

import com.tencent.mm.autogen.events.ExtSimpleRecordEvent;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.j6;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import dl.s8;
import dl.t8;

/* loaded from: classes9.dex */
public class n extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public dw0.m0 f4046d;

    /* renamed from: e, reason: collision with root package name */
    public e4 f4047e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f4048f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f4049g;

    /* renamed from: h, reason: collision with root package name */
    public Runnable f4050h;

    public n() {
        super(0);
    }

    public final void b() {
        dw0.m0 m0Var = this.f4046d;
        if (m0Var != null) {
            m0Var.stopRecord();
            Runnable runnable = this.f4050h;
            if (runnable != null) {
                if (this.f4049g) {
                    ((j6) runnable).run();
                }
                this.f4050h = null;
            }
            this.f4048f = true;
        }
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ExtSimpleRecordEvent extSimpleRecordEvent = (ExtSimpleRecordEvent) iEvent;
        if (!(extSimpleRecordEvent instanceof ExtSimpleRecordEvent)) {
            m2.f("MicroMsg.ExtSimpleRecord", "mismatched event", null);
            return false;
        }
        s8 s8Var = extSimpleRecordEvent.f51556g;
        int i16 = s8Var.f214078a;
        t8 t8Var = extSimpleRecordEvent.f51557h;
        if (i16 == 1) {
            if (this.f4046d == null) {
                this.f4046d = new dw0.m0();
            }
            this.f4050h = s8Var.f214081d;
            dw0.m0 m0Var = this.f4046d;
            if (m0Var.f216680c == 1) {
                m0Var.stopRecord();
            }
            this.f4046d.startRecord(s8Var.f214079b);
            t8Var.getClass();
            int i17 = s8Var.f214080c;
            if (i17 <= 0) {
                m2.e("MicroMsg.ExtSimpleRecord", "duration is invalid, less than 0", null);
                i17 = 60;
            }
            if (i17 > 600) {
                m2.e("MicroMsg.ExtSimpleRecord", "duration is invalid, more than %d", 600);
                i17 = 600;
            }
            m2.j("MicroMsg.ExtSimpleRecord", "MaxVoiceRecordTime (%d)s", Integer.valueOf(i17));
            long j16 = i17 * 1000;
            if (this.f4047e == null) {
                this.f4047e = new e4(new m(this), false);
            }
            if (this.f4047e.e()) {
                this.f4047e.d();
            }
            this.f4049g = false;
            this.f4047e.c(j16, j16);
            this.f4048f = false;
        } else if (i16 == 2 && this.f4046d != null) {
            if (!this.f4048f) {
                this.f4047e.d();
                m2.j("MicroMsg.ExtSimpleRecord", "Voice record stop.", null);
                b();
            }
            t8Var.getClass();
        }
        return true;
    }
}
