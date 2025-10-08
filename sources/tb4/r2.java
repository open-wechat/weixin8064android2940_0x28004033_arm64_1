package tb4;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import com.tencent.mm.plugin.recordvideo.jumper.MediaEditReportInfo;

/* loaded from: classes13.dex */
public final class r2 implements j55.i {

    /* renamed from: a */
    public float f363301a = 1.0f;

    /* renamed from: b */
    public final /* synthetic */ x2 f363302b;

    public r2(x2 x2Var) {
        this.f363302b = x2Var;
    }

    @Override // j55.i
    public void a() {
        com.tencent.mm.plugin.vlog.model.y yVar;
        Matrix matrix;
        x2 x2Var = this.f363302b;
        String str = x2Var.f363352e;
        StringBuilder sb6 = new StringBuilder("onChangeStart: audioSeekable:");
        c0 c0Var = x2Var.f363360p;
        sb6.append(c0Var != null ? c0Var.hashCode() : 0);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        ((y) x2Var.f363351d).a().pause();
        c0 c0Var2 = x2Var.f363360p;
        if (c0Var2 != null) {
            c0Var2.pause();
        }
        com.tencent.mm.plugin.vlog.model.i1 i1Var = x2Var.f363354g;
        this.f363301a = (i1Var == null || (yVar = i1Var.f165553i) == null || (matrix = yVar.f165712a) == null) ? 1.0f : com.tencent.mm.plugin.vlog.model.q0.a(matrix);
        ah0.v.B(x2Var.f363361q);
        ((y) x2Var.f363351d).f363365a.f363149g.e();
    }

    @Override // j55.i
    public void b() {
        x2 x2Var = this.f363302b;
        String str = x2Var.f363352e;
        StringBuilder sb6 = new StringBuilder("onChangeEnd: audioSeekable:");
        c0 c0Var = x2Var.f363360p;
        sb6.append(c0Var != null ? c0Var.hashCode() : 0);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        y yVar = (y) x2Var.f363351d;
        yVar.getClass();
        ui3.z.p(yVar.f363366b, ui3.y.f373236q1, null, 2, null);
        com.tencent.mm.plugin.vlog.model.i1 i1Var = x2Var.f363354g;
        if (i1Var != null) {
            boolean z16 = this.f363301a == com.tencent.mm.plugin.vlog.model.q0.a(i1Var.f165553i.f165712a);
            MediaEditReportInfo.EditItem editItem = i1Var.f165555k;
            if (z16) {
                editItem.dragCount++;
            } else {
                editItem.scaleCount++;
            }
        }
        ah0.v.U(3000L, x2Var.f363361q);
    }

    @Override // j55.h
    public void onChange() {
        x2 x2Var = this.f363302b;
        com.tencent.mm.sdk.platformtools.m2.j(x2Var.f363352e, "onChange: " + ((y) x2Var.f363351d).f363365a.f363148f.getContentRect(), null);
        if (((y) x2Var.f363351d).f363365a.f363148f.getContentRect().isEmpty()) {
            return;
        }
        com.tencent.mm.plugin.vlog.model.i1 i1Var = x2Var.f363354g;
        if (i1Var != null) {
            com.tencent.mm.plugin.vlog.model.y yVar = i1Var.f165553i;
            yVar.f165715d.set(((y) x2Var.f363351d).f363365a.f363148f.getContentRect());
            l65.j jVar = i1Var.f165556l;
            jVar.f296199n.set(((y) x2Var.f363351d).f363365a.f363148f.getContentRect());
            Rect rect = yVar.f165715d;
            RectF rectF = x2Var.f363356i;
            rect.offset(-((int) rectF.left), -((int) rectF.top));
            jVar.f296199n.offset(-((int) rectF.left), -((int) rectF.top));
            yVar.f165713b.set(yVar.f165715d);
        }
        if (((y) x2Var.f363351d).a().isPlaying()) {
            return;
        }
        ((y) x2Var.f363351d).a().e();
    }
}
