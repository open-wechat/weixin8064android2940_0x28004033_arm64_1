package com.tencent.mm.plugin.ball.ui;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import ki1.l2;
import ki1.n2;

/* loaded from: classes13.dex */
public class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z f87956d;

    public y(z zVar) {
        this.f87956d = zVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        z zVar = this.f87956d;
        Point point = zVar.f87958b;
        fi1.b bVar = zVar.f87957a;
        if (point == null) {
            if (bVar != null) {
                bVar.a();
                return;
            }
            return;
        }
        Integer numValueOf = Integer.valueOf(point.x);
        Integer numValueOf2 = Integer.valueOf(point.y);
        float f16 = zVar.f87961e;
        m2.j("MicroMsg.FloatBallSwipeTransformationHelper", "doMaskAnimation, ballPos(x:%d, y:%d), lastSwipePosX:%f", numValueOf, numValueOf2, Float.valueOf(f16));
        wh1.w wVar = zVar.f87959c;
        if (wVar.getMaskView() == null) {
            m2.s("MicroMsg.FloatBallSwipeTransformationHelper", "doMaskAnimation, page mask view is null", null);
            bVar.a();
            return;
        }
        if (wVar.getContentView() == null) {
            m2.s("MicroMsg.FloatBallSwipeTransformationHelper", "doMaskAnimation, page content view is null", null);
            bVar.a();
            return;
        }
        if (wVar.a() == null) {
            m2.s("MicroMsg.FloatBallSwipeTransformationHelper", "doMaskAnimation, page root view is null", null);
            bVar.a();
            return;
        }
        Bitmap bitmap = wVar.getBitmap();
        if (bitmap == null || bitmap.isRecycled() || bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
            m2.s("MicroMsg.FloatBallSwipeTransformationHelper", "doMaskAnimation, page get bitmap is null", null);
            bVar.a();
            return;
        }
        n2 n2Var = new n2(wVar.getActivity(), bitmap);
        n2Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        zh1.x xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
        if (xVarDa == null || !xVarDa.U()) {
            int i16 = point.x;
            int i17 = point.y;
            int i18 = ji1.c0.f280150b;
            n2Var.f289831q = i16;
            n2Var.f289832r = i17;
            n2Var.f289828n = i18 / 2;
            n2Var.f289829o = i18;
            n2Var.f289830p = i18;
        } else {
            int i19 = point.x;
            int i26 = point.y;
            int i27 = ji1.c0.f280156h;
            Point point2 = zVar.f87960d;
            int i28 = point2 != null ? point2.x : ji1.c0.f280150b;
            int i29 = point2 != null ? point2.y : ji1.c0.f280150b;
            n2Var.f289831q = i19;
            n2Var.f289832r = i26;
            n2Var.f289828n = i27;
            n2Var.f289829o = i28;
            n2Var.f289830p = i29;
        }
        n2Var.setContentStartPosX((int) f16);
        n2Var.setListener(new d0(xVarDa, n2Var, bVar, wVar));
        ViewGroup viewGroupA = wVar.a();
        viewGroupA.addView(n2Var, viewGroupA.getChildCount());
        View contentView = wVar.getContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/ball/ui/FloatBallSwipeTransformationHelper", "doMaskAnimation", "(Lcom/tencent/mm/plugin/ball/adapter/IFloatBallPageAdapter;Landroid/graphics/Point;Landroid/graphics/Point;FLcom/tencent/mm/plugin/ball/listener/OnFloatBallTransformationListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/ball/ui/FloatBallSwipeTransformationHelper", "doMaskAnimation", "(Lcom/tencent/mm/plugin/ball/adapter/IFloatBallPageAdapter;Landroid/graphics/Point;Landroid/graphics/Point;FLcom/tencent/mm/plugin/ball/listener/OnFloatBallTransformationListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        int i36 = n2Var.f289835u;
        n2Var.f289836v = i36 > 0;
        int i37 = n2Var.f289831q;
        if (i36 < i37) {
            i37 = i36;
        }
        PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt("canvasTranslationX", i36, i37);
        int i38 = n2Var.f289831q;
        if (n2Var.f289836v) {
            int i39 = n2Var.f289835u;
            i38 = i39 < i38 ? i38 - i39 : 0;
        }
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofInt("translationX", 0, i38), PropertyValuesHolder.ofInt("translationY", 0, n2Var.f289832r), PropertyValuesHolder.ofFloat("scaleX", 1.0f, n2Var.f289829o / n2Var.f289833s), PropertyValuesHolder.ofFloat("scaleY", 1.0f, n2Var.f289830p / n2Var.f289834t), propertyValuesHolderOfInt, PropertyValuesHolder.ofInt("bgAlpha", 255, 0));
        valueAnimatorOfPropertyValuesHolder.setDuration(300);
        valueAnimatorOfPropertyValuesHolder.setInterpolator(linearInterpolator);
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new l2(n2Var));
        valueAnimatorOfPropertyValuesHolder.addListener(new ki1.m2(n2Var));
        valueAnimatorOfPropertyValuesHolder.start();
    }
}
