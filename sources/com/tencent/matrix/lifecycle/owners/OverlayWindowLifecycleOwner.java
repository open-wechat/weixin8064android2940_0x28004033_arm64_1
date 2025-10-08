package com.tencent.matrix.lifecycle.owners;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.tencent.matrix.lifecycle.StatefulOwner;
import com.tencent.midas.data.APMidasPluginInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import ph5.n0;
import ph5.p0;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b0\u00101J\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0000H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\b\t\u0010\nJ\u0006\u0010\f\u001a\u00020\u0003J\u0006\u0010\r\u001a\u00020\u0003J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0000\u00a2\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u0015R$\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u0016j\b\u0012\u0004\u0012\u00020\u0017`\u00188\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u001c\u0010\u001dR&\u0010 \u001a\u0012\u0012\u0002\b\u0003\u0018\u00010\u001ej\b\u0012\u0002\b\u0003\u0018\u0001`\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\"\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\"\u0010#R#\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010$8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b/\u0010#\u00a8\u00062"}, d2 = {"Lcom/tencent/matrix/lifecycle/owners/OverlayWindowLifecycleOwner;", "Lcom/tencent/matrix/lifecycle/StatefulOwner;", "Landroid/view/ViewGroup$LayoutParams;", "", "isOverlayType", "inject", "Loh5/f0;", "prepareWindowGlobal", "enable", "init$matrix_android_lib_release", "(Z)V", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "hasVisibleWindow", "hasOverlayWindow", "", "Landroid/view/View;", "getAllViews$matrix_android_lib_release", "()Ljava/util/List;", "getAllViews", "", "TAG", "Ljava/lang/String;", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "overlayViews", "Ljava/util/HashSet;", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "WindowManagerGlobal_mRoots", "Ljava/util/ArrayList;", "injected", "Z", "Lvi/a0;", "Field_ViewRootImpl_mView$delegate", "Loh5/g;", "getField_ViewRootImpl_mView", "()Lvi/a0;", "Field_ViewRootImpl_mView", "Lcom/tencent/matrix/lifecycle/owners/a;", "onViewRootChangedListener$delegate", "getOnViewRootChangedListener", "()Lcom/tencent/matrix/lifecycle/owners/a;", "onViewRootChangedListener", "fallbacked", "<init>", "()V", "matrix-android-lib_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes11.dex */
public final class OverlayWindowLifecycleOwner extends StatefulOwner {
    private static final String TAG = "Matrix.OverlayWindowLifecycleOwner";
    private static ArrayList<?> WindowManagerGlobal_mRoots;
    private static volatile boolean fallbacked;
    private static volatile boolean injected;
    public static final OverlayWindowLifecycleOwner INSTANCE = new OverlayWindowLifecycleOwner();
    private static final HashSet<Object> overlayViews = new HashSet<>();
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());

    /* renamed from: Field_ViewRootImpl_mView$delegate, reason: from kotlin metadata */
    private static final oh5.g Field_ViewRootImpl_mView = oh5.h.a(j.f34165d);

    /* renamed from: onViewRootChangedListener$delegate, reason: from kotlin metadata */
    private static final oh5.g onViewRootChangedListener = oh5.h.a(m.f34176d);

    private OverlayWindowLifecycleOwner() {
        super(false, 1, null);
    }

    public final vi.a0 getField_ViewRootImpl_mView() {
        return (vi.a0) Field_ViewRootImpl_mView.getValue();
    }

    private final a getOnViewRootChangedListener() {
        return (a) onViewRootChangedListener.getValue();
    }

    private final OverlayWindowLifecycleOwner inject() {
        Object objA;
        try {
            if (injected) {
                vi.j.b(TAG, "already injected", new Object[0]);
            } else {
                Class<?> cls = Class.forName("android.view.WindowManagerGlobal");
                Object[] objArr = new Object[0];
                vi.b0 b0Var = new vi.b0(cls, "getInstance", new Class[0]);
                synchronized (b0Var) {
                    objA = b0Var.a(null, false, objArr);
                }
                Object WindowManagerGlobal_mLock = vi.c0.a(cls, "mLock", objA);
                kotlin.jvm.internal.o.f(WindowManagerGlobal_mLock, "WindowManagerGlobal_mLock");
                synchronized (WindowManagerGlobal_mLock) {
                    b bVar = new b((ArrayList) vi.c0.a(cls, "mRoots", objA), getOnViewRootChangedListener());
                    vi.a0 a0Var = new vi.a0(cls, "mRoots");
                    synchronized (a0Var) {
                        a0Var.d(objA, bVar, false);
                    }
                    WindowManagerGlobal_mRoots = bVar;
                }
                injected = true;
            }
        } catch (Throwable th6) {
            vi.j.d(TAG, th6, "", new Object[0]);
        }
        return this;
    }

    public final boolean isOverlayType(ViewGroup.LayoutParams layoutParams) {
        int i16;
        if (layoutParams instanceof WindowManager.LayoutParams) {
            return Build.VERSION.SDK_INT < 26 ? ((WindowManager.LayoutParams) layoutParams).type == 2002 : !((i16 = ((WindowManager.LayoutParams) layoutParams).type) != 2038 && i16 != 2002);
        }
        return false;
    }

    private final void prepareWindowGlobal() throws ClassNotFoundException {
        Object objA;
        if (WindowManagerGlobal_mRoots == null) {
            if (fallbacked) {
                throw new ClassNotFoundException("WindowManagerGlobal_mRoots not found");
            }
            vi.j.c(TAG, "monitor disabled, fallback init", new Object[0]);
            fallbacked = true;
            ArrayList<?> arrayList = null;
            try {
                Class<?> cls = Class.forName("android.view.WindowManagerGlobal");
                Object[] objArr = new Object[0];
                vi.b0 b0Var = new vi.b0(cls, "getInstance", new Class[0]);
                synchronized (b0Var) {
                    objA = b0Var.a(null, false, objArr);
                }
                arrayList = (ArrayList) vi.c0.a(cls, "mRoots", objA);
            } catch (Throwable th6) {
                vi.j.d(TAG, th6, "", new Object[0]);
            }
            WindowManagerGlobal_mRoots = arrayList;
        }
        if (WindowManagerGlobal_mRoots == null) {
            throw new ClassNotFoundException("WindowManagerGlobal_mRoots not found");
        }
        if (getField_ViewRootImpl_mView() == null) {
            throw new ClassNotFoundException("Field_ViewRootImpl_mView not found");
        }
    }

    public final List<View> getAllViews$matrix_android_lib_release() {
        p0 p0Var = p0.f327427d;
        try {
            INSTANCE.prepareWindowGlobal();
            ArrayList<?> arrayList = WindowManagerGlobal_mRoots;
            if (arrayList == null) {
                return p0Var;
            }
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
            for (Object obj : arrayList) {
                vi.a0 field_ViewRootImpl_mView = INSTANCE.getField_ViewRootImpl_mView();
                kotlin.jvm.internal.o.d(field_ViewRootImpl_mView);
                arrayList2.add((View) field_ViewRootImpl_mView.a(obj));
            }
            return n0.Q0(arrayList2);
        } catch (Throwable th6) {
            vi.j.d(TAG, th6, "", new Object[0]);
            return p0Var;
        }
    }

    public final boolean hasOverlayWindow() {
        ViewGroup.LayoutParams layoutParams;
        if (injected) {
            return active();
        }
        try {
            INSTANCE.prepareWindowGlobal();
            ArrayList<?> arrayList = WindowManagerGlobal_mRoots;
            kotlin.jvm.internal.o.d(arrayList);
            if (arrayList.isEmpty()) {
                return false;
            }
            for (Object obj : arrayList) {
                OverlayWindowLifecycleOwner overlayWindowLifecycleOwner = INSTANCE;
                vi.a0 field_ViewRootImpl_mView = overlayWindowLifecycleOwner.getField_ViewRootImpl_mView();
                kotlin.jvm.internal.o.d(field_ViewRootImpl_mView);
                View view = (View) field_ViewRootImpl_mView.a(obj);
                if (view != null && (layoutParams = view.getLayoutParams()) != null && overlayWindowLifecycleOwner.isOverlayType(layoutParams) && view.getVisibility() == 0 && view.getWindowVisibility() == 0) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th6) {
            vi.j.d(TAG, th6, "", new Object[0]);
            return false;
        }
    }

    public final boolean hasVisibleWindow() {
        try {
            INSTANCE.prepareWindowGlobal();
            ArrayList<?> arrayList = WindowManagerGlobal_mRoots;
            kotlin.jvm.internal.o.d(arrayList);
            if (arrayList.isEmpty()) {
                return false;
            }
            for (Object obj : arrayList) {
                vi.a0 field_ViewRootImpl_mView = INSTANCE.getField_ViewRootImpl_mView();
                kotlin.jvm.internal.o.d(field_ViewRootImpl_mView);
                View view = (View) field_ViewRootImpl_mView.a(obj);
                if (view != null && view.getVisibility() == 0 && view.getWindowVisibility() == 0) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th6) {
            vi.j.d(TAG, th6, "", new Object[0]);
            return false;
        }
    }

    public final void init$matrix_android_lib_release(boolean enable) {
        if (enable) {
            inject();
        } else {
            vi.j.c(TAG, "disabled", new Object[0]);
        }
    }
}
