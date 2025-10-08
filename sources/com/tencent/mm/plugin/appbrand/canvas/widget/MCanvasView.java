package com.tencent.mm.plugin.appbrand.canvas.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import e21.a;
import e21.b;
import e21.d;
import g4.a1;
import g4.o1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.WeakHashMap;
import je0.c;
import org.json.JSONArray;
import w11.g;
import w11.i;
import w11.l;

/* loaded from: classes8.dex */
public class MCanvasView extends View implements b {

    /* renamed from: d, reason: collision with root package name */
    public final g f72748d;

    /* renamed from: e, reason: collision with root package name */
    public final Set f72749e;

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f72750f;

    public MCanvasView(Context context) {
        super(context);
        this.f72748d = new g(this);
        this.f72749e = new LinkedHashSet();
        hashCode();
    }

    @Override // e21.b
    public void a(JSONArray jSONArray, a aVar) {
        this.f72748d.a(jSONArray, aVar);
    }

    @Override // android.view.View
    public void addOnAttachStateChangeListener(View.OnAttachStateChangeListener onAttachStateChangeListener) {
        Set set = this.f72749e;
        if (set.contains(onAttachStateChangeListener)) {
            return;
        }
        set.add(onAttachStateChangeListener);
        super.addOnAttachStateChangeListener(onAttachStateChangeListener);
    }

    @Override // e21.b
    public void b() {
        WeakHashMap weakHashMap = o1.f235921a;
        if (a1.c(this)) {
            postInvalidate();
        } else {
            post(new d(this));
        }
    }

    @Override // e21.b
    public void c(Runnable runnable) {
        post(runnable);
    }

    @Override // e21.b
    public boolean d(Canvas canvas) {
        return this.f72748d.d(canvas);
    }

    @Override // e21.b
    public void e(JSONArray jSONArray, a aVar) {
        this.f72748d.e(jSONArray, aVar);
    }

    public final void f() {
        Bitmap bitmap = this.f72750f;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        m2.j("MicroMsg.MCanvasView", "bitmap recycle %s %s", Integer.valueOf(hashCode()), this.f72750f);
        this.f72750f.recycle();
    }

    public i getDrawContext() {
        return this.f72748d.f388301g;
    }

    public String getSessionId() {
        return this.f72748d.f388304m;
    }

    public String getTraceId() {
        return this.f72748d.f388310s;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            return;
        }
        Bitmap bitmap = this.f72750f;
        if (bitmap == null || bitmap.isRecycled() || this.f72750f.getWidth() != measuredWidth || this.f72750f.getHeight() != measuredHeight) {
            f();
            try {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                ArrayList arrayList = new ArrayList();
                arrayList.add(config);
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(Integer.valueOf(measuredHeight));
                arrayList.add(Integer.valueOf(measuredWidth));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/canvas/widget/MCanvasView", "onDraw", "(Landroid/graphics/Canvas;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/appbrand/canvas/widget/MCanvasView", "onDraw", "(Landroid/graphics/Canvas;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                this.f72750f = bitmapCreateBitmap;
                hashCode();
            } catch (OutOfMemoryError unused) {
                m2.e("MicroMsg.MCanvasView", "onDraw oom w:%d h:%d", Integer.valueOf(measuredWidth), Integer.valueOf(measuredHeight));
                this.f72750f = null;
            }
        }
        Bitmap bitmap2 = this.f72750f;
        if (bitmap2 == null) {
            return;
        }
        bitmap2.eraseColor(0);
        l lVar = new l(this.f72750f);
        d(lVar);
        try {
            try {
                canvas.drawBitmap(lVar.f388321a, 0.0f, 0.0f, (Paint) null);
            } catch (Exception e16) {
                e = e16;
                m2.n("MicroMsg.MCanvasView", e, "", new Object[0]);
                d(canvas);
            }
        } catch (Exception e17) {
            e = e17;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        f();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            return;
        }
        try {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(measuredHeight));
            arrayList.add(Integer.valueOf(measuredWidth));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/canvas/widget/MCanvasView", "onSizeChanged", "(IIII)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/appbrand/canvas/widget/MCanvasView", "onSizeChanged", "(IIII)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            this.f72750f = bitmapCreateBitmap;
            hashCode();
        } catch (OutOfMemoryError unused) {
            m2.e("MicroMsg.MCanvasView", "onSizeChanged oom w:%d h:%d", Integer.valueOf(i16), Integer.valueOf(i17));
            this.f72750f = null;
        }
    }

    @Override // android.view.View
    public void removeOnAttachStateChangeListener(View.OnAttachStateChangeListener onAttachStateChangeListener) {
        this.f72749e.remove(onAttachStateChangeListener);
        super.removeOnAttachStateChangeListener(onAttachStateChangeListener);
    }

    public void setDrawActionReportable(d21.a aVar) {
        this.f72748d.getClass();
    }

    public void setSessionId(String str) {
        this.f72748d.f388304m = str;
    }

    public void setStartTime(long j16) {
        g gVar = this.f72748d;
        gVar.getClass();
        gVar.f388308q = j16;
    }

    public void setTraceId(String str) {
        this.f72748d.f388310s = str;
    }

    public MCanvasView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f72748d = new g(this);
        this.f72749e = new LinkedHashSet();
        hashCode();
    }

    public MCanvasView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f72748d = new g(this);
        this.f72749e = new LinkedHashSet();
        hashCode();
    }
}
