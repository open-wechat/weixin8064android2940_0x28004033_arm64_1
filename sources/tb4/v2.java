package tb4;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class v2 implements cj3.n {

    /* renamed from: a */
    public final /* synthetic */ x2 f363337a;

    public v2(x2 x2Var) {
        this.f363337a = x2Var;
    }

    @Override // cj3.n
    public void a(boolean z16) {
        ah0.v.U(3000L, this.f363337a.f363361q);
    }

    @Override // cj3.n
    public void b(RectF rectF) {
        com.tencent.mm.plugin.vlog.model.y yVar;
        ArrayList<com.tencent.mm.plugin.vlog.model.i1> arrayList;
        float f16;
        kotlin.jvm.internal.o.g(rectF, "rectF");
        x2 x2Var = this.f363337a;
        x2Var.f363357m.set(rectF);
        Rect rect = null;
        com.tencent.mm.sdk.platformtools.m2.j(x2Var.f363352e, "operationCallback onChange:" + rectF, null);
        com.tencent.mm.plugin.vlog.model.h1 h1Var = x2Var.f363355h;
        if (h1Var != null && (arrayList = h1Var.f165526c) != null) {
            for (com.tencent.mm.plugin.vlog.model.i1 i1Var : arrayList) {
                com.tencent.mm.plugin.vlog.model.y yVar2 = i1Var.f165553i;
                rectF.round(yVar2.f165713b);
                RectF rectF2 = x2Var.f363356i;
                yVar2.f165713b.offset(-((int) rectF2.left), -((int) rectF2.top));
                if (!kotlin.jvm.internal.o.b(x2Var.f363354g, i1Var) && !x2Var.f363359o) {
                    RectF rectF3 = x2Var.f363356i;
                    int i16 = (int) rectF3.top;
                    Rect rect2 = yVar2.f165715d;
                    rect2.offset(0, i16);
                    float fCenterY = rectF.bottom - rect2.bottom;
                    float f17 = rectF.top - rect2.top;
                    com.tencent.mm.plugin.vlog.model.y yVar3 = i1Var.f165553i;
                    if (fCenterY > 0.0f || f17 < 0.0f) {
                        Matrix matrix = new Matrix();
                        RectF rectF4 = new RectF(rect2);
                        float fHeight = rectF.height() / rectF4.height();
                        if (fHeight < 1.0f) {
                            if (f17 < 0.0f) {
                                fCenterY = f17;
                            }
                            f16 = 1.0f;
                        } else {
                            fCenterY = rectF.centerY() - rectF4.centerY();
                            f16 = fHeight;
                        }
                        matrix.postTranslate(0.0f, fCenterY);
                        matrix.postScale(f16, f16, rectF.centerX(), rectF.centerY());
                        matrix.mapRect(rectF4);
                        rectF4.round(rect2);
                        l65.j jVar = i1Var.f165556l;
                        rectF4.round(jVar.f296199n);
                        yVar3.f165715d.offset(-((int) rectF3.left), -((int) rectF3.top));
                        jVar.f296199n.offset(-((int) rectF3.left), -((int) rectF3.top));
                        yVar2.f165712a.postConcat(matrix);
                    } else {
                        yVar3.f165715d.offset(-((int) rectF3.left), -((int) rectF3.top));
                    }
                    com.tencent.mm.sdk.platformtools.m2.j(x2Var.f363352e, "operationCallback track info, id:" + i1Var.f165548d + ", contentRect:" + yVar3.f165715d, null);
                }
            }
        }
        com.tencent.mm.plugin.vlog.model.i1 i1Var2 = x2Var.f363354g;
        if (i1Var2 != null && (yVar = i1Var2.f165553i) != null) {
            rect = yVar.f165715d;
        }
        if (rect == null || !((y) x2Var.f363351d).f363365a.f363148f.getContentRect().isEmpty()) {
            ((y) x2Var.f363351d).f363365a.f363148f.x(rectF, false);
        }
    }

    @Override // cj3.n
    public void c(boolean z16) {
        x2 x2Var = this.f363337a;
        ah0.v.B(x2Var.f363361q);
        ((y) x2Var.f363351d).f363365a.f363149g.e();
    }
}
