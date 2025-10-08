package x85;

import bd4.z0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.g0;

/* loaded from: classes13.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public a f421545a;

    /* renamed from: b, reason: collision with root package name */
    public g0 f421546b;

    /* renamed from: c, reason: collision with root package name */
    public final m f421547c = new m(new c(this), new d(this));

    public static /* synthetic */ void b(h hVar, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        hVar.a(z16);
    }

    public final void a(boolean z16) {
        m2.j("MicroMsg.VoIPMPFloatCardController", "dismissFloatCard: ", null);
        g0 g0Var = this.f421546b;
        if (g0Var != null) {
            g0Var.dismiss();
        }
        this.f421546b = null;
        if (z16) {
            m mVar = this.f421547c;
            de5.c cVar = mVar.f14635w;
            if (cVar != null) {
                cVar.cancel(false);
            }
            mVar.f14635w = null;
        }
        z0.c(this.f421547c, false, false, false, 3, null);
    }
}
