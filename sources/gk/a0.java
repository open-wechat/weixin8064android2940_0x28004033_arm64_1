package gk;

import android.graphics.Canvas;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class a0 extends b {

    /* renamed from: q, reason: collision with root package name */
    public final String f247719q = "MicroMsg.FilterArtist";

    @Override // gk.b
    public void B() {
    }

    @Override // gk.b
    public a m() {
        return a.FILTER;
    }

    @Override // gk.b
    public void s() {
        super.s();
        ul.l lVar = (ul.l) d();
        if (lVar == null) {
            return;
        }
        lVar.f373964g = ((qq4.n) this.f247721a).f339134f;
    }

    @Override // gk.b
    public void u(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        ul.l lVar = (ul.l) d();
        if (lVar != null) {
            lVar.n(canvas, false);
        }
        m2.j(this.f247719q, "lxl artist onDeadDraw", null);
    }

    @Override // gk.b
    public void x(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        ul.l lVar = (ul.l) d();
        if (lVar != null) {
            lVar.n(canvas, false);
        }
        m2.j(this.f247719q, "lxl artist draw", null);
    }

    @Override // gk.b
    public void z(String editId) {
        kotlin.jvm.internal.o.g(editId, "editId");
    }
}
