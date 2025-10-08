package x65;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import java.util.ArrayList;
import java.util.Collections;
import qq4.n;
import qq4.q;
import vj.k6;

/* loaded from: classes13.dex */
public class e extends c {
    public Bitmap E;
    public Bitmap F;
    public Bitmap G;
    public Bitmap H;
    public Bitmap I;

    /* renamed from: J, reason: collision with root package name */
    public Bitmap f421173J;
    public Bitmap K;
    public Bitmap L;
    public Bitmap M;
    public Bitmap N;
    public Bitmap P;
    public Bitmap Q;
    public Bitmap R;
    public Bitmap S;
    public Rect[] T;
    public Rect[] U;
    public Paint V;
    public boolean W;

    /* renamed from: l1, reason: collision with root package name */
    public boolean f421174l1;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f421175p0;

    /* renamed from: p1, reason: collision with root package name */
    public int f421176p1;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f421177x0;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f421178y0;

    public e(Context context, q qVar) {
        super(context, qVar);
        this.T = new Rect[2];
        this.U = new Rect[4];
        this.f421174l1 = true;
        this.f421176p1 = -1;
    }

    @Override // x65.c
    public void a() throws Resources.NotFoundException {
        super.a();
        if (getCurFeatureType() == k6.MOSAIC) {
            if (this.T == null) {
                this.T = new Rect[2];
            }
            if (this.f421167v == null) {
                this.f421167v = new Rect();
            }
            float measuredWidth = ((((getMeasuredWidth() - getPaddingLeftAndRight()) - this.f421160o.getWidth()) - this.L.getWidth()) - this.I.getWidth()) / 3.0f;
            int width = (int) ((this.K.getWidth() / 2) + measuredWidth);
            int detailHeight = ((getDetailHeight() - this.K.getWidth()) / 2) + (this.K.getWidth() / 2);
            int width2 = this.K.getWidth() * 2;
            int i16 = detailHeight - width2;
            int i17 = detailHeight + width2;
            this.T[0] = new Rect(width - width2, i16, width + width2, i17);
            int width3 = (int) (width + measuredWidth + this.K.getWidth());
            this.T[1] = new Rect(width3 - width2, i16, width3 + width2, i17);
            int measuredWidth2 = (getMeasuredWidth() - (getPaddingLeftAndRight() / 2)) - (this.f421160o.getWidth() / 2);
            this.f421167v.set(measuredWidth2 - this.f421160o.getWidth(), 0, measuredWidth2 + this.f421160o.getWidth(), getDetailHeight());
            return;
        }
        if (getCurFeatureType() == k6.CROP_PHOTO) {
            if (this.U == null) {
                this.U = new Rect[4];
            }
            int dimension = (int) getResources().getDimension(R.dimen.f37075sr);
            float height = (dimension / 2) - (this.N.getHeight() / 2);
            float dimension2 = ((getResources().getDimension(R.dimen.f37230x8) / 2.0f) - (this.S.getHeight() / 2)) + dimension;
            int height2 = (int) (height + (this.S.getHeight() / 2));
            int paddingLeftAndRight = (int) (((getPaddingLeftAndRight() * 1.0f) / 2.0f) + (this.S.getHeight() / 2));
            int height3 = this.S.getHeight();
            int i18 = paddingLeftAndRight - height3;
            int i19 = paddingLeftAndRight + height3;
            this.U[0] = new Rect(i18, height2 - height3, i19, height2 + height3);
            int height4 = (int) (dimension2 + (this.S.getHeight() / 2));
            int i26 = height4 - height3;
            int i27 = height4 + height3;
            this.U[1] = new Rect(i18, i26, i19, i27);
            int measuredWidth3 = (getMeasuredWidth() - (getPaddingLeftAndRight() / 2)) - (this.S.getHeight() / 2);
            this.U[2] = new Rect(measuredWidth3 - height3, i26, measuredWidth3 + height3, i27);
            int measuredWidth4 = getMeasuredWidth() / 2;
            this.U[3] = new Rect(measuredWidth4 - height3, i26, measuredWidth4 + height3, i27);
        }
    }

