package com.tencent.mm.plugin.scanner.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class RectView extends View {

    /* renamed from: d, reason: collision with root package name */
    public Rect f150502d;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f150503e;

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f150504f;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f150505g;

    /* renamed from: h, reason: collision with root package name */
    public Bitmap f150506h;

    /* renamed from: i, reason: collision with root package name */
    public int f150507i;

    /* renamed from: m, reason: collision with root package name */
    public int f150508m;

    /* renamed from: n, reason: collision with root package name */
    public final Paint f150509n;

    /* renamed from: o, reason: collision with root package name */
    public final Paint f150510o;

    public RectView(Context context) {
        super(context);
        this.f150503e = null;
        this.f150504f = null;
        this.f150505g = null;
        this.f150506h = null;
        this.f150507i = 0;
        this.f150508m = 0;
        this.f150509n = new Paint();
        this.f150510o = new Paint();
        a();
    }

    public final void a() {
        Resources resources = getResources();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(R.drawable.ceu));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/scanner/view/RectView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/scanner/view/RectView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        this.f150503e = bitmapDecodeResource;
        Resources resources2 = getResources();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(R.drawable.cev));
        arrayList2.add(resources2);
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/view/RectView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource((Resources) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue());
        ie0.a.e(obj2, bitmapDecodeResource2, "com/tencent/mm/plugin/scanner/view/RectView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        this.f150504f = bitmapDecodeResource2;
        Resources resources3 = getResources();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Integer.valueOf(R.drawable.cew));
        arrayList3.add(resources3);
        Object obj3 = new Object();
        Collections.reverse(arrayList3);
        ie0.a.d(obj3, arrayList3.toArray(), "com/tencent/mm/plugin/scanner/view/RectView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource3 = BitmapFactory.decodeResource((Resources) arrayList3.get(0), ((Integer) arrayList3.get(1)).intValue());
        ie0.a.e(obj3, bitmapDecodeResource3, "com/tencent/mm/plugin/scanner/view/RectView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        this.f150505g = bitmapDecodeResource3;
        Resources resources4 = getResources();
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Integer.valueOf(R.drawable.cex));
        arrayList4.add(resources4);
        Object obj4 = new Object();
        Collections.reverse(arrayList4);
        ie0.a.d(obj4, arrayList4.toArray(), "com/tencent/mm/plugin/scanner/view/RectView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource4 = BitmapFactory.decodeResource((Resources) arrayList4.get(0), ((Integer) arrayList4.get(1)).intValue());
        ie0.a.e(obj4, bitmapDecodeResource4, "com/tencent/mm/plugin/scanner/view/RectView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        this.f150506h = bitmapDecodeResource4;
        this.f150507i = this.f150503e.getWidth();
        this.f150508m = this.f150503e.getHeight();
        this.f150509n.setAntiAlias(true);
        this.f150510o.setAntiAlias(true);
    }

    public Rect getRect() {
        return new Rect(this.f150502d);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.clipRect(this.f150502d, Region.Op.DIFFERENCE);
        canvas.drawRect(this.f150502d, this.f150509n);
        canvas.restore();
        Bitmap bitmap = this.f150503e;
        Rect rect = this.f150502d;
        float f16 = rect.left;
        float f17 = rect.top;
        Paint paint = this.f150510o;
        canvas.drawBitmap(bitmap, f16, f17, paint);
        Bitmap bitmap2 = this.f150504f;
        Rect rect2 = this.f150502d;
        canvas.drawBitmap(bitmap2, rect2.right - this.f150507i, rect2.top, paint);
        Bitmap bitmap3 = this.f150505g;
        Rect rect3 = this.f150502d;
        canvas.drawBitmap(bitmap3, rect3.left, rect3.bottom - this.f150508m, paint);
        Bitmap bitmap4 = this.f150506h;
        Rect rect4 = this.f150502d;
        canvas.drawBitmap(bitmap4, rect4.right - this.f150507i, rect4.bottom - this.f150508m, paint);
    }

    public void setRect(Rect rect) {
        this.f150502d = rect;
    }

    public RectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f150503e = null;
        this.f150504f = null;
        this.f150505g = null;
        this.f150506h = null;
        this.f150507i = 0;
        this.f150508m = 0;
        this.f150509n = new Paint();
        this.f150510o = new Paint();
        a();
    }

    public RectView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f150503e = null;
        this.f150504f = null;
        this.f150505g = null;
        this.f150506h = null;
        this.f150507i = 0;
        this.f150508m = 0;
        this.f150509n = new Paint();
        this.f150510o = new Paint();
        a();
    }
}
