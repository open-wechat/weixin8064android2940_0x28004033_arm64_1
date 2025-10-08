package aw2;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class t implements x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f10132a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10133b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10134c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f10135d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f10136e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f10137f;

    public t(y yVar, x xVar, int i16, int i17, int i18, String str) {
        this.f10137f = yVar;
        this.f10132a = xVar;
        this.f10133b = i16;
        this.f10134c = i17;
        this.f10135d = i18;
        this.f10136e = str;
    }

    @Override // aw2.x
    public void a(View view, Bitmap bitmap) {
        Bitmap bitmapCreateBitmap;
        int i16;
        int i17;
        Bitmap bitmapO0 = bitmap;
        if (bitmapO0 == null || bitmap.isRecycled()) {
            return;
        }
        y yVar = this.f10137f;
        yVar.getClass();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i18 = this.f10133b;
        int i19 = this.f10134c;
        if (width != i18 || height != i19) {
            float f16 = i19;
            float f17 = height / f16;
            float f18 = i18;
            float f19 = width / f18;
            try {
                if (f17 < f19) {
                    i17 = (int) (f17 * f18);
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(height));
                    arrayList.add(Integer.valueOf(i17));
                    arrayList.add(0);
                    arrayList.add(Integer.valueOf((width - i17) / 2));
                    arrayList.add(bitmapO0);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/game/utils/GameImageUtil", "resizeBitmap", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                    bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
                    ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/game/utils/GameImageUtil", "resizeBitmap", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                    i16 = height;
                } else {
                    int i26 = (int) (f19 * f16);
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(Integer.valueOf(i26));
                    arrayList2.add(Integer.valueOf(width));
                    arrayList2.add(Integer.valueOf((height - i26) / 2));
                    arrayList2.add(0);
                    arrayList2.add(bitmapO0);
                    Object obj2 = new Object();
                    Collections.reverse(arrayList2);
                    ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/game/utils/GameImageUtil", "resizeBitmap", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                    bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue(), ((Integer) arrayList2.get(2)).intValue(), ((Integer) arrayList2.get(3)).intValue(), ((Integer) arrayList2.get(4)).intValue());
                    ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/game/utils/GameImageUtil", "resizeBitmap", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                    i16 = i26;
                    i17 = width;
                }
                m2.j("MicroMsg.GameImageUtil", "resizeBitmap, bitmapW = %d, bitmapH = %d, newWidth = %d, newHeight = %d", Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(i17), Integer.valueOf(i16));
                bitmapO0 = bitmapCreateBitmap;
            } catch (IllegalArgumentException unused) {
            }
        }
        int i27 = this.f10135d;
        if (i27 != 0) {
            bitmapO0 = com.tencent.mm.sdk.platformtools.x.o0(bitmapO0, true, i27);
        }
        ((mn0.h) yVar.f10161d).j(this.f10136e, bitmapO0);
        x xVar = this.f10132a;
        if (xVar != null) {
            xVar.a(view, bitmapO0);
        }
    }

    @Override // aw2.x
    public void b(String str, View view) {
        x xVar = this.f10132a;
        if (xVar != null) {
            xVar.b(str, view);
        }
    }
}
