package m83;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.p1;
import com.tencent.xweb.r1;
import java.util.ArrayList;
import java.util.Collections;
import s65.u2;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a */
    public final Context f303396a;

    /* renamed from: b */
    public final FrameLayout f303397b;

    /* renamed from: c */
    public int f303398c;

    /* renamed from: d */
    public int f303399d;

    /* renamed from: e */
    public p1 f303400e;

    /* renamed from: f */
    public String f303401f;

    /* renamed from: g */
    public String f303402g;

    /* renamed from: h */
    public int f303403h;

    /* renamed from: i */
    public int f303404i;

    /* renamed from: j */
    public final i83.h f303405j;

    /* renamed from: k */
    public di5.l f303406k;

    /* renamed from: l */
    public boolean f303407l;

    public c(Context context, b statusManager, k kVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(statusManager, "statusManager");
        this.f303396a = context;
        this.f303398c = -1;
        this.f303399d = -1;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f303397b = frameLayout;
        i83.h hVar = new i83.h(context, statusManager, kVar);
        this.f303405j = hVar;
        hVar.setDrawingEnable(false);
        frameLayout.addView(hVar);
        frameLayout.setVisibility(8);
    }

    public final void a(Canvas canvas) {
        Bitmap bitmap;
        i83.g multiTalkEditPhotoWrapper;
        u2 u2Var;
        kotlin.jvm.internal.o.g(canvas, "canvas");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        i83.h hVar = this.f303405j;
        float height = (hVar != null ? hVar.getHeight() : 0) - ((hVar == null || (multiTalkEditPhotoWrapper = hVar.getMultiTalkEditPhotoWrapper()) == null || (u2Var = multiTalkEditPhotoWrapper.f268308m) == null) ? 0 : u2Var.getHeight());
        if (hVar != null) {
            i83.g gVar = hVar.f268321o;
            u2 u2Var2 = gVar.f268308m;
            int width = u2Var2 != null ? u2Var2.getWidth() : 0;
            u2 u2Var3 = gVar.f268308m;
            int height2 = u2Var3 != null ? u2Var3.getHeight() : 0;
            if (width <= 0 || height2 <= 0) {
                bitmap = null;
            } else {
                if (hVar.f268323q == null || hVar.f268324r != width || hVar.f268325s != height2) {
                    hVar.f268324r = width;
                    hVar.f268325s = height2;
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(config);
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(height2));
                    arrayList.add(Integer.valueOf(width));
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/editor/MultiTalkScreenEditContainerPlugin", "drawBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                    ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/multitalk/ui/editor/MultiTalkScreenEditContainerPlugin", "drawBitmap", "()Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                    hVar.f268323q = bitmapCreateBitmap;
                }
                Bitmap bitmap2 = hVar.f268323q;
                kotlin.jvm.internal.o.d(bitmap2);
                Canvas canvas2 = new Canvas(bitmap2);
                canvas2.drawPaint(new Paint());
                canvas2.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
                canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                u2 u2Var4 = gVar.f268308m;
                if (u2Var4 != null) {
                    u2Var4.draw(canvas2);
                }
                bitmap = hVar.f268323q;
            }
            if (bitmap != null) {
                Matrix matrix = new Matrix();
                matrix.postTranslate(0.0f, height / 2);
                canvas.drawBitmap(bitmap, matrix, paint);
            }
        }
    }

    public final void b(fn0.b config, di5.a aVar) {
        v65.g gVar;
        kotlin.jvm.internal.o.g(config, "config");
        i83.h hVar = this.f303405j;
        if (hVar != null) {
            hVar.f268317h.f();
            i83.g gVar2 = hVar.f268321o;
            gVar2.getClass();
            if (gVar2.f268313r) {
                Object[] objArr = new Object[1];
                Rect rect = config.f231937o;
                objArr[0] = rect != null ? rect.toShortString() : null;
                m2.o("MicroMsg.MultiTalkEditPhotoContainerPlugin", "config is %s", objArr);
            } else {
                gVar2.a(false, config);
            }
            u2 u2Var = gVar2.f268308m;
            if (u2Var == null || (gVar = (v65.g) u2Var.getBaseBoardView()) == null) {
                return;
            }
            gVar.f379537e.reset();
            gVar.a();
            gVar.invalidate();
            gVar.G = aVar;
            gVar.H = true;
        }
    }

    public final void c(float f16, int i16, int i17, boolean z16, boolean z17) {
        int i18;
        int i19;
        int i26;
        int i27;
        int measuredWidth;
        int i28 = (int) (this.f303398c * f16);
        int i29 = (int) (this.f303399d * f16);
        if (z16) {
            FrameLayout frameLayout = this.f303397b;
            kotlin.jvm.internal.o.d(frameLayout);
            if (i28 <= frameLayout.getMeasuredWidth()) {
                kotlin.jvm.internal.o.d(frameLayout);
                measuredWidth = (frameLayout.getMeasuredWidth() - i28) / 2;
            } else if (i16 > 0) {
                measuredWidth = 0;
            } else {
                int i36 = i16 + i28;
                kotlin.jvm.internal.o.d(frameLayout);
                if (i36 < frameLayout.getMeasuredWidth()) {
                    kotlin.jvm.internal.o.d(frameLayout);
                    measuredWidth = frameLayout.getMeasuredWidth() - i28;
                } else {
                    measuredWidth = i16;
                }
            }
            kotlin.jvm.internal.o.d(frameLayout);
            if (i29 <= frameLayout.getMeasuredHeight()) {
                kotlin.jvm.internal.o.d(frameLayout);
                i17 = (frameLayout.getMeasuredHeight() - i29) / 2;
            } else if (i17 > 0) {
                i19 = 0;
                i18 = measuredWidth;
            } else {
                int i37 = i17 + i29;
                kotlin.jvm.internal.o.d(frameLayout);
                if (i37 < frameLayout.getMeasuredHeight()) {
                    kotlin.jvm.internal.o.d(frameLayout);
                    i17 = frameLayout.getMeasuredHeight() - i29;
                }
            }
            i19 = i17;
            i18 = measuredWidth;
        } else {
            i18 = i16;
            i19 = i17;
        }
        if (z17) {
            p1 p1Var = this.f303400e;
            int i38 = i16 - (p1Var != null ? p1Var.f204357a : 0);
            if (i38 < 0) {
                if (Math.abs(i38) <= this.f303398c / 4 || (i27 = this.f303403h) >= this.f303404i - 1) {
                    r1.d(this.f303401f, this.f303402g, -1, f16, i18, i19);
                    return;
                }
                r1.d(this.f303401f, this.f303402g, i27 + 1, f16, i18, i19);
                di5.l lVar = this.f303406k;
                if (lVar != null) {
                    return;
                }
                return;
            }
            if (Math.abs(i38) <= this.f303398c / 4 || (i26 = this.f303403h) <= 0) {
                r1.d(this.f303401f, this.f303402g, -1, f16, i18, i19);
                return;
            }
            r1.d(this.f303401f, this.f303402g, i26 - 1, f16, i18, i19);
            di5.l lVar2 = this.f303406k;
            if (lVar2 != null) {
            }
        }
    }
}
