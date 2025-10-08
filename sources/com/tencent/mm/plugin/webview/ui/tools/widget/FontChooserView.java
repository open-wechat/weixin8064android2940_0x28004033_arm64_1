package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.qc;
import com.tencent.mm.ui.lk;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public class FontChooserView extends View {

    /* renamed from: v, reason: collision with root package name */
    public static SoftReference f176858v = null;

    /* renamed from: w, reason: collision with root package name */
    public static int f176859w = 8;

    /* renamed from: d, reason: collision with root package name */
    public final List f176860d;

    /* renamed from: e, reason: collision with root package name */
    public int f176861e;

    /* renamed from: f, reason: collision with root package name */
    public int f176862f;

    /* renamed from: g, reason: collision with root package name */
    public int f176863g;

    /* renamed from: h, reason: collision with root package name */
    public int f176864h;

    /* renamed from: i, reason: collision with root package name */
    public float f176865i;

    /* renamed from: m, reason: collision with root package name */
    public float f176866m;

    /* renamed from: n, reason: collision with root package name */
    public int f176867n;

    /* renamed from: o, reason: collision with root package name */
    public int f176868o;

    /* renamed from: p, reason: collision with root package name */
    public int f176869p;

    /* renamed from: q, reason: collision with root package name */
    public int f176870q;

    /* renamed from: r, reason: collision with root package name */
    public int f176871r;

    /* renamed from: s, reason: collision with root package name */
    public w0 f176872s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f176873t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f176874u;

    public FontChooserView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f176860d = new ArrayList(8);
        this.f176861e = 0;
        this.f176862f = 0;
        this.f176863g = 0;
        this.f176864h = 0;
        this.f176865i = 0.0f;
        this.f176866m = 0.0f;
        this.f176867n = 0;
        this.f176868o = 0;
        this.f176869p = 0;
        this.f176870q = 0;
        this.f176871r = 0;
        this.f176872s = null;
        this.f176873t = false;
        this.f176874u = false;
    }

    public final void a() {
        SoftReference softReference = f176858v;
        if (softReference == null || softReference.get() == null) {
            Resources resources = getResources();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(R.drawable.f38617c60));
            arrayList.add(resources);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/widget/FontChooserView", "checkBitmap", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/webview/ui/tools/widget/FontChooserView", "checkBitmap", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            f176858v = new SoftReference(bitmapDecodeResource);
        }
    }

    public final int b(float f16) {
        Paint paint = new Paint();
        paint.setTextSize(f16);
        paint.setAntiAlias(true);
        return (int) Math.ceil(paint.getFontMetrics().bottom);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws Resources.NotFoundException {
        super.onDraw(canvas);
        if (canvas == null) {
            return;
        }
        a();
        Paint paint = new Paint();
        paint.setARGB(255, 152, 152, 152);
        paint.setStrokeWidth(2.0f);
        int width = getWidth();
        int iB = is4.a.b(getContext(), 5);
        int i16 = this.f176861e;
        int i17 = this.f176863g;
        canvas.drawLine(i16, i17, width - i16, i17, paint);
        for (int i18 = 0; i18 < f176859w; i18++) {
            int i19 = this.f176861e;
            int i26 = this.f176864h;
            int i27 = this.f176863g;
            canvas.drawLine((i26 * i18) + i19, i27 - iB, i19 + (i26 * i18), i27 + iB, paint);
        }
        Bitmap bitmap = (Bitmap) f176858v.get();
        if (bitmap == null) {
            a();
        }
        canvas.drawBitmap(bitmap, this.f176868o, this.f176869p, (Paint) null);
        String string = getResources().getString(R.string.l7f);
        getResources().getString(R.string.l7e);
        getResources().getString(R.string.l7g);
        float fE = lk.e(getContext(), R.dimen.f36708ia) * is4.a.y(getContext());
        Paint paint2 = new Paint();
        paint2.setTextSize(fE);
        int iMeasureText = (int) paint2.measureText(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
        int iB2 = b(fE);
        paint2.setColor(getResources().getColor(R.color.a0c));
        paint2.setAntiAlias(true);
        canvas.drawText(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, this.f176861e - (iMeasureText / 2), (this.f176863g - iB2) - (bitmap.getHeight() / 3), paint2);
        float fE2 = lk.e(getContext(), R.dimen.f36708ia);
        is4.a.x(getContext());
        paint2.setTextSize(fE2 * 1.0f);
        canvas.drawText(string, (this.f176861e + (this.f176864h * 1)) - (((int) paint2.measureText(string)) / 2), (this.f176863g - b(r2)) - (bitmap.getHeight() / 3), paint2);
        paint2.setTextSize(lk.e(getContext(), R.dimen.f36708ia) * is4.a.v(getContext()));
        canvas.drawText(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, (this.f176861e + (this.f176864h * (f176859w - 1))) - (((int) paint2.measureText(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS)) / 2), (this.f176863g - b(r1)) - (bitmap.getHeight() / 3), paint2);
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        a();
        List list = this.f176860d;
        ((ArrayList) list).clear();
        setClickable(true);
        this.f176861e = is4.a.b(getContext(), 30);
        this.f176862f = is4.a.b(getContext(), 10);
        int width = getWidth();
        this.f176863g = this.f176862f + (getHeight() / 2);
        f176859w = 8;
        this.f176864h = (width - (this.f176861e * 2)) / (8 - 1);
        Bitmap bitmap = (Bitmap) f176858v.get();
        if (bitmap == null) {
            a();
            bitmap = (Bitmap) f176858v.get();
        }
        for (int i26 = 0; i26 < f176859w; i26++) {
            x0 x0Var = new x0(null);
            x0Var.f177424a = (this.f176861e + (this.f176864h * i26)) - (bitmap.getWidth() / 2);
            x0Var.f177425b = this.f176863g - (bitmap.getHeight() / 2);
            x0Var.f177426c = this.f176861e + (this.f176864h * i26) + (bitmap.getWidth() / 2);
            x0Var.f177427d = this.f176863g + (bitmap.getHeight() / 2);
            ((ArrayList) list).add(x0Var);
        }
        int i27 = this.f176871r;
        this.f176867n = i27;
        if (this.f176870q >= 0) {
            this.f176868o = ((x0) ((ArrayList) list).get(i27)).f177424a;
        } else if (this.f176868o <= ((x0) ((ArrayList) list).get(i27)).f177426c - (this.f176864h / 2)) {
            this.f176868o = ((x0) ((ArrayList) list).get(this.f176867n)).f177424a;
        } else {
            this.f176868o = ((x0) ((ArrayList) list).get(this.f176867n)).f177426c;
        }
        this.f176869p = ((x0) ((ArrayList) list).get(this.f176867n)).f177425b;
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        List list = this.f176860d;
        int i16 = 0;
        if (action == 0) {
            this.f176865i = motionEvent.getX();
            this.f176866m = motionEvent.getY();
            x0 x0Var = (x0) ((ArrayList) list).get(this.f176867n);
            float f16 = this.f176865i;
            if (f16 >= x0Var.f177424a && f16 <= x0Var.f177426c) {
                float f17 = this.f176866m;
                if (f17 >= x0Var.f177425b && f17 <= x0Var.f177427d) {
                    i16 = 1;
                }
            }
            if (i16 != 0) {
                this.f176873t = true;
                return true;
            }
            this.f176874u = true;
            return super.onTouchEvent(motionEvent);
        }
        if (action != 1) {
            if (action != 2) {
                return true;
            }
            if (!this.f176873t) {
                return super.onTouchEvent(motionEvent);
            }
            float x16 = motionEvent.getX();
            float y16 = motionEvent.getY();
            this.f176870q = (int) (x16 - this.f176865i);
            this.f176868o = (int) (x16 - this.f176861e);
            this.f176865i = x16;
            this.f176866m = y16;
            ArrayList arrayList = (ArrayList) list;
            x0 x0Var2 = (x0) arrayList.get(0);
            x0 x0Var3 = (x0) arrayList.get(f176859w - 1);
            int i17 = this.f176868o;
            int i18 = x0Var2.f177424a;
            if (i17 > i18) {
                int i19 = x0Var3.f177424a;
                if (i17 < i19) {
                    while (true) {
                        if (i16 >= f176859w) {
                            break;
                        }
                        x0 x0Var4 = (x0) arrayList.get(i16);
                        int i26 = this.f176868o;
                        if (i26 < x0Var4.f177424a - 5 || i26 > x0Var4.f177426c + 5) {
                            i16++;
                        } else {
                            this.f176867n = i16;
                            this.f176871r = i16;
                            w0 w0Var = this.f176872s;
                            if (w0Var != null) {
                                ((qc) w0Var).a(i16);
                            }
                        }
                    }
                } else {
                    this.f176868o = i19;
                }
            } else {
                this.f176868o = i18;
            }
            invalidate();
            return true;
        }
        if (!this.f176873t) {
            if (!this.f176874u) {
                return super.onTouchEvent(motionEvent);
            }
            float x17 = motionEvent.getX();
            float y17 = motionEvent.getY();
            if (Math.abs(x17 - this.f176865i) <= 10.0f && Math.abs(y17 - this.f176866m) <= 10.0f) {
                int i27 = 0;
                while (true) {
                    if (i27 >= f176859w) {
                        break;
                    }
                    int i28 = ((x0) ((ArrayList) list).get(i27)).f177424a;
                    if (x17 < i28 - 5 || x17 > r4.f177426c + 5) {
                        i27++;
                    } else {
                        this.f176867n = i27;
                        this.f176871r = i27;
                        this.f176868o = i28;
                        w0 w0Var2 = this.f176872s;
                        if (w0Var2 != null) {
                            ((qc) w0Var2).a(i27);
                        }
                    }
                }
            }
            this.f176874u = false;
            invalidate();
            return true;
        }
        int i29 = 0;
        while (true) {
            if (i29 >= f176859w - 1) {
                break;
            }
            ArrayList arrayList2 = (ArrayList) list;
            x0 x0Var5 = (x0) arrayList2.get(i29);
            int i36 = i29 + 1;
            x0 x0Var6 = (x0) arrayList2.get(i36);
            int i37 = this.f176868o;
            int i38 = x0Var5.f177424a;
            int i39 = this.f176864h / 2;
            if (i37 <= i39 + i38 && i37 >= i38) {
                this.f176867n = i29;
                this.f176868o = i38;
                break;
            }
            int i46 = x0Var6.f177424a;
            if (i37 >= i46 - i39 && i37 <= i46) {
                this.f176867n = i36;
                this.f176868o = i46;
                break;
            }
            i29 = i36;
        }
        int i47 = this.f176867n;
        this.f176871r = i47;
        w0 w0Var3 = this.f176872s;
        if (w0Var3 != null) {
            ((qc) w0Var3).a(i47);
        }
        invalidate();
        this.f176873t = false;
        return true;
    }

    public void setOnChangeListener(w0 w0Var) {
        this.f176872s = w0Var;
    }

    public void setSliderIndex(int i16) {
        this.f176871r = i16;
    }

    public FontChooserView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f176860d = new ArrayList(8);
        this.f176861e = 0;
        this.f176862f = 0;
        this.f176863g = 0;
        this.f176864h = 0;
        this.f176865i = 0.0f;
        this.f176866m = 0.0f;
        this.f176867n = 0;
        this.f176868o = 0;
        this.f176869p = 0;
        this.f176870q = 0;
        this.f176871r = 0;
        this.f176872s = null;
        this.f176873t = false;
        this.f176874u = false;
    }
}
