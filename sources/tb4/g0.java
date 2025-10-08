package tb4;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public final class g0 implements cj3.n {

    /* renamed from: a, reason: collision with root package name */
    public boolean f363110a = true;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k0 f363111b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f363112c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.vlog.model.i1 f363113d;

    public g0(k0 k0Var, long j16, com.tencent.mm.plugin.vlog.model.i1 i1Var) {
        this.f363111b = k0Var;
        this.f363112c = j16;
        this.f363113d = i1Var;
    }

    @Override // cj3.n
    public void b(RectF rectF) {
        LinkedList<com.tencent.mm.plugin.vlog.model.i1> linkedList;
        float fCenterY;
        kotlin.jvm.internal.o.g(rectF, "rectF");
        k0 k0Var = this.f363111b;
        long j16 = k0Var.f363158s;
        if (j16 == this.f363112c || j16 == 0) {
            k0Var.f363160u.set(rectF);
        }
        com.tencent.mm.plugin.vlog.model.u0 u0Var = k0Var.f363161v;
        if (u0Var != null && (linkedList = u0Var.f165661g) != null) {
            for (com.tencent.mm.plugin.vlog.model.i1 i1Var : linkedList) {
                com.tencent.mm.plugin.vlog.model.y yVar = i1Var.f165553i;
                rectF.round(yVar.f165713b);
                if (!kotlin.jvm.internal.o.b(this.f363113d, i1Var) && !k0Var.A) {
                    Rect rect = yVar.f165713b;
                    int i16 = rect.bottom;
                    Rect rect2 = yVar.f165715d;
                    int i17 = i16 - rect2.bottom;
                    int i18 = rect.top - rect2.top;
                    if (i17 > 0 || i18 < 0) {
                        Matrix matrix = new Matrix();
                        RectF rectF2 = new RectF(rect2);
                        float fHeight = rectF.height() / rectF2.height();
                        if (fHeight < 1.0f) {
                            fCenterY = i18 < 0 ? i18 : i17;
                            fHeight = 1.0f;
                        } else {
                            fCenterY = rectF.centerY() - rectF2.centerY();
                        }
                        matrix.postTranslate(0.0f, fCenterY);
                        matrix.postScale(fHeight, fHeight, rectF.centerX(), rectF.centerY());
                        matrix.mapRect(rectF2);
                        rectF2.round(rect2);
                        yVar.f165712a.postConcat(matrix);
                    }
                }
            }
        }
        k0Var.f363148f.x(rectF, false);
        j55.h hVar = k0Var.f363157r;
        if (hVar != null) {
            hVar.onChange();
        }
        if (!this.f363110a) {
            k0Var.f363162w++;
        }
        this.f363110a = true;
    }

    @Override // cj3.n
    public void c(boolean z16) {
        this.f363110a = false;
    }
}
