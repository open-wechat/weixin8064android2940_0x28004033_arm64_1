package r93;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import wq4.yf4;

/* loaded from: classes9.dex */
public final class u0 extends h93.h {

    /* renamed from: d, reason: collision with root package name */
    public t83.a f343631d;

    /* renamed from: e, reason: collision with root package name */
    public MultiTaskInfo f343632e;

    /* renamed from: f, reason: collision with root package name */
    public final int f343633f;

    /* renamed from: g, reason: collision with root package name */
    public final int f343634g;

    /* renamed from: h, reason: collision with root package name */
    public final m0 f343635h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f343633f = 10000;
        this.f343634g = 1000;
        this.f343635h = new m0(this, Looper.getMainLooper());
    }

    @Override // h93.h
    public void B3(Object obj) {
    }

    @Override // h93.h
    public void C3(View view, MultiTaskInfo info, yf4 animateData, Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        View decorView;
        Bitmap bitmapJ3;
        String[] strArr;
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(animateData, "animateData");
        this.f343632e = info;
        n0 n0Var = new n0(obj, this);
        if (view == null) {
            c93.d.a(n0Var, 0, 1, null);
            return;
        }
        AppCompatActivity activity = getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity == null || (decorView = mMActivity.getBodyView()) == null) {
            decorView = getActivity().getWindow().getDecorView();
        }
        int width = decorView.getWidth();
        int height = getActivity().getWindow().getDecorView().getHeight();
        int i16 = info.field_type;
        boolean z16 = i16 == 22 || i16 == 25;
        if (info.E0().getBoolean(7)) {
            View viewFindViewById = view.findViewById(R.id.jvo);
            if (viewFindViewById != null && z16 && viewFindViewById.getVisibility() == 0) {
                info.E0().set(7, Boolean.FALSE);
                bitmapJ3 = J3(viewFindViewById, width, height);
            } else {
                View viewFindViewById2 = view.findViewById(R.id.jvd);
                if (viewFindViewById2 != null) {
                    try {
                        int width2 = viewFindViewById2.getWidth();
                        int height2 = viewFindViewById2.getHeight();
                        Bitmap.Config config = Bitmap.Config.RGB_565;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(config);
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(height2));
                        arrayList.add(Integer.valueOf(width2));
                        Object obj2 = new Object();
                        Collections.reverse(arrayList);
                        ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/plugin/multitask/ui/uic/SnapShotMultiTaskUIC", "getDefaultBitmap", "(Landroid/view/View;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                        ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/multitask/ui/uic/SnapShotMultiTaskUIC", "getDefaultBitmap", "(Landroid/view/View;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        Drawable background = viewFindViewById2.getBackground();
                        if (background != null) {
                            background.draw(canvas);
                        }
                        bitmapJ3 = bitmapCreateBitmap;
                    } catch (Exception e16) {
                        boolean z17 = x8.f182599a;
                        m2.e("MicroMsg.SnapShotMultiTaskUIC", "%s", c4.c(e16));
                    }
                } else {
                    bitmapJ3 = null;
                }
            }
        } else {
            View viewFindViewById3 = view.findViewById(R.id.jvo);
            bitmapJ3 = (viewFindViewById3 != null && z16 && viewFindViewById3.getVisibility() == 0) ? J3(viewFindViewById3, width, height) : s93.b.f354099a.a(com.tencent.mm.plugin.multitask.u0.f141695a.c(info), null);
        }
        if (bitmapJ3 == null || bitmapJ3.isRecycled() || bitmapJ3.getWidth() == 0 || bitmapJ3.getHeight() == 0) {
            m2.s("MicroMsg.SnapShotMultiTaskUIC", "startEnterAnim, page get bitmap is null", null);
            c93.d.a(n0Var, 0, 1, null);
            return;
        }
        ((ImageView) getRootView().findViewById(R.id.ths)).setImageBitmap(null);
        t83.a aVar = this.f343631d;
        if (aVar != null && kotlin.jvm.internal.o.b(aVar.getParent(), getRootView())) {
            View rootView = getRootView();
            kotlin.jvm.internal.o.e(rootView, "null cannot be cast to non-null type android.widget.FrameLayout");
            ((FrameLayout) rootView).removeView(this.f343631d);
        }
        if (info.E0().getBoolean(7)) {
            Bitmap bitmapC = r35.g.c(view.findViewById(R.id.jvh));
            this.f343631d = new t83.b(view.getContext(), bitmapJ3, bitmapC);
            if (bitmapC != null) {
                int width3 = (width - bitmapC.getWidth()) / 2;
                int height3 = (height - bitmapC.getHeight()) / 2;
                t83.a aVar2 = this.f343631d;
                if (aVar2 != null) {
                    aVar2.setDefaultDstRect(new Rect(width3, height3, width3 + bitmapC.getWidth(), bitmapC.getHeight() + height3));
                }
            }
        } else {
            this.f343631d = new t83.c(view.getContext(), bitmapJ3);
        }
        t83.a aVar3 = this.f343631d;
        if (aVar3 != null) {
            aVar3.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        }
        View rootView2 = getRootView();
        kotlin.jvm.internal.o.e(rootView2, "null cannot be cast to non-null type android.widget.FrameLayout");
        ((FrameLayout) rootView2).addView(this.f343631d, 0);
        try {
            String string = animateData.getString(1);
            if (x8.K0(string)) {
                c93.d.a(n0Var, 0, 1, null);
                m2.j("MicroMsg.SnapShotMultiTaskUIC", "startEnterAnim, snapPos is null or empty", null);
                return;
            }
            if (string == null || (strArr = (String[]) new wk5.t(",").e(string, 0).toArray(new String[0])) == null) {
                strArr = null;
            }
            if (strArr == null || strArr.length != 4) {
                c93.d.a(n0Var, 0, 1, null);
                return;
            }
            View rootView3 = getRootView();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(rootView3, arrayList2.toArray(), "com/tencent/mm/plugin/multitask/ui/uic/SnapShotMultiTaskUIC", "startEnterAnim", "(Landroid/view/View;Lcom/tencent/mm/plugin/multitask/model/MultiTaskInfo;Lcom/tencent/mm/protocal/protobuf/MultiTaskAnimData;Lcom/tencent/mm/plugin/multitask/listener/OnMultiTaskFBTransformationListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            rootView3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(rootView3, "com/tencent/mm/plugin/multitask/ui/uic/SnapShotMultiTaskUIC", "startEnterAnim", "(Landroid/view/View;Lcom/tencent/mm/plugin/multitask/model/MultiTaskInfo;Lcom/tencent/mm/protocal/protobuf/MultiTaskAnimData;Lcom/tencent/mm/plugin/multitask/listener/OnMultiTaskFBTransformationListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            Rect rect = new Rect(0, 0, width, height);
            Integer numValueOf = Integer.valueOf(strArr[0]);
            kotlin.jvm.internal.o.f(numValueOf, "valueOf(...)");
            int iIntValue = numValueOf.intValue();
            Integer numValueOf2 = Integer.valueOf(strArr[1]);
            kotlin.jvm.internal.o.f(numValueOf2, "valueOf(...)");
            int iIntValue2 = numValueOf2.intValue();
            Integer numValueOf3 = Integer.valueOf(strArr[2]);
            kotlin.jvm.internal.o.f(numValueOf3, "valueOf(...)");
            int iIntValue3 = numValueOf3.intValue();
            Integer numValueOf4 = Integer.valueOf(strArr[3]);
            kotlin.jvm.internal.o.f(numValueOf4, "valueOf(...)");
            Rect rect2 = new Rect(iIntValue, iIntValue2, iIntValue3, numValueOf4.intValue());
            int iWidth = rect2.left + (rect2.width() / 2);
            int iHeight = rect2.top + (rect2.height() / 2);
            float fWidth = (rect.left + (rect.width() / 2)) - iWidth;
            float fHeight = (rect.top + (rect.height() / 2)) - iHeight;
            float f16 = width;
            float fWidth2 = rect2.width() / f16;
            t83.a aVar4 = this.f343631d;
            if (aVar4 != null) {
                aVar4.setTranslationX(-fWidth);
            }
            t83.a aVar5 = this.f343631d;
            if (aVar5 != null) {
                aVar5.setTranslationY(-fHeight);
            }
            t83.a aVar6 = this.f343631d;
            if (aVar6 != null) {
                aVar6.setScaleX(fWidth2);
            }
            t83.a aVar7 = this.f343631d;
            if (aVar7 != null) {
                aVar7.setScaleY(fWidth2);
            }
            if (!oj.T()) {
                t83.a aVar8 = this.f343631d;
                if (aVar8 != null) {
                    aVar8.setDstRect(new Rect(0, 0, width, height));
                }
                t83.a aVar9 = this.f343631d;
                if (aVar9 != null) {
                    aVar9.c(width, height);
                }
            }
            float f17 = height;
            float fHeight2 = (((f17 * fWidth2) - rect2.height()) / 2) * (1 / fWidth2);
            t83.a aVar10 = this.f343631d;
            if (aVar10 != null) {
                aVar10.a(0.0f, fHeight2, f16, f17 - fHeight2);
            }
            t83.a aVar11 = this.f343631d;
            if (aVar11 != null) {
                float f18 = w83.e.f389837u / fWidth2;
                aVar11.b(0.0f, 0.0f, 0.0f, 0.0f, f18, f18, f18, f18);
            }
            gw4.b.b(this.f343631d).l(0.0f).m(0.0f).d(1.0f).e(1.0f).j(new r0(width, height, fWidth2, rect2, this)).g(new DecelerateInterpolator()).o(new s0(n0Var, bitmapJ3)).n(new t0(n0Var)).f(250L).k();
        } catch (Exception e17) {
            c93.d.a(n0Var, 0, 1, null);
            m2.e("MicroMsg.SnapShotMultiTaskUIC", "get pos value failed, %s", e17.getMessage());
        }
    }

    @Override // h93.h
    public void E3() {
    }

    @Override // h93.h
    public void F3() {
        K3();
        L3();
        Context context = getRootView().getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((MultiTaskUIC) zVar.a((AppCompatActivity) context).a(MultiTaskUIC.class)).G3(true);
    }

    @Override // h93.b
    public boolean F4(int i16) {
        return i16 == 1048576;
    }

    @Override // h93.h
    public void G3() {
    }

    public final Bitmap J3(View view, int i16, int i17) {
        float f16 = i16;
        float f17 = i17;
        float f18 = f16 / f17;
        float width = view.getWidth() / view.getHeight();
        float height = f18 > width ? (view.getHeight() / f17) * f16 : view.getWidth();
        float height2 = f18 > width ? view.getHeight() : (view.getWidth() / f16) * f17;
        Bitmap.Config config = Bitmap.Config.RGB_565;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf((int) height2));
        arrayList.add(Integer.valueOf((int) height));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/multitask/ui/uic/SnapShotMultiTaskUIC", "getVideoCoverBitmap", "(Landroid/view/View;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/multitask/ui/uic/SnapShotMultiTaskUIC", "getVideoCoverBitmap", "(Landroid/view/View;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-16777216);
        canvas.translate(f18 > width ? (height - view.getWidth()) / 2.0f : 0.0f, f18 <= width ? (height2 - view.getHeight()) / 2.0f : 0.0f);
        view.draw(canvas);
        return bitmapCreateBitmap;
    }

    @Override // h93.b
    public h93.a K() {
        return h93.a.f260156f;
    }

    public void K3() {
        boolean z16 = getRootView().getVisibility() == 8;
        m2.j("MicroMsg.SnapShotMultiTaskUIC", "hideSnapshotUIC, isInVisible:%b", Boolean.valueOf(z16));
        if (z16) {
            return;
        }
        View rootView = getRootView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(rootView, arrayList.toArray(), "com/tencent/mm/plugin/multitask/ui/uic/SnapShotMultiTaskUIC", "hideSnapshotUIC", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        rootView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(rootView, "com/tencent/mm/plugin/multitask/ui/uic/SnapShotMultiTaskUIC", "hideSnapshotUIC", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getRootView().setTranslationX(0.0f - s93.b.f354100b);
        ((ImageView) getRootView().findViewById(R.id.ths)).setImageBitmap(null);
        t83.a aVar = this.f343631d;
        if (aVar == null || !kotlin.jvm.internal.o.b(aVar.getParent(), getRootView())) {
            return;
        }
        t83.a aVar2 = this.f343631d;
        ViewParent parent = aVar2 != null ? aVar2.getParent() : null;
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) parent).removeView(this.f343631d);
        this.f343631d = null;
    }

    public void L3() {
        ((ProgressBar) getRootView().findViewById(R.id.tht)).setVisibility(8);
        int i16 = this.f343634g;
        m0 m0Var = this.f343635h;
        m0Var.removeMessages(i16);
        m0Var.removeMessages(0);
    }

    public boolean M3() {
        return getRootView().getVisibility() == 0;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.bxl;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onKeyDown(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onKeyUp(int i16, KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRestoreInstanceState(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onStartActivityForResult(Intent intent, int i16, Bundle bundle) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f343633f = 10000;
        this.f343634g = 1000;
        this.f343635h = new m0(this, Looper.getMainLooper());
    }
}