    @Override // x65.c
    public Bitmap b(k6 k6Var, boolean z16) {
        if (k6Var == k6.CROP_PHOTO) {
            return z16 ? this.H : this.G;
        }
        if (k6Var == k6.MOSAIC) {
            return z16 ? this.E : this.F;
        }
        return null;
    }

    @Override // x65.c
    public void c(Canvas canvas) throws Resources.NotFoundException {
        super.c(canvas);
        if (getCurFeatureType() == k6.MOSAIC) {
            Paint paint = new Paint();
            if (i()) {
                paint.setAlpha(255);
            } else {
                paint.setAlpha(160);
            }
            canvas.drawBitmap((this.f421168w && i()) ? this.f421161p : this.f421160o, (getMeasuredWidth() - (getPaddingLeftAndRight() / 2)) - this.f421160o.getWidth(), (getDetailHeight() - this.f421160o.getHeight()) / 2, paint);
            float measuredWidth = ((((getMeasuredWidth() - getPaddingLeftAndRight()) - this.f421160o.getWidth()) - this.L.getWidth()) - this.I.getWidth()) / 3.0f;
            float detailHeight = ((getDetailHeight() - this.L.getHeight()) * 1.0f) / 2.0f;
            if (this.f421174l1) {
                this.f421176p1 = 0;
                this.f421174l1 = false;
            }
            int i16 = this.f421176p1;
            if (i16 == 0) {
                canvas.drawBitmap(this.f421173J, measuredWidth, detailHeight, (Paint) null);
                canvas.drawBitmap(this.K, measuredWidth + measuredWidth + this.L.getWidth(), detailHeight, (Paint) null);
                return;
            } else if (i16 != 1) {
                canvas.drawBitmap(this.I, measuredWidth, detailHeight, (Paint) null);
                canvas.drawBitmap(this.K, measuredWidth + measuredWidth + this.L.getWidth(), detailHeight, (Paint) null);
                return;
            } else {
                canvas.drawBitmap(this.I, measuredWidth, detailHeight, (Paint) null);
                canvas.drawBitmap(this.L, measuredWidth + measuredWidth + r2.getWidth(), detailHeight, (Paint) null);
                return;
            }
        }
        if (getCurFeatureType() == k6.CROP_PHOTO) {
            int dimension = (int) getResources().getDimension(R.dimen.f37075sr);
            float f16 = dimension;
            canvas.drawLine(0.0f, f16, getMeasuredWidth(), f16, this.f421169x);
            float dimension2 = ((getResources().getDimension(R.dimen.f37230x8) / 2.0f) - (this.S.getHeight() / 2)) + f16;
            float paddingLeftAndRight = (getPaddingLeftAndRight() * 1.0f) / 2.0f;
            float height = (dimension / 2) - (this.N.getHeight() / 2);
            if (this.f421175p0) {
                canvas.drawBitmap(this.N, paddingLeftAndRight, height, (Paint) null);
            } else {
                canvas.drawBitmap(this.M, paddingLeftAndRight, height, (Paint) null);
            }
            if (this.f421177x0) {
                canvas.drawBitmap(this.Q, (getMeasuredWidth() - paddingLeftAndRight) - this.S.getWidth(), dimension2, (Paint) null);
            } else {
                canvas.drawBitmap(this.P, (getMeasuredWidth() - paddingLeftAndRight) - this.S.getWidth(), dimension2, (Paint) null);
            }
            if (this.W) {
                canvas.drawBitmap(this.R, paddingLeftAndRight, dimension2, (Paint) null);
            } else {
                canvas.drawBitmap(this.S, paddingLeftAndRight, dimension2, (Paint) null);
            }
            float dimension3 = getResources().getDimension(R.dimen.f37074sq) * 2.0f;
            float dimension4 = (getResources().getDimension(R.dimen.f37230x8) / 2.0f) + ((getResources().getDimension(R.dimen.f37074sq) - 8.0f) / 2.0f) + f16;
            float measuredWidth2 = getMeasuredWidth() / 2;
            if (this.f421178y0) {
                this.V.setColor(-1);
                this.V.setAlpha(160);
                canvas.drawText(getResources().getString(R.string.blz), measuredWidth2 - (dimension3 / 2.0f), dimension4, this.V);
            } else if (i()) {
                this.V.setColor(-1);
                this.V.setAlpha(255);
                canvas.drawText(getResources().getString(R.string.blz), measuredWidth2 - (dimension3 / 2.0f), dimension4, this.V);
            } else {
                this.V.setColor(-1);
                this.V.setAlpha(100);
                canvas.drawText(getResources().getString(R.string.blz), measuredWidth2 - (dimension3 / 2.0f), dimension4, this.V);
            }
        }
    }

