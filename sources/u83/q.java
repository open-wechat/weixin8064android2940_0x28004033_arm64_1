package u83;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import bv4.n0;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final q f371531a = new q();

    public final Bitmap a(s83.c pageAdapter, Point ballPos, Bitmap bitmap, boolean z16, float f16, c93.d dVar, boolean z17, boolean z18) {
        Bitmap bitmap2;
        Bitmap bitmap3;
        a0 a0Var;
        View contentView;
        kotlin.jvm.internal.o.g(pageAdapter, "pageAdapter");
        kotlin.jvm.internal.o.g(ballPos, "ballPos");
        m2.j("MicroMsg.MultiTaskFBSwipeTransformationHelper", "doMaskAnimation, ballPos(x:%d, y:%d), lastSwipePosX:%f", Integer.valueOf(ballPos.x), Integer.valueOf(ballPos.y), Float.valueOf(f16));
        if (!z18) {
            if (pageAdapter.getMaskView() == null) {
                m2.s("MicroMsg.MultiTaskFBSwipeTransformationHelper", "doMaskAnimation, page mask view is null", null);
                if (dVar != null) {
                    c93.d.a(dVar, 0, 1, null);
                }
                return null;
            }
            if (pageAdapter.getContentView() == null) {
                m2.s("MicroMsg.MultiTaskFBSwipeTransformationHelper", "doMaskAnimation, page content view is null", null);
                if (dVar != null) {
                    c93.d.a(dVar, 0, 1, null);
                }
                return null;
            }
        }
        if (pageAdapter.a() == null) {
            m2.s("MicroMsg.MultiTaskFBSwipeTransformationHelper", "doMaskAnimation, page root view is null", null);
            if (dVar != null) {
                c93.d.a(dVar, 0, 1, null);
            }
            return null;
        }
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(z18);
        s83.i iVar = (s83.i) pageAdapter;
        objArr[1] = Boolean.valueOf(iVar.f353841m == null);
        m2.j("MicroMsg.MultiTaskFBSwipeTransformationHelper", "isItemAnim: %s, itemBitmap == null: %s", objArr);
        if (!z18 || iVar.f353841m == null) {
            m2.j("MicroMsg.MultiTaskFBSwipeTransformationHelper", "doMaskAnimation use bitmap", null);
            bitmap2 = pageAdapter.getBitmap();
        } else {
            m2.j("MicroMsg.MultiTaskFBSwipeTransformationHelper", "doMaskAnimation use itemBitmap", null);
            Rect rectB = b(pageAdapter);
            Bitmap bitmapCreateScaledBitmap = iVar.f353841m;
            if (bitmapCreateScaledBitmap != null && rectB != null) {
                int iWidth = rectB.width();
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, iWidth, (bitmapCreateScaledBitmap.getHeight() * iWidth) / bitmapCreateScaledBitmap.getWidth(), true);
                kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
            }
            bitmap2 = bitmapCreateScaledBitmap;
        }
        if (bitmap2 == null || bitmap2.isRecycled() || bitmap2.getWidth() == 0 || bitmap2.getHeight() == 0) {
            m2.s("MicroMsg.MultiTaskFBSwipeTransformationHelper", "doMaskAnimation, page get bitmap is null", null);
            if (dVar != null) {
                c93.d.a(dVar, 0, 1, null);
            }
            return null;
        }
        Bitmap bitmap4 = z16 ? bitmap2 : bitmap;
        if (!z18 || iVar.f353841m == null) {
            m2.j("MicroMsg.MultiTaskFBSwipeTransformationHelper", "doMaskAnimation use defaultRect", null);
            bitmap3 = bitmap4;
            a0Var = new a0(pageAdapter.getActivity(), bitmap2, null, 0, 0);
        } else {
            m2.j("MicroMsg.MultiTaskFBSwipeTransformationHelper", "doMaskAnimation use itemRect", null);
            Activity activity = pageAdapter.getActivity();
            Rect rectB2 = b(pageAdapter);
            ViewGroup viewGroupA = pageAdapter.a();
            Integer numValueOf = viewGroupA != null ? Integer.valueOf(viewGroupA.getWidth()) : null;
            ViewGroup viewGroupA2 = pageAdapter.a();
            a0Var = new a0(activity, bitmap2, rectB2, numValueOf, viewGroupA2 != null ? Integer.valueOf(viewGroupA2.getHeight()) : null);
            bitmap3 = bitmap4;
        }
        a0Var.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        int i16 = ballPos.x;
        int i17 = ballPos.y;
        int i18 = s93.c.f354101a;
        int i19 = s93.c.f354102b / 2;
        a0Var.f371473r = i16;
        a0Var.f371474s = i17;
        a0Var.f371472q = i19;
        a0Var.setContentStartPosX((int) f16);
        a0Var.setListener(new l(dVar, bitmap3, a0Var));
        ViewGroup viewGroupA3 = pageAdapter.a();
        if (viewGroupA3 != null) {
            viewGroupA3.addView(a0Var, viewGroupA3.getChildCount());
        }
        if (z17 && !z18 && (contentView = pageAdapter.getContentView()) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskFBSwipeTransformationHelper", "doMaskAnimation", "(Lcom/tencent/mm/plugin/multitask/adapter/IMultiTaskPageAdapter;Landroid/graphics/Point;Landroid/graphics/Bitmap;ZFLcom/tencent/mm/plugin/multitask/listener/OnMultiTaskFBTransformationListener;ZZ)Landroid/graphics/Bitmap;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(contentView, "com/tencent/mm/plugin/multitask/animation/floatball/MultiTaskFBSwipeTransformationHelper", "doMaskAnimation", "(Lcom/tencent/mm/plugin/multitask/adapter/IMultiTaskPageAdapter;Landroid/graphics/Point;Landroid/graphics/Bitmap;ZFLcom/tencent/mm/plugin/multitask/listener/OnMultiTaskFBTransformationListener;ZZ)Landroid/graphics/Bitmap;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (((p1) ((l0) n0.c(l0.class))).da()) {
            a0Var.a(z17 ? 250 : 500, lw4.h.f301234a.a(), z17);
        } else {
            a0Var.a(250, new LinearInterpolator(), z17);
        }
        Object[] objArr2 = new Object[2];
        objArr2[0] = viewGroupA3 != null ? Integer.valueOf(viewGroupA3.getWidth()) : null;
        objArr2[1] = viewGroupA3 != null ? Integer.valueOf(viewGroupA3.getHeight()) : null;
        m2.j("MicroMsg.MultiTaskFBSwipeTransformationHelper", "decorView width: %s, height: %s", objArr2);
        return bitmap3;
    }

    public final Rect b(s83.c cVar) {
        Rect rect;
        ViewGroup viewGroupA = cVar.a();
        Context context = viewGroupA != null ? viewGroupA.getContext() : null;
        if (context == null || (rect = ((s83.i) cVar).f353840i) == null) {
            return null;
        }
        return new Rect(is4.a.b(context, rect.left), is4.a.b(context, rect.top), is4.a.b(context, rect.right), is4.a.b(context, rect.bottom));
    }
}
