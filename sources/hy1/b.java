package hy1;

import wq4.ou2;

/* loaded from: classes13.dex */
public final class b implements ie0.d {
    public b(a aVar) {
    }

    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        if ("com/tencent/mm/plugin/ball/view/FloatMenuView".equals(str)) {
            if ("show".equals(str2) && "(Landroid/animation/AnimatorListenerAdapter;)V".equals(str3)) {
                hx1.e.a().e(208, Long.valueOf(System.currentTimeMillis()));
                return;
            } else {
                if ("hide".equals(str2) && "(Landroid/animation/AnimatorListenerAdapter;)V".equals(str3)) {
                    hx1.e.a().e(211, Long.valueOf(System.currentTimeMillis()));
                    return;
                }
                return;
            }
        }
        if ("com/tencent/mm/plugin/ball/view/FloatBallView".equals(str)) {
            if ("onAttachedToWindow".equals(str2) && "()V".equals(str3)) {
                ou2 ou2Var = new ou2();
                ou2Var.f406806d = 5;
                hx1.e.a().e(210, ou2Var);
                return;
            } else if ("onDetachedFromWindow".equals(str2) && "()V".equals(str3)) {
                hx1.e.a().e(212, Long.valueOf(System.currentTimeMillis()));
                return;
            } else {
                if ("show".equals(str2) && "(ZLandroid/animation/AnimatorListenerAdapter;)V".equals(str3)) {
                    ou2 ou2Var2 = new ou2();
                    ou2Var2.f406806d = 3;
                    hx1.e.a().e(210, ou2Var2);
                    return;
                }
                return;
            }
        }
        if ("onFloatMenuBackgroundClicked".equals(str2) && "()V".equals(str3)) {
            hx1.e.a().d(213);
            return;
        }
        if ("onFloatMenuBackPressed".equals(str2) && "()V".equals(str3)) {
            hx1.e.a().d(com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX);
            return;
        }
        if ("onFloatMenuItemClicked".equals(str2) && "(Lcom/tencent/mm/plugin/ball/model/BallInfo;)V".equals(str3)) {
            hx1.e.a().d(215);
        } else if ("onFloatMenuItemRemoved".equals(str2) && "(Lcom/tencent/mm/plugin/ball/model/BallInfo;I)V".equals(str3)) {
            hx1.e.a().d(216);
        }
    }
}
