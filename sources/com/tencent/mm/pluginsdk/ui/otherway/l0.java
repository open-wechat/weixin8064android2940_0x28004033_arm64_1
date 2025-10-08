package com.tencent.mm.pluginsdk.ui.otherway;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class l0 {
    public l0(kotlin.jvm.internal.i iVar) {
    }

    public static void c(l0 l0Var, String str, ImageView imageView, float f16, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            f16 = 0.5f;
        }
        l0Var.getClass();
        kotlin.jvm.internal.o.g(imageView, "imageView");
        if (a3.q()) {
            pe0.k kVar = new pe0.k(imageView.getWidth(), imageView.getHeight());
            kVar.f326714d = f16;
            pe0.n0 n0Var = (pe0.n0) bv4.n0.c(pe0.n0.class);
            if (str == null) {
                str = "";
            }
            ((qy2.g) n0Var).aa(imageView, str, kVar);
            return;
        }
        ij0.f fVar = new ij0.f();
        fVar.f270477k = true;
        fVar.f270467a = true;
        ij0.i iVarA = fVar.a();
        fj0.a aVar = fj0.e.f229622b;
        if (str == null) {
            str = "";
        }
        aVar.c(str, imageView, iVarA);
    }

    public final Bitmap a(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Rect bounds = drawable.getBounds();
        kotlin.jvm.internal.o.f(bounds, "getBounds(...)");
        int iWidth = !bounds.isEmpty() ? bounds.width() : drawable.getIntrinsicWidth();
        int iHeight = !bounds.isEmpty() ? bounds.height() : drawable.getIntrinsicHeight();
        if (iWidth <= 0) {
            iWidth = 1;
        }
        if (iHeight <= 0) {
            iHeight = 1;
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iHeight));
        arrayList.add(Integer.valueOf(iWidth));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/otherway/OpenWayItemConvert$Companion", "convertDrawableToRoundedBitmap", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/pluginsdk/ui/otherway/OpenWayItemConvert$Companion", "convertDrawableToRoundedBitmap", "(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        drawable.setBounds(bounds);
        return bitmapCreateBitmap;
    }

    public final Drawable b(Context context, ResolveInfo ri6) throws PackageManager.NameNotFoundException {
        Drawable drawableH;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(ri6, "ri");
        try {
            Drawable drawableH2 = null;
            if (ri6.resolvePackageName != null && ri6.icon != 0) {
                Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(ri6.resolvePackageName);
                kotlin.jvm.internal.o.f(resourcesForApplication, "getResourcesForApplication(...)");
                try {
                    drawableH = js4.i.h(resourcesForApplication, ri6.icon);
                } catch (Resources.NotFoundException unused) {
                    drawableH = null;
                }
                if (drawableH != null) {
                    return drawableH;
                }
            }
            int iconResource = ri6.getIconResource();
            if (iconResource != 0) {
                Resources resourcesForApplication2 = context.getPackageManager().getResourcesForApplication(ri6.activityInfo.packageName);
                kotlin.jvm.internal.o.f(resourcesForApplication2, "getResourcesForApplication(...)");
                try {
                    drawableH2 = js4.i.h(resourcesForApplication2, iconResource);
                } catch (Resources.NotFoundException unused2) {
                }
                if (drawableH2 != null) {
                    m2.j("MicroMsg.SimpleAppInfoItemConvert", "loadIconForResolveInfo iconRes %d done", Integer.valueOf(iconResource));
                    return drawableH2;
                }
            }
        } catch (PackageManager.NameNotFoundException e16) {
            m2.e("MicroMsg.SimpleAppInfoItemConvert", "Couldn't find resources for package", e16);
        }
        return ri6.loadIcon(context.getPackageManager());
    }
}
