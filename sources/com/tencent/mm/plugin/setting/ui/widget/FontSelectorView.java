package com.tencent.mm.plugin.setting.ui.widget;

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
import com.tencent.mm.plugin.setting.ui.setting.dc;
import com.tencent.mm.ui.lk;
import ie0.a;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import je0.c;
import zp3.b;

/* loaded from: classes6.dex */
public class FontSelectorView extends View {

    /* renamed from: v, reason: collision with root package name */
    public static SoftReference f152281v = null;

    /* renamed from: w, reason: collision with root package name */
    public static int f152282w = 8;

    /* renamed from: d, reason: collision with root package name */
    public final List f152283d;

    /* renamed from: e, reason: collision with root package name */
    public int f152284e;

    /* renamed from: f, reason: collision with root package name */
    public int f152285f;

    /* renamed from: g, reason: collision with root package name */
    public int f152286g;

    /* renamed from: h, reason: collision with root package name */
    public int f152287h;

    /* renamed from: i, reason: collision with root package name */
    public float f152288i;

    /* renamed from: m, reason: collision with root package name */
    public float f152289m;

    /* renamed from: n, reason: collision with root package name */
    public int f152290n;

    /* renamed from: o, reason: collision with root package name */
    public int f152291o;

    /* renamed from: p, reason: collision with root package name */
    public int f152292p;

    /* renamed from: q, reason: collision with root package name */
    public int f152293q;

    /* renamed from: r, reason: collision with root package name */
    public int f152294r;

    /* renamed from: s, reason: collision with root package name */
    public b f152295s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f152296t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f152297u;

