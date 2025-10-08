package ra1;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import tw4.g4;
import tw4.h4;

/* loaded from: classes6.dex */
public final class r0 extends v {

    /* renamed from: o, reason: collision with root package name */
    public b0 f343792o;

    /* renamed from: p, reason: collision with root package name */
    public g4 f343793p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f343794q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f343795r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(long j16, ta1.g openMaterialScene, Context context, i1 bottomSheet, AppBrandOpenMaterialCollection openMaterialCollection, v0 v0Var, c1 launchAppBrandExecutor) {
        super(j16, openMaterialScene, context, bottomSheet, openMaterialCollection, v0Var, launchAppBrandExecutor);
        kotlin.jvm.internal.o.g(openMaterialScene, "openMaterialScene");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        kotlin.jvm.internal.o.g(openMaterialCollection, "openMaterialCollection");
        kotlin.jvm.internal.o.g(launchAppBrandExecutor, "launchAppBrandExecutor");
        this.f343792o = new b0(y0.HIDE, true);
        this.f343794q = oh5.h.a(new o0(bottomSheet, launchAppBrandExecutor, context, openMaterialCollection));
        this.f343795r = oh5.h.a(q0.f343790d);
    }

    public static final boolean a(r0 r0Var, View view) {
        r0Var.getClass();
        if (!view.isShown()) {
            m2.s("MicroMsg.AppBrand.GridBottomSheetEnhanceLogic", "isViewExposure view is not shown", null);
            return false;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (rect.width() >= view.getMeasuredWidth()) {
            return true;
        }
        m2.j("MicroMsg.AppBrand.GridBottomSheetEnhanceLogic", "isViewExposure, view is visible but not exposure", null);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0138 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(boolean r24) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ra1.r0.b(boolean):void");
    }

    public final void c(boolean z16) {
        List<MenuItem> list;
        g4 g4Var = this.f343793p;
        if (g4Var != null && (list = g4Var.f367632d) != null) {
            for (MenuItem menuItem : list) {
                h4 h4Var = menuItem instanceof h4 ? (h4) menuItem : null;
                if (h4Var != null) {
                    h4Var.f367662r = !z16;
                }
            }
        }
        this.f343805f.Z1 = z16;
    }

    public final Bitmap d(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int i16 = width / 14;
        int i17 = (i16 * 2) + width;
        m2.j("MicroMsg.AppBrand.GridBottomSheetEnhanceLogic", "wrapIconWithPadding, sideLen: " + width + ", padding: " + i16 + ", newSideLen: " + i17, null);
        Bitmap.Config config = bitmap.getConfig();
        kotlin.jvm.internal.o.d(config);
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i17));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/openmaterial/GridBottomSheetEnhanceLogic", "wrapIconWithPadding", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/appbrand/openmaterial/GridBottomSheetEnhanceLogic", "wrapIconWithPadding", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        float f16 = i16;
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, f16, f16, (Paint) null);
        return bitmapCreateBitmap;
    }

    @Override // ra1.z0
    public void n(y0 newEnhanceType) {
        kotlin.jvm.internal.o.g(newEnhanceType, "newEnhanceType");
        m2.j("MicroMsg.AppBrand.GridBottomSheetEnhanceLogic", "enhance, newEnhanceType: " + newEnhanceType + ", curEnhanceState: " + this.f343792o, null);
        if (this.f343792o.f343720a == newEnhanceType) {
            return;
        }
        int iOrdinal = newEnhanceType.ordinal();
        Context context = this.f343804e;
        i1 i1Var = this.f343805f;
        if (iOrdinal == 0) {
            b(true);
        } else if (iOrdinal == 1) {
            b(false);
        } else if (iOrdinal == 2) {
            i1Var.a(new g4(context), null, null);
            i1Var.F = null;
            p0 p0Var = p0.f343789a;
            i1Var.f198468p1 = false;
            i1Var.f198486y = p0Var;
            i1Var.Z1 = false;
            this.f343792o = new b0(y0.HIDE, true);
        }
        if (i1Var.i()) {
            w.b(i1Var, context);
        }
    }
}