    @Override // x65.c
    public void g() {
        super.g();
        Paint paint = new Paint(1);
        this.V = paint;
        paint.setTextSize(getResources().getDimension(R.dimen.f37074sq));
        Resources resources = getResources();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(R.drawable.cbm));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/view/footer/PhotoFooterView", "initBitmap", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/view/footer/PhotoFooterView", "initBitmap", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        this.I = bitmapDecodeResource;
        Resources resources2 = getResources();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(R.drawable.cbl));
        arrayList2.add(resources2);
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/view/footer/PhotoFooterView", "initBitmap", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource((Resources) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue());
        ie0.a.e(obj2, bitmapDecodeResource2, "com/tencent/mm/view/footer/PhotoFooterView", "initBitmap", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        this.f421173J = bitmapDecodeResource2;
        Resources resources3 = getResources();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Integer.valueOf(R.drawable.cbo));
        arrayList3.add(resources3);
        Object obj3 = new Object();
        Collections.reverse(arrayList3);
        ie0.a.d(obj3, arrayList3.toArray(), "com/tencent/mm/view/footer/PhotoFooterView", "initBitmap", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource3 = BitmapFactory.decodeResource((Resources) arrayList3.get(0), ((Integer) arrayList3.get(1)).intValue());
        ie0.a.e(obj3, bitmapDecodeResource3, "com/tencent/mm/view/footer/PhotoFooterView", "initBitmap", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        this.K = bitmapDecodeResource3;
        Resources resources4 = getResources();
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Integer.valueOf(R.drawable.cbn));
        arrayList4.add(resources4);
        Object obj4 = new Object();
        Collections.reverse(arrayList4);
        ie0.a.d(obj4, arrayList4.toArray(), "com/tencent/mm/view/footer/PhotoFooterView", "initBitmap", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource4 = BitmapFactory.decodeResource((Resources) arrayList4.get(0), ((Integer) arrayList4.get(1)).intValue());
        ie0.a.e(obj4, bitmapDecodeResource4, "com/tencent/mm/view/footer/PhotoFooterView", "initBitmap", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        this.L = bitmapDecodeResource4;
        this.F = x.G0(getResources().getDrawable(R.raw.mosaic_unselected));
        this.E = x.G0(getResources().getDrawable(R.raw.mosaic_selected));
        this.G = x.G0(getResources().getDrawable(R.raw.crop_unselected));
        this.H = x.G0(getResources().getDrawable(R.raw.crop_selected));
        this.M = x.G0(getResources().getDrawable(R.raw.rotation_normal));
        this.N = x.G0(getResources().getDrawable(R.raw.rotation_press));
        this.Q = x.G0(getResources().getDrawable(R.raw.sure_crop_press));
        this.P = x.G0(getResources().getDrawable(R.raw.sure_crop_normal));
        this.R = x.G0(getResources().getDrawable(R.raw.cancel_crop_press));
        this.S = x.G0(getResources().getDrawable(R.raw.cancel_crop_normal));
    }

    @Override // x65.c
    public int getDetailHeight() throws Resources.NotFoundException {
        float dimension;
        int detailHeight = super.getDetailHeight();
        if (detailHeight == 0) {
            if (getCurFeatureType() == k6.MOSAIC) {
                dimension = getResources().getDimension(R.dimen.f37229x7);
            } else if (getCurFeatureType() == k6.CROP_PHOTO) {
                dimension = getResources().getDimension(R.dimen.f37230x8) + getResources().getDimension(R.dimen.f37075sr);
            }
            return (int) dimension;
        }
        return detailHeight;
    }

    @Override // x65.c
    public void h(Canvas canvas) throws Resources.NotFoundException {
        if (this.f421171z) {
            return;
        }
        if (getCurFeatureType() != k6.CROP_PHOTO) {
            super.h(canvas);
        } else {
            c(canvas);
        }
    }

    @Override // x65.c
    public boolean j(int i16) {
        boolean zJ = super.j(i16);
        int iOrdinal = f(i16).ordinal();
        if (iOrdinal == 4 || iOrdinal == 5) {
            return true;
        }
        return zJ;
    }

    @Override // x65.c
    public void k(int i16, int i17) {
        super.k(i16, i17);
        int iOrdinal = f(this.f421162q).ordinal();
        int i18 = 0;
        if (iOrdinal == 4) {
            while (true) {
                Rect[] rectArr = this.T;
                if (i18 >= rectArr.length) {
                    return;
                }
                Rect rect = rectArr[i18];
                if (rect == null) {
                    m2.e("PhotoFooterView", "[onDetailTouchDispatch] detailRect is null! %s", Integer.valueOf(i18));
                }
                if (rect != null && rect.contains(i16, i17)) {
                    this.f421176p1 = i18;
                    return;
                }
                i18++;
            }
        } else {
            if (iOrdinal != 5) {
                return;
            }
            while (true) {
                Rect[] rectArr2 = this.U;
                if (i18 >= rectArr2.length) {
                    return;
                }
                Rect rect2 = rectArr2[i18];
                if (rect2 != null && rect2.contains(i16, i17)) {
                    if (i18 == 0) {
                        this.f421175p0 = true;
                        return;
                    }
                    if (i18 == 1) {
                        this.W = true;
                        return;
                    } else if (i18 == 2) {
                        this.f421177x0 = true;
                        return;
                    } else {
                        if (i18 == 3) {
                            this.f421178y0 = true;
                            return;
                        }
                        return;
                    }
                }
                i18++;
            }
        }
    }

    @Override // x65.c
    public void l(int i16, int i17) {
        super.l(i16, i17);
        int iOrdinal = f(this.f421162q).ordinal();
        int i18 = 0;
        if (iOrdinal == 4) {
            while (true) {
                Rect[] rectArr = this.T;
                if (rectArr == null || i18 >= rectArr.length) {
                    return;
                }
                Rect rect = rectArr[i18];
                if (rect != null && rect.contains(i16, i17) && i18 == this.f421176p1) {
                    n nVar = (n) getPresenter();
                    nVar.getClass();
                    new qq4.a(nVar).b(k6.MOSAIC, i18, null);
                    this.f421163r = this.f421162q;
                    return;
                }
                i18++;
            }
        } else {
            if (iOrdinal != 5) {
                return;
            }
            int i19 = 0;
            while (true) {
                Rect[] rectArr2 = this.U;
                if (rectArr2 == null || i19 >= rectArr2.length) {
                    return;
                }
                Rect rect2 = rectArr2[i19];
                if (rect2 != null && rect2.contains(i16, i17)) {
                    if ((i19 == 0 && this.f421175p0) || ((i19 == 1 && this.W) || ((i19 == 2 && this.f421177x0) || (i19 == 3 && this.f421178y0)))) {
                        n nVar2 = (n) getPresenter();
                        nVar2.getClass();
                        new qq4.a(nVar2).b(k6.CROP_PHOTO, i19, null);
                        this.f421163r = this.f421162q;
                    }
                    this.f421175p0 = false;
                    this.W = false;
                    this.f421177x0 = false;
                    this.f421178y0 = false;
                    return;
                }
                i19++;
            }
        }
    }

    @Override // x65.c, android.view.View
    public void onMeasure(int i16, int i17) throws Resources.NotFoundException {
        if (getCurFeatureType() != k6.CROP_PHOTO) {
            super.onMeasure(i16, i17);
            return;
        }
        int size = (View.MeasureSpec.getSize(i16) - getPaddingLeft()) - getPaddingRight();
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(getDetailHeight(), 1073741824));
        a();
    }
}
