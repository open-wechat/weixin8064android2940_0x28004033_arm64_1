package go3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.TextPaint;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import wq4.tc6;

/* loaded from: classes11.dex */
public class p2 {

    /* renamed from: c */
    public static final ExecutorService f255018c = ((rd5.t0) rd5.t0.f344539d).o("ScanTranslationRender");

    /* renamed from: a */
    public volatile int f255019a;

    /* renamed from: b */
    public volatile o2 f255020b;

    public static Bitmap a(p2 p2Var, Bitmap bitmap, Rect rect) {
        p2Var.getClass();
        int iHeight = (int) (rect.height() * 0.1f);
        int iWidth = ((int) (rect.width() * 0.1f)) / 2;
        int i16 = rect.left - iWidth;
        if (i16 < 0) {
            i16 = 0;
        }
        rect.left = i16;
        int i17 = iHeight / 2;
        int i18 = rect.top - i17;
        if (i18 < 0) {
            i18 = 0;
        }
        rect.top = i18;
        rect.right = rect.right + iWidth > bitmap.getWidth() ? bitmap.getWidth() : iWidth + rect.right;
        rect.bottom = rect.bottom + i17 > bitmap.getHeight() ? bitmap.getHeight() : rect.bottom + i17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationRender", "get bg area rect %s", rect);
        int i19 = rect.left;
        int i26 = rect.top;
        int iWidth2 = rect.width();
        int iHeight2 = rect.height();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iHeight2));
        arrayList.add(Integer.valueOf(iWidth2));
        arrayList.add(Integer.valueOf(i26));
        arrayList.add(Integer.valueOf(i19));
        arrayList.add(bitmap);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/scanner/util/ScanTranslationRender", "getBgAreaBitmap", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/scanner/util/ScanTranslationRender", "getBgAreaBitmap", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
        return bitmapCreateBitmap;
    }

    public static int[] b(p2 p2Var, Bitmap bitmap) {
        p2Var.getClass();
        b5.i iVar = new b5.f(bitmap).b().f12534d;
        if (iVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationRender", "can not find suitable swatch", null);
            return oj.c(bitmap, bitmap.getWidth(), bitmap.getHeight());
        }
        iVar.a();
        return new int[]{iVar.f12524d, iVar.f12528h};
    }

    public static float c(p2 p2Var, tc6 tc6Var) {
        p2Var.getClass();
        TextPaint textPaint = new TextPaint();
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setTextSize(16.0f);
        DynamicLayout dynamicLayout = new DynamicLayout(tc6Var.f410677i, textPaint, tc6Var.f410674f, Layout.Alignment.ALIGN_NORMAL, 1.5f, 0.0f, true);
        while (dynamicLayout.getLineBottom(dynamicLayout.getLineCount() - 1) < tc6Var.f410675g) {
            textPaint.setTextSize(textPaint.getTextSize() + 0.5f);
            textPaint.getTextSize();
            dynamicLayout = new DynamicLayout(tc6Var.f410677i, textPaint, tc6Var.f410674f, Layout.Alignment.ALIGN_NORMAL, 1.5f, 0.0f, true);
        }
        while (dynamicLayout.getLineBottom(dynamicLayout.getLineCount() - 1) > tc6Var.f410675g && textPaint.getTextSize() > 1.0f) {
            textPaint.setTextSize(textPaint.getTextSize() - 0.5f);
            textPaint.getTextSize();
            dynamicLayout = new DynamicLayout(tc6Var.f410677i, textPaint, tc6Var.f410674f, Layout.Alignment.ALIGN_NORMAL, 1.5f, 0.0f, true);
        }
        return textPaint.getTextSize();
    }

    public static void d(p2 p2Var, float f16, int i16, tc6 tc6Var, Canvas canvas) {
        p2Var.getClass();
        TextPaint textPaint = new TextPaint();
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setColor(i16);
        textPaint.setTextSize(f16);
        textPaint.setAntiAlias(true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationRender", "alignment %d", Integer.valueOf(tc6Var.f410680o));
        DynamicLayout dynamicLayout = new DynamicLayout(tc6Var.f410677i, textPaint, tc6Var.f410674f, tc6Var.f410680o == 2 ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL, 1.5f, 0.0f, true);
        canvas.save();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationRender", "translate %d, %d, textHeight %d, rect Height %d", Integer.valueOf(tc6Var.f410672d), Integer.valueOf(tc6Var.f410673e), Integer.valueOf(dynamicLayout.getHeight()), Integer.valueOf(tc6Var.f410675g));
        if (dynamicLayout.getHeight() < tc6Var.f410675g) {
            canvas.translate(tc6Var.f410672d, tc6Var.f410673e + ((r0 - dynamicLayout.getHeight()) / 2));
        } else {
            canvas.translate(tc6Var.f410672d, tc6Var.f410673e);
        }
        dynamicLayout.draw(canvas);
        canvas.restore();
    }

    public void e(int i16, List list, float f16, Bitmap bitmap, o2 o2Var) {
        if (i16 == 0 || list == null || list.size() <= 0 || o2Var == null) {
            return;
        }
        if (this.f255019a != 0 && i16 != this.f255019a) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationRender", "stop current session %d, start new session %d", Integer.valueOf(this.f255019a), Integer.valueOf(i16));
            this.f255019a = 0;
            this.f255020b = null;
        }
        this.f255019a = i16;
        this.f255020b = o2Var;
        new n2(this, i16, list, f16, bitmap).f(new Void[0]);
    }
}
