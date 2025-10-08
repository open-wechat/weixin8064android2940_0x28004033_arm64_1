package gc4;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import ui3.z;

/* loaded from: classes13.dex */
public abstract class k implements z {

    /* renamed from: d, reason: collision with root package name */
    public ql3.a f237277d;

    public abstract void a(Intent intent);

    public void b() {
    }

    public void c() {
    }

    public void d() {
    }

    public final void e() {
        m2.j(h(), "report:" + f(), null);
        ql3.a aVar = this.f237277d;
        if (aVar != null) {
            aVar.k();
        }
    }

    public abstract String f();

    public final void g() {
        m2.j(h(), "reportOnce:" + f(), null);
        ql3.a aVar = this.f237277d;
        if (aVar != null) {
            aVar.k();
        }
        this.f237277d = null;
    }

    public final String h() {
        return "MicroMsg.TimelineEditorReportBasePlugin" + f();
    }
}