    public FontSelectorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f152283d = new ArrayList(8);
        this.f152284e = 0;
        this.f152285f = 0;
        this.f152286g = 0;
        this.f152287h = 0;
        this.f152288i = 0.0f;
        this.f152289m = 0.0f;
        this.f152290n = 0;
        this.f152291o = 0;
        this.f152292p = 0;
        this.f152293q = 0;
        this.f152294r = 0;
        this.f152295s = null;
        this.f152296t = false;
        this.f152297u = false;
    }

    public final void a() {
        SoftReference softReference = f152281v;
        if (softReference == null || softReference.get() == null) {
            Resources resources = getResources();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(R.drawable.f38617c60));
            arrayList.add(resources);
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/widget/FontSelectorView", "checkBitmap", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/setting/ui/widget/FontSelectorView", "checkBitmap", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            f152281v = new SoftReference(bitmapDecodeResource);
        }
    }

    public final int b(float f16) {
        Paint paint = new Paint();
        paint.setTextSize(f16);
        paint.setAntiAlias(true);
        return (int) Math.ceil(paint.getFontMetrics().bottom);
    }

    public int getSliderIndex() {
        return this.f152294r;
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
        int i16 = this.f152284e;
        int i17 = this.f152286g;
        canvas.drawLine(i16, i17, width - i16, i17, paint);
        for (int i18 = 0; i18 < f152282w; i18++) {
            int i19 = this.f152284e;
            int i26 = this.f152287h;
            int i27 = this.f152286g;
            canvas.drawLine((i26 * i18) + i19, i27 - iB, i19 + (i26 * i18), i27 + iB, paint);
        }
        Bitmap bitmap = (Bitmap) f152281v.get();
        if (bitmap == null) {
            a();
        }
        canvas.drawBitmap(bitmap, this.f152291o, this.f152292p, (Paint) null);
        String string = getResources().getString(R.string.inn);
        getResources().getString(R.string.inm);
        getResources().getString(R.string.ino);
        float fE = lk.e(getContext(), R.dimen.f36708ia) * is4.a.y(getContext());
        Paint paint2 = new Paint();
        paint2.setTextSize(fE);
        int iMeasureText = (int) paint2.measureText(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
        int iB2 = b(fE);
        paint2.setColor(getResources().getColor(R.color.a0c));
        paint2.setAntiAlias(true);
        canvas.drawText(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, this.f152284e - (iMeasureText / 2), (this.f152286g - iB2) - (bitmap.getHeight() / 3), paint2);
        float fE2 = lk.e(getContext(), R.dimen.f36708ia);
        is4.a.x(getContext());
        paint2.setTextSize(fE2 * 1.0f);
        canvas.drawText(string, (this.f152284e + (this.f152287h * 1)) - (((int) paint2.measureText(string)) / 2), (this.f152286g - b(r2)) - (bitmap.getHeight() / 3), paint2);
        paint2.setTextSize(lk.e(getContext(), R.dimen.f36708ia) * is4.a.v(getContext()));
        canvas.drawText(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, (this.f152284e + (this.f152287h * (f152282w - 1))) - (((int) paint2.measureText(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS)) / 2), (this.f152286g - b(r1)) - (bitmap.getHeight() / 3), paint2);
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        a();
        List list = this.f152283d;
        ((ArrayList) list).clear();
        setClickable(true);
        this.f152284e = is4.a.b(getContext(), 30);
        this.f152285f = is4.a.b(getContext(), 10);
        int width = getWidth();
        this.f152286g = this.f152285f + (getHeight() / 2);
        f152282w = 8;
        this.f152287h = (width - (this.f152284e * 2)) / (8 - 1);
        Bitmap bitmap = (Bitmap) f152281v.get();
        if (bitmap == null) {
            a();
            bitmap = (Bitmap) f152281v.get();
        }
        for (int i26 = 0; i26 < f152282w; i26++) {
            zp3.c cVar = new zp3.c(null);
            cVar.f446750a = (this.f152284e + (this.f152287h * i26)) - (bitmap.getWidth() / 2);
            cVar.f446751b = this.f152286g - (bitmap.getHeight() / 2);
            cVar.f446752c = this.f152284e + (this.f152287h * i26) + (bitmap.getWidth() / 2);
            cVar.f446753d = this.f152286g + (bitmap.getHeight() / 2);
            ((ArrayList) list).add(cVar);
        }
        int i27 = this.f152294r;
        this.f152290n = i27;
        if (this.f152293q >= 0) {
            this.f152291o = ((zp3.c) ((ArrayList) list).get(i27)).f446750a;
        } else if (this.f152291o <= ((zp3.c) ((ArrayList) list).get(i27)).f446752c - (this.f152287h / 2)) {
            this.f152291o = ((zp3.c) ((ArrayList) list).get(this.f152290n)).f446750a;
        } else {
            this.f152291o = ((zp3.c) ((ArrayList) list).get(this.f152290n)).f446752c;
        }
        this.f152292p = ((zp3.c) ((ArrayList) list).get(this.f152290n)).f446751b;
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        List list = this.f152283d;
        int i16 = 0;
        if (action == 0) {
            this.f152288i = motionEvent.getX();
            this.f152289m = motionEvent.getY();
            zp3.c cVar = (zp3.c) ((ArrayList) list).get(this.f152290n);
            float f16 = this.f152288i;
            if (f16 >= cVar.f446750a && f16 <= cVar.f446752c) {
                float f17 = this.f152289m;
                if (f17 >= cVar.f446751b && f17 <= cVar.f446753d) {
                    i16 = 1;
                }
            }
            if (i16 != 0) {
                this.f152296t = true;
                return true;
            }
            this.f152297u = true;
            return super.onTouchEvent(motionEvent);
        }
        if (action != 1) {
            if (action != 2) {
                return true;
            }
            if (!this.f152296t) {
                return super.onTouchEvent(motionEvent);
            }
            float x16 = motionEvent.getX();
            float y16 = motionEvent.getY();
            this.f152293q = (int) (x16 - this.f152288i);
            this.f152291o = (int) (x16 - this.f152284e);
            this.f152288i = x16;
            this.f152289m = y16;
            ArrayList arrayList = (ArrayList) list;
            zp3.c cVar2 = (zp3.c) arrayList.get(0);
            zp3.c cVar3 = (zp3.c) arrayList.get(f152282w - 1);
            int i17 = this.f152291o;
            int i18 = cVar2.f446750a;
            if (i17 > i18) {
                int i19 = cVar3.f446750a;
                if (i17 < i19) {
                    while (true) {
                        if (i16 >= f152282w) {
                            break;
                        }
                        zp3.c cVar4 = (zp3.c) arrayList.get(i16);
                        int i26 = this.f152291o;
                        if (i26 < cVar4.f446750a - 5 || i26 > cVar4.f446752c + 5) {
                            i16++;
                        } else {
                            this.f152290n = i16;
                            this.f152294r = i16;
                            b bVar = this.f152295s;
                            if (bVar != null) {
                                ((dc) bVar).a(i16);
                            }
                        }
                    }
                } else {
                    this.f152291o = i19;
                }
            } else {
                this.f152291o = i18;
            }
            invalidate();
            return true;
        }
        if (!this.f152296t) {
            if (!this.f152297u) {
                return super.onTouchEvent(motionEvent);
            }
            float x17 = motionEvent.getX();
            float y17 = motionEvent.getY();
            if (Math.abs(x17 - this.f152288i) <= 10.0f && Math.abs(y17 - this.f152289m) <= 10.0f) {
                int i27 = 0;
                while (true) {
                    if (i27 >= f152282w) {
                        break;
                    }
                    int i28 = ((zp3.c) ((ArrayList) list).get(i27)).f446750a;
                    if (x17 < i28 - 5 || x17 > r4.f446752c + 5) {
                        i27++;
                    } else {
                        this.f152290n = i27;
                        this.f152294r = i27;
                        this.f152291o = i28;
                        b bVar2 = this.f152295s;
                        if (bVar2 != null) {
                            ((dc) bVar2).a(i27);
                        }
                    }
                }
            }
            this.f152297u = false;
            invalidate();
            return true;
        }
        int i29 = 0;
        while (true) {
            if (i29 >= f152282w - 1) {
                break;
            }
            ArrayList arrayList2 = (ArrayList) list;
            zp3.c cVar5 = (zp3.c) arrayList2.get(i29);
            int i36 = i29 + 1;
            zp3.c cVar6 = (zp3.c) arrayList2.get(i36);
            int i37 = this.f152291o;
            int i38 = cVar5.f446750a;
            int i39 = this.f152287h / 2;
            if (i37 <= i39 + i38 && i37 >= i38) {
                this.f152290n = i29;
                this.f152291o = i38;
                break;
            }
            int i46 = cVar6.f446750a;
            if (i37 >= i46 - i39 && i37 <= i46) {
                this.f152290n = i36;
                this.f152291o = i46;
                break;
            }
            i29 = i36;
        }
        int i47 = this.f152290n;
        this.f152294r = i47;
        b bVar3 = this.f152295s;
        if (bVar3 != null) {
            ((dc) bVar3).a(i47);
        }
        invalidate();
        this.f152296t = false;
        return true;
    }

    public void setOnChangeListener(b bVar) {
        this.f152295s = bVar;
    }

    public void setSliderIndex(int i16) {
        int iMin = Math.min(7, Math.max(0, i16));
        this.f152294r = iMin;
        b bVar = this.f152295s;
        if (bVar != null) {
            ((dc) bVar).a(iMin);
        }
    }

    public FontSelectorView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f152283d = new ArrayList(8);
        this.f152284e = 0;
        this.f152285f = 0;
        this.f152286g = 0;
        this.f152287h = 0;
        this.f152288i = 0.0f;
        this.f152289m = 0.0f;
        this.f152290n = 0;
        this.f152291o = 0;
        this.f152292p = 0;
        this.f152293q = 0;
        this.f152294r = 0;
        this.f152295s = null;
        this.f152296t = false;
        this.f152297u = false;
    }
}
