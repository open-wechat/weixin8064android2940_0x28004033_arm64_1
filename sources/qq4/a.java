package qq4;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import gk.a0;
import gk.e0;
import gk.f0;
import gk.u;
import gk.v;
import gk.w;
import gk.z;
import java.util.ArrayList;
import java.util.Collections;
import qe0.y;
import vj.b8;
import vj.k6;

/* loaded from: classes13.dex */
public class a implements b8 {

    /* renamed from: a */
    public final /* synthetic */ n f339107a;

    public a(n nVar) {
        this.f339107a = nVar;
    }

    @Override // vj.b8
    public void a(k6 k6Var) {
        m2.j("MicroMsg.DrawingPresenter", "[onSelectedFeature] features:%s", k6Var);
        k6 k6Var2 = k6.DEFAULT;
        n nVar = this.f339107a;
        if (k6Var == k6Var2) {
            nVar.f339129a.getBaseFooterView().setCurFeatureType(k6Var);
        }
        x65.c baseFooterView = nVar.f339129a.getBaseFooterView();
        baseFooterView.f421164s = baseFooterView.f421163r;
        if (nVar.f339129a.getSelectedFeatureListener() != null) {
            nVar.f339129a.getSelectedFeatureListener().a(k6Var);
        }
        if (k6Var == k6.CROP_VIDEO) {
            View footerBg = nVar.f339129a.getFooterBg();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(footerBg, arrayList.toArray(), "com/tencent/mm/presenter/DrawingPresenter$1", "onSelectedFeature", "(Lcom/tencent/mm/api/FeaturesType;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            footerBg.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(footerBg, "com/tencent/mm/presenter/DrawingPresenter$1", "onSelectedFeature", "(Lcom/tencent/mm/api/FeaturesType;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        gk.b bVar = (gk.b) nVar.f339131c.get(k6Var);
        if (bVar == null) {
            m2.j("MicroMsg.DrawingPresenter", "onSelectedFeature: baseArtist null", null);
            return;
        }
        boolean z16 = bVar.f247726f;
        if (z16) {
            if (!(z16 && bVar.f247725e)) {
                bVar.s();
            }
        }
        if (bVar.m() != gk.a.DEFAULT) {
            ((n) bVar.f247721a).f339129a.getBaseBoardView().setOneFingerMoveEnable(false);
        }
        bVar.A();
        nVar.f339152x = bVar;
        int iOrdinal = k6Var.ordinal();
        if (iOrdinal == 2) {
            nVar.t();
            nVar.f339150v = k6Var;
        } else if (iOrdinal == 3) {
            nVar.f339129a.setActionBarVisible(false);
            nVar.f339129a.setFooterVisible(false);
            nVar.f339129a.c(false);
            nVar.f339150v = k6Var;
        } else if (iOrdinal != 5) {
            nVar.f339150v = k6Var;
        } else {
            nVar.f339149u = nVar.f339150v;
        }
        nVar.f339129a.getBaseFooterView().setCurFeatureType(k6Var);
    }

    @Override // vj.b8
    public void b(k6 k6Var, int i16, Object obj) {
        m2.j("MicroMsg.DrawingPresenter", "[onSelectedDetailFeature] features:%s index:%s", k6Var, Integer.valueOf(i16));
        n nVar = this.f339107a;
        if (nVar.f339129a.getSelectedFeatureListener() != null) {
            nVar.f339129a.getSelectedFeatureListener().b(k6Var, i16, obj);
        }
        nVar.f339152x = (gk.b) nVar.f339131c.get(k6Var);
        if (nVar.f().m() == gk.a.DEFAULT) {
            return;
        }
        if (nVar.f339129a.getFooterBg().getVisibility() == 8) {
            View footerBg = nVar.f339129a.getFooterBg();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(footerBg, arrayList.toArray(), "com/tencent/mm/presenter/DrawingPresenter$1", "onSelectedDetailFeature", "(Lcom/tencent/mm/api/FeaturesType;ILjava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            footerBg.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(footerBg, "com/tencent/mm/presenter/DrawingPresenter$1", "onSelectedDetailFeature", "(Lcom/tencent/mm/api/FeaturesType;ILjava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        int iOrdinal = k6Var.ordinal();
        if (iOrdinal == 1) {
            v vVar = (v) nVar.f();
            if (i16 == -4) {
                String str = (String) obj;
                vVar.getClass();
                m2.j("MicroMsg.DoodleArtist", "undoEraser >> %s", str);
                ((n) vVar.f247721a).f339129a.removeCallbacks(vVar.f247730j);
                s65.h hVar = ((n) vVar.f247721a).f339129a;
                w wVar = new w(vVar, str);
                vVar.f247730j = wVar;
                hVar.postDelayed(wVar, 66L);
                return;
            }
            if (i16 == -3) {
                vVar.getClass();
                m2.j("MicroMsg.DoodleArtist", "setInEraser %b", Boolean.TRUE);
                vVar.A = true;
                return;
            }
            if (i16 == -2) {
                vVar.b((String) obj);
                return;
            }
            if (i16 == -1) {
                vVar.C();
                return;
            }
            vVar.getClass();
            Boolean bool = Boolean.FALSE;
            m2.j("MicroMsg.DoodleArtist", "setInEraser %b", bool);
            vVar.A = false;
            y yVar = vVar.f247828z;
            if (obj != null) {
                m2.j("MicroMsg.DoodleArtist", "setCanEraser %b", Boolean.TRUE);
                yVar.getClass();
                vVar.f247825w = ((Integer) qe0.b.f335839a.get(i16)).intValue();
                return;
            } else {
                m2.j("MicroMsg.DoodleArtist", "setCanEraser %b", bool);
                yVar.getClass();
                vVar.f247825w = nVar.f339129a.getBaseFooterView().e(i16);
                return;
            }
        }
        if (iOrdinal == 2 || iOrdinal == 3) {
            z zVar = (z) nVar.f();
            if (-1 == i16) {
                zVar.S(false, false, (String) obj);
                return;
            }
            if (-2 == i16) {
                zVar.b((String) obj);
                return;
            } else if (-3 == i16) {
                zVar.S(true, false, (String) obj);
                return;
            } else {
                if (-4 == i16) {
                    zVar.S(false, true, (String) obj);
                    return;
                }
                return;
            }
        }
        if (iOrdinal == 4) {
            e0 e0Var = (e0) nVar.f();
            if (i16 == 0) {
                e0Var.H(false);
                e0Var.f247775z = gf0.i.ONE;
                if (obj != null) {
                    m2.j("MicroMsg.MosaicArtist", "setCanEraser %b", Boolean.TRUE);
                    e0Var.A.getClass();
                    return;
                }
                return;
            }
            if (1 == i16) {
                e0Var.H(false);
                e0Var.f247775z = gf0.i.TWO;
                if (obj != null) {
                    m2.j("MicroMsg.MosaicArtist", "setCanEraser %b", Boolean.TRUE);
                    e0Var.A.getClass();
                    return;
                }
                return;
            }
            if (-2 == i16) {
                e0Var.b((String) obj);
                return;
            }
            if (-1 == i16) {
                e0Var.C();
                return;
            }
            if (-3 == i16) {
                e0Var.H(true);
                return;
            }
            if (-4 == i16) {
                String str2 = (String) obj;
                e0Var.getClass();
                m2.j("MicroMsg.MosaicArtist", "undoMosaicWithEraser >> %s", str2);
                ((n) e0Var.f247721a).f339129a.removeCallbacks(e0Var.f247730j);
                s65.h hVar2 = ((n) e0Var.f247721a).f339129a;
                f0 f0Var = new f0(e0Var, str2);
                e0Var.f247730j = f0Var;
                hVar2.postDelayed(f0Var, 66L);
                return;
            }
            return;
        }
        if (iOrdinal != 5) {
            if (iOrdinal != 7) {
                return;
            }
            a0 a0Var = (a0) nVar.f();
            float fFloatValue = ((Float) obj).floatValue();
            ul.l lVar = (ul.l) a0Var.d();
            if (lVar != null) {
                lVar.f373961d = i16;
            }
            ul.l lVar2 = (ul.l) a0Var.d();
            if (lVar2 != null) {
                lVar2.f373962e = fFloatValue;
            }
            nVar.f339129a.getBaseBoardView().postInvalidate();
            m2.j("MicroMsg.DrawingPresenter", "lxl postInvalidate", null);
            return;
        }
        u uVar = (u) nVar.f();
        if (i16 == 0) {
            uVar.W++;
            uVar.F.a();
            ValueAnimator valueAnimator = uVar.U;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (uVar.l() != null) {
                uVar.H.a();
            }
            Matrix matrix = new Matrix();
            matrix.postRotate(-90, uVar.f247814v.centerX(), uVar.f247814v.centerY());
            Rect rect = uVar.V;
            if (rect.isEmpty()) {
                rect.set(uVar.f247814v);
            }
            RectF rectF = new RectF(rect);
            matrix.mapRect(rectF);
            Rect rect2 = uVar.A;
            float fWidth = (rect2.width() * 1.0f) / rectF.width();
            float fHeight = (rect2.height() * 1.0f) / rectF.height();
            if (fWidth >= fHeight) {
                fWidth = fHeight;
            }
            matrix.postScale(fWidth, fWidth, uVar.f247814v.centerX(), uVar.f247814v.centerY());
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            float fCenterX = uVar.f247814v.centerX();
            float fCenterY = uVar.f247814v.centerY();
            ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofInt("rotation", 0, -90), PropertyValuesHolder.ofInt("deltaX", 0, rect2.centerX() - ((int) fCenterX)), PropertyValuesHolder.ofInt("deltaY", 0, rect2.centerY() - ((int) fCenterY)));
            valueAnimatorOfPropertyValuesHolder.addUpdateListener(new gk.j(uVar, fCenterX, fCenterY, fWidth));
            valueAnimatorOfPropertyValuesHolder.addListener(new gk.k(uVar));
            valueAnimatorOfPropertyValuesHolder.setDuration(200L);
            valueAnimatorOfPropertyValuesHolder.start();
            return;
        }
        if (1 == i16) {
            uVar.H();
            nVar.f339152x = (gk.b) nVar.f339131c.get(nVar.f339149u);
            nVar.f339129a.getBaseFooterView().setCurFeatureType(nVar.f339149u);
            return;
        }
        if (2 == i16) {
            uVar.I();
            nVar.f339152x = (gk.b) nVar.f339131c.get(nVar.f339149u);
            nVar.f339129a.getBaseFooterView().setCurFeatureType(nVar.f339149u);
            return;
        }
        if (3 == i16) {
            uVar.getClass();
            m2.j("MicroMsg.CropArtist", "[reset]", null);
            uVar.X = false;
            uVar.F.a();
            ValueAnimator valueAnimator2 = uVar.U;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            if (uVar.l() != null) {
                uVar.H.a();
            }
            uVar.V.setEmpty();
            uVar.M();
            uVar.N = false;
            ((n) uVar.f247721a).f339129a.getBaseBoardView().f379541i = uVar.f247814v;
            ((n) uVar.f247721a).f339129a.getBaseBoardView().b(new gk.g(uVar), uVar.i(), true);
            return;
        }
        k6 k6Var2 = k6.DEFAULT;
        if (-1 == i16) {
            nVar.f339152x = (gk.b) nVar.f339131c.get(k6Var2);
            nVar.f339129a.getBaseFooterView().setCurFeatureType(k6Var2);
            uVar.O();
            return;
        }
        if (-2 == i16) {
            nVar.f339152x = (gk.b) nVar.f339131c.get(k6Var2);
            nVar.f339129a.getBaseFooterView().setCurFeatureType(k6Var2);
            uVar.O();
        } else if (4 == i16) {
            uVar.I();
            nVar.f339152x = (gk.b) nVar.f339131c.get(k6Var2);
            nVar.f339129a.getBaseFooterView().setCurFeatureType(k6Var2);
        } else if (5 == i16) {
            uVar.H();
            nVar.f339152x = (gk.b) nVar.f339131c.get(k6Var2);
            nVar.f339129a.getBaseFooterView().setCurFeatureType(k6Var2);
        }
    }

    @Override // vj.b8
    public void c(boolean z16) {
    }
}
