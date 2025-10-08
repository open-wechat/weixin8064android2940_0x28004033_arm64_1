package x83;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class f extends w83.b implements tw4.d {

    /* renamed from: a, reason: collision with root package name */
    public int f421485a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f421486b = -1;

    /* renamed from: c, reason: collision with root package name */
    public float f421487c;

    /* renamed from: d, reason: collision with root package name */
    public Rect f421488d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f421489e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f421490f;

    public f(o oVar) {
        this.f421490f = oVar;
    }

    @Override // w83.b
    public int a(View view, int i16, int i17) {
        return 0;
    }

    @Override // w83.b
    public int b(View view) {
        return 1;
    }

    @Override // w83.b
    public void c(View view, int i16) {
        m2.j("MicroMsg.MultiTaskSwipeBackAndEnterAnimWrapperMS", "onViewCaptured", null);
        if (this.f421489e) {
            m2.j("MicroMsg.MultiTaskSwipeBackAndEnterAnimWrapperMS", "onViewCaptured, isFinish!", null);
            return;
        }
        this.f421490f.b(3, false, false);
        this.f421485a = -1;
        this.f421486b = -1;
    }

    @Override // w83.b
    public void d(int i16) {
    }

    @Override // w83.b
    public void e(View view, int i16, int i17, int i18, int i19) {
    }

    @Override // w83.b
    public void f(View view, float f16, float f17, float f18, float f19) {
        if (this.f421489e) {
            m2.j("MicroMsg.MultiTaskSwipeBackAndEnterAnimWrapperMS", "onViewReleased, isFinish!", null);
            return;
        }
        if (Math.abs(f16) > 400 && i(this.f421487c)) {
            this.f421489e = true;
            m2.j("MicroMsg.MultiTaskSwipeBackAndEnterAnimWrapperMS", "onViewReleased, auto add multitask!", null);
            return;
        }
        o oVar = this.f421490f;
        x3.h(new d(oVar));
        oVar.f421525f = -1L;
        View contentView = oVar.c().getContentView();
        if (contentView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/multitask/animation/swipeback/multiscene/MultiTaskSwipeBackAnimWrapperMS$ViewDragCallback", "onViewReleased", "(Landroid/view/View;FFFF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(contentView, "com/tencent/mm/plugin/multitask/animation/swipeback/multiscene/MultiTaskSwipeBackAnimWrapperMS$ViewDragCallback", "onViewReleased", "(Landroid/view/View;FFFF)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        oVar.c();
        ((s83.i) oVar.c()).t(true);
    }

    @Override // w83.b
    public void g(float f16, float f17, int i16, int i17, int i18, int i19) {
        Rect rect;
        o oVar = this.f421490f;
        w83.e eVar = oVar.f421523d;
        if (eVar != null) {
            if (eVar != null && eVar.getWidth() == 0) {
                return;
            }
            w83.d dVar = oVar.f421522c;
            if ((dVar != null ? dVar.f389835v : null) == null) {
                return;
            }
            w83.e eVar2 = oVar.f421523d;
            int width = eVar2 != null ? eVar2.getWidth() : 0;
            w83.e eVar3 = oVar.f421523d;
            int height = eVar3 != null ? eVar3.getHeight() : 0;
            if (this.f421488d == null) {
                this.f421488d = s93.a.c(oVar.f421523d);
            }
            if (this.f421485a == -1 && this.f421486b == -1) {
                w83.e eVar4 = oVar.f421523d;
                this.f421485a = eVar4 != null ? (int) eVar4.getTranslationX() : 0;
                w83.e eVar5 = oVar.f421523d;
                this.f421486b = eVar5 != null ? (int) eVar5.getTranslationY() : 0;
            }
            float f18 = width;
            float f19 = (f16 / f18) / 3;
            w83.d dVar2 = oVar.f421522c;
            if (dVar2 == null || (rect = dVar2.f389835v) == null) {
                rect = new Rect();
            }
            float fWidth = rect.width() / f18;
            int iWidth = rect.left + (rect.width() / 2);
            int iHeight = rect.top + (rect.height() / 2);
            if (f19 > 1.0f) {
                f19 = 1.0f;
            } else if (f19 < 0.0f) {
                f19 = 0.0f;
            }
            float f26 = 1;
            float f27 = f26 - fWidth;
            float f28 = 1.0f - (f19 * f27);
            if (f28 > 1.0f) {
                f28 = 1.0f;
            } else if (f28 < 0.0f) {
                f28 = 0.0f;
            }
            float f29 = (f26 - f28) / f27;
            float f36 = f29 <= 1.0f ? f29 < 0.0f ? 0.0f : f29 : 1.0f;
            float f37 = iWidth;
            Rect rect2 = this.f421488d;
            float fWidth2 = f37 - ((rect2 != null ? rect2.left : 0) + ((rect2 != null ? rect2.width() : 0) / 2));
            float f38 = iHeight;
            Rect rect3 = this.f421488d;
            float fHeight = f38 - ((rect3 != null ? rect3.top : 0) + ((rect3 != null ? rect3.height() : 0) / 2));
            float f39 = this.f421485a + (fWidth2 * fWidth * f36);
            float f46 = this.f421486b + (fHeight * fWidth * f36);
            this.f421487c = f36;
            if (f36 >= 0.16f && !this.f421489e) {
                this.f421489e = true;
                if (i(f36)) {
                    return;
                }
                x3.h(new e(oVar));
                return;
            }
            float f47 = height;
            float fHeight2 = (((f47 * fWidth) - rect.height()) / 2) * f36 * (f26 / fWidth);
            float f48 = f47 - fHeight2;
            w83.e eVar6 = oVar.f421523d;
            if (eVar6 != null) {
                eVar6.setMaskAlpha((int) (255 * f36));
            }
            w83.e eVar7 = oVar.f421523d;
            if (eVar7 != null) {
                eVar7.a(0.0f, fHeight2, f18, f48);
            }
            int i26 = w83.e.f389837u;
            float f49 = (w83.e.f389837u * f36) / f28;
            w83.e eVar8 = oVar.f421523d;
            if (eVar8 != null) {
                eVar8.b(f49, f49, f49, f49, f49, f49, f49, f49);
            }
            w83.e eVar9 = oVar.f421523d;
            if (eVar9 != null) {
                eVar9.setPivotX(f37);
            }
            w83.e eVar10 = oVar.f421523d;
            if (eVar10 != null) {
                eVar10.setPivotY(f38);
            }
            w83.e eVar11 = oVar.f421523d;
            if (eVar11 != null) {
                eVar11.setTranslationX(f39);
            }
            w83.e eVar12 = oVar.f421523d;
            if (eVar12 != null) {
                eVar12.setTranslationY(f46);
            }
            w83.e eVar13 = oVar.f421523d;
            if (eVar13 != null) {
                eVar13.setScaleX(f28);
            }
            w83.e eVar14 = oVar.f421523d;
            if (eVar14 != null) {
                eVar14.setScaleY(f28);
            }
            w83.e eVar15 = oVar.f421523d;
            if (eVar15 != null) {
                eVar15.postInvalidate();
            }
        }
    }

    @Override // w83.b
    public boolean h(View view, int i16) {
        w83.d dVar = this.f421490f.f421522c;
        if (dVar == null) {
            return false;
        }
        if (!(((dVar.f389824k & 1) << i16) != 0)) {
            return false;
        }
        int[] iArr = dVar.f389821h;
        return ((iArr != null ? iArr[i16] : 0) & 1) != 0;
    }

    public final boolean i(float f16) {
        Rect rect;
        float f17;
        float f18;
        o oVar = this.f421490f;
        w83.e eVar = oVar.f421523d;
        Bitmap contentBitmap = eVar != null ? eVar.getContentBitmap() : null;
        if (eVar == null || contentBitmap == null) {
            return false;
        }
        b93.e eVar2 = oVar.f421521b;
        boolean zF = eVar2 != null ? eVar2.f() : false;
        int width = (int) (contentBitmap.getWidth() * 1.0f);
        int height = (int) (contentBitmap.getHeight() * 1.0f);
        Rect rect2 = new Rect(0, 0, width, height);
        w83.d dVar = oVar.f421522c;
        if (dVar == null || (rect = dVar.f389835v) == null) {
            rect = new Rect();
        }
        Rect rect3 = rect;
        int iWidth = rect3.left + (rect3.width() / 2);
        int iHeight = rect3.top + (rect3.height() / 2);
        int iWidth2 = rect3.width();
        if (zF) {
            f17 = iWidth2;
            f18 = height;
        } else {
            f17 = iWidth2;
            f18 = width;
        }
        float f19 = f17 / f18;
        float fHeight = (zF ? rect3.height() : rect3.width()) / width;
        float fWidth = (iWidth - (rect2.left + (rect2.width() / 2))) * f19;
        float fHeight2 = (iHeight - (rect2.top + (rect2.height() / 2))) * f19;
        int i16 = zF ? 90 : 0;
        if (zF) {
            eVar.setGradientOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        }
        gw4.b.b(eVar).j(new a(f16, zF, width, height, f19, rect3, fHeight, eVar, iWidth, iHeight, i16)).n(new c(eVar, oVar, contentBitmap)).d(f19).e(f19).l(fWidth).m(fHeight2).g(new AccelerateInterpolator()).f(250L).k();
        return true;
    }

    @Override // tw4.d
    public void onComplete(boolean z16) {
    }
}
