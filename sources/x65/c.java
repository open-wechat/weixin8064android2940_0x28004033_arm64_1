package x65;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x;
import java.util.ArrayList;
import java.util.Collections;
import qq4.n;
import qq4.q;
import vj.k6;

/* loaded from: classes13.dex */
public abstract class c extends View {
    public static final int[] D = {-1, -16777216, -707825, -17592, -16535286, -15172610, -7054596, -449092};
    public int A;
    public int B;
    public boolean C;

    /* renamed from: d, reason: collision with root package name */
    public final float f421152d;

    /* renamed from: e, reason: collision with root package name */
    public final q f421153e;

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f421154f;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f421155g;

    /* renamed from: h, reason: collision with root package name */
    public Bitmap f421156h;

    /* renamed from: i, reason: collision with root package name */
    public Bitmap f421157i;

    /* renamed from: m, reason: collision with root package name */
    public Bitmap f421158m;

    /* renamed from: n, reason: collision with root package name */
    public Bitmap f421159n;

    /* renamed from: o, reason: collision with root package name */
    public Bitmap f421160o;

    /* renamed from: p, reason: collision with root package name */
    public Bitmap f421161p;

    /* renamed from: q, reason: collision with root package name */
    public int f421162q;

    /* renamed from: r, reason: collision with root package name */
    public int f421163r;

    /* renamed from: s, reason: collision with root package name */
    public int f421164s;

    /* renamed from: t, reason: collision with root package name */
    public Rect[] f421165t;

    /* renamed from: u, reason: collision with root package name */
    public Rect[] f421166u;

    /* renamed from: v, reason: collision with root package name */
    public Rect f421167v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f421168w;

    /* renamed from: x, reason: collision with root package name */
    public Paint f421169x;

    /* renamed from: y, reason: collision with root package name */
    public Paint f421170y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f421171z;

    public c(Context context, q qVar) {
        super(context);
        this.f421152d = getResources().getDimension(R.dimen.f37227x5);
        this.f421162q = -1;
        this.f421163r = -1;
        this.f421164s = -1;
        this.f421171z = false;
        this.A = -1;
        this.B = -1;
        this.C = true;
        setId(R.id.afb);
        this.f421153e = qVar;
        g();
    }

    public void a() throws Resources.NotFoundException {
        if (this.f421165t == null) {
            this.f421165t = new Rect[getFeatureCount()];
        }
        int iconWidth = (int) (this.f421152d + (getIconWidth() / 2.0f));
        int iconWidth2 = (int) getIconWidth();
        for (int i16 = 0; i16 < getFeatureCount(); i16++) {
            this.f421165t[i16] = new Rect(iconWidth - iconWidth2, getDetailHeight(), iconWidth + iconWidth2, getDetailHeight() + getMeasuredHeight());
            iconWidth = (int) (iconWidth + getWidthSpacing() + getIconWidth());
        }
        if (f(this.f421162q) == k6.DOODLE) {
            if (this.f421166u == null) {
                this.f421166u = new Rect[8];
            }
            if (this.f421167v == null) {
                this.f421167v = new Rect();
            }
            float dimension = getResources().getDimension(R.dimen.f37129u9);
            float f16 = dimension * 2.0f;
            float f17 = 8;
            float measuredWidth = (((getMeasuredWidth() - getPaddingLeftAndRight()) - this.f421160o.getWidth()) - (f16 * f17)) / f17;
            int i17 = (int) f16;
            int paddingLeftAndRight = (int) ((getPaddingLeftAndRight() / 2) + dimension + 5.0f);
            int detailHeight = (int) (((getDetailHeight() - f16) / 2.0f) + dimension);
            for (int i18 = 0; i18 < 8; i18++) {
                this.f421166u[i18] = new Rect(paddingLeftAndRight - i17, detailHeight - i17, paddingLeftAndRight + i17, detailHeight + i17);
                paddingLeftAndRight = (int) (paddingLeftAndRight + measuredWidth + f16);
            }
            int measuredWidth2 = (getMeasuredWidth() - (getPaddingLeftAndRight() / 2)) - (this.f421160o.getWidth() / 2);
            this.f421167v.set(measuredWidth2 - this.f421160o.getWidth(), 0, measuredWidth2 + this.f421160o.getWidth(), getDetailHeight());
        }
    }

    public abstract Bitmap b(k6 k6Var, boolean z16);

    public void c(Canvas canvas) throws Resources.NotFoundException {
        float fB;
        if (f(this.f421162q) == k6.DOODLE) {
            float dimension = getResources().getDimension(R.dimen.f37129u9);
            float f16 = dimension * 2.0f;
            float f17 = 8;
            float measuredWidth = (((getMeasuredWidth() - getPaddingLeftAndRight()) - this.f421160o.getWidth()) - (f16 * f17)) / f17;
            float paddingLeftAndRight = (getPaddingLeftAndRight() / 2) + dimension + w55.g.b(1.5f);
            float detailHeight = ((getDetailHeight() - f16) / 2.0f) + dimension;
            int i16 = 0;
            while (i16 < 8) {
                if (this.B == i16) {
                    fB = w55.g.b(2.0f);
                    this.C = false;
                } else {
                    fB = (this.C && i16 == 2) ? w55.g.b(2.0f) : 0.0f;
                }
                this.f421170y.setColor(-1);
                canvas.drawCircle(paddingLeftAndRight, detailHeight, w55.g.b(1.5f) + dimension + fB, this.f421170y);
                this.f421170y.setColor(D[i16]);
                canvas.drawCircle(paddingLeftAndRight, detailHeight, fB + dimension, this.f421170y);
                paddingLeftAndRight += measuredWidth + f16;
                i16++;
            }
            Paint paint = new Paint();
            if (i()) {
                paint.setAlpha(255);
            } else {
                paint.setAlpha(160);
            }
            canvas.drawBitmap((this.f421168w && i()) ? this.f421161p : this.f421160o, (getMeasuredWidth() - (getPaddingLeftAndRight() / 2)) - this.f421160o.getWidth(), (getDetailHeight() - this.f421160o.getHeight()) / 2, paint);
        }
    }

    public Bitmap d(k6 k6Var, boolean z16) {
        int iOrdinal = k6Var.ordinal();
        Bitmap bitmap = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? null : z16 ? this.f421159n : this.f421158m : z16 ? this.f421157i : this.f421156h : z16 ? this.f421155g : this.f421154f;
        return bitmap == null ? b(k6Var, z16) : bitmap;
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int x16 = (int) motionEvent.getX();
        int y16 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            int i16 = 0;
            while (true) {
                if (i16 >= getFeatureCount()) {
                    break;
                }
                if (this.f421165t[i16].contains(x16, y16)) {
                    this.A = i16;
                    postInvalidate();
                    break;
                }
                if (getDetailHeight() > 0) {
                    Rect rect = this.f421167v;
                    if (rect == null || !rect.contains(x16, y16)) {
                        k(x16, y16);
                    } else {
                        this.f421168w = true;
                        postInvalidate();
                    }
                }
                i16++;
            }
        } else if (action == 1 || action == 3) {
            int i17 = 0;
            while (true) {
                if (i17 >= getFeatureCount()) {
                    break;
                }
                if (this.f421165t[i17].contains(x16, y16) && this.A == i17) {
                    if (j(i17)) {
                        int i18 = this.A;
                        if (i18 != this.f421162q) {
                            this.f421162q = i18;
                        } else {
                            this.f421162q = -1;
                        }
                    }
                    if (!this.f421171z) {
                        this.f421164s = this.f421163r;
                        if (j(i17)) {
                            this.f421163r = this.f421162q;
                            n nVar = (n) getPresenter();
                            nVar.getClass();
                            new qq4.a(nVar).a(f(this.f421162q));
                        } else {
                            this.f421163r = i17;
                            n nVar2 = (n) getPresenter();
                            nVar2.getClass();
                            new qq4.a(nVar2).a(f(i17));
                        }
                    }
                }
                i17++;
            }
            if (getDetailHeight() > 0) {
                Rect rect2 = this.f421167v;
                if (rect2 != null && rect2.contains(x16, y16) && this.f421168w) {
                    n nVar3 = (n) getPresenter();
                    nVar3.getClass();
                    new qq4.a(nVar3).b(f(this.f421162q), -1, null);
                } else {
                    l(x16, y16);
                }
            }
            this.f421168w = false;
            this.A = -1;
            requestLayout();
            postInvalidate();
        }
        return true;
    }

    public int e(int i16) {
        if (i16 < 0 || i16 >= 8) {
            return -65536;
        }
        return D[i16];
    }

    public k6 f(int i16) {
        return (i16 < 0 || i16 >= getFeatureCount()) ? k6.DEFAULT : ((n) getPresenter()).f339129a.getFeatures()[i16];
    }

    public void g() {
        new Paint(1).setColor(-16711936);
        Paint paint = new Paint(1);
        this.f421169x = paint;
        paint.setColor(getResources().getColor(R.color.f35730k7));
        this.f421169x.setStrokeWidth(0.6f);
        Paint paint2 = new Paint(1);
        this.f421170y = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f421170y.setStrokeCap(Paint.Cap.ROUND);
        this.f421161p = x.G0(getResources().getDrawable(R.raw.undo_press));
        this.f421160o = x.G0(getResources().getDrawable(R.raw.undo_normal));
        this.f421154f = x.G0(getResources().getDrawable(R.raw.doodle_unselected));
        this.f421155g = x.G0(getResources().getDrawable(R.raw.doodle_selected));
        this.f421156h = x.G0(getResources().getDrawable(R.raw.text_unselected));
        this.f421157i = x.G0(getResources().getDrawable(R.raw.text_selected));
        Resources resources = getResources();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(R.drawable.emoji_unselected));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/view/footer/BaseFooterView", "initBitmap", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/view/footer/BaseFooterView", "initBitmap", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        this.f421158m = bitmapDecodeResource;
        Resources resources2 = getResources();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(R.drawable.emoji_selected));
        arrayList2.add(resources2);
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/view/footer/BaseFooterView", "initBitmap", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource((Resources) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue());
        ie0.a.e(obj2, bitmapDecodeResource2, "com/tencent/mm/view/footer/BaseFooterView", "initBitmap", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        this.f421159n = bitmapDecodeResource2;
    }

    public k6 getCurFeatureType() {
        return f(this.f421163r);
    }

    public int getDetailHeight() {
        if (f(this.f421162q) == k6.DOODLE) {
            return (int) getResources().getDimension(R.dimen.f37229x7);
        }
        return 0;
    }

    public int getFeatureCount() {
        return ((n) getPresenter()).f339129a.getFeatures().length;
    }

    public float getHeightSpacing() {
        return ((getMeasuredHeight() - getDetailHeight()) - getIconWidth()) / 2.0f;
    }

    public float getIconWidth() {
        if (d(k6.DOODLE, false) == null) {
            return 0.0f;
        }
        return r0.getWidth();
    }

    public int getPaddingLeftAndRight() {
        return (int) (this.f421152d * 2.0f);
    }

    public q getPresenter() {
        return this.f421153e;
    }

    public float getWidthSpacing() {
        return ((getMeasuredWidth() - (getFeatureCount() * getIconWidth())) - getPaddingLeftAndRight()) / (getFeatureCount() - 1);
    }

    public void h(Canvas canvas) throws Resources.NotFoundException {
        if (getDetailHeight() > 0) {
            canvas.drawLine(0.0f, getDetailHeight(), getMeasuredWidth(), getDetailHeight(), this.f421169x);
            c(canvas);
        }
        float heightSpacing = getHeightSpacing() + getDetailHeight();
        float widthSpacing = this.f421152d;
        int i16 = 0;
        while (i16 < getFeatureCount()) {
            Bitmap bitmapD = d(((n) getPresenter()).f339129a.getFeatures()[i16], this.A == i16 || i16 == this.f421162q);
            if (bitmapD != null) {
                canvas.drawBitmap(bitmapD, widthSpacing, heightSpacing, (Paint) null);
            }
            widthSpacing += getWidthSpacing() + getIconWidth();
            i16++;
        }
    }

    public boolean i() {
        gk.b bVarD = ((n) getPresenter()).d(getCurFeatureType());
        if (bVarD == null) {
            return false;
        }
        return bVarD.n();
    }

    public boolean j(int i16) {
        int iOrdinal = f(i16).ordinal();
        if (iOrdinal == 1) {
            return true;
        }
        if (iOrdinal == 2 || iOrdinal != 3) {
        }
        return false;
    }

    public void k(int i16, int i17) {
        if (f(this.f421162q).ordinal() != 1 || this.f421166u == null) {
            return;
        }
        int i18 = 0;
        while (true) {
            Rect[] rectArr = this.f421166u;
            if (i18 >= rectArr.length) {
                return;
            }
            if (rectArr[i18].contains(i16, i17)) {
                this.B = i18;
                this.C = false;
                return;
            }
            i18++;
        }
    }

    public void l(int i16, int i17) {
        if (f(this.f421162q).ordinal() != 1) {
            return;
        }
        int i18 = 0;
        while (true) {
            Rect[] rectArr = this.f421166u;
            if (rectArr == null || i18 >= rectArr.length) {
                return;
            }
            if (rectArr[i18].contains(i16, i17) && i18 == this.B) {
                n nVar = (n) getPresenter();
                nVar.getClass();
                new qq4.a(nVar).b(k6.DOODLE, i18, null);
                return;
            }
            i18++;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws Resources.NotFoundException {
        super.onDraw(canvas);
        canvas.drawColor(0);
        h(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) throws Resources.NotFoundException {
        int size = (View.MeasureSpec.getSize(i16) - getPaddingLeft()) - getPaddingRight();
        int dimension = (int) getResources().getDimension(R.dimen.f37230x8);
        if (getDetailHeight() > 0) {
            dimension += getDetailHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(dimension, 1073741824));
        a();
    }

    public void setCurFeatureType(k6 k6Var) {
        int i16 = 0;
        while (true) {
            if (i16 >= getFeatureCount()) {
                i16 = -1;
                break;
            } else if (((n) getPresenter()).f339129a.getFeatures()[i16] == k6Var) {
                break;
            } else {
                i16++;
            }
        }
        if (j(i16)) {
            this.f421162q = i16;
        } else {
            this.f421162q = -1;
        }
        this.f421163r = i16;
        requestLayout();
        invalidate();
    }

    public void setFooterVisible(boolean z16) throws Resources.NotFoundException {
        if (z16) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.f34568k);
            animationLoadAnimation.setAnimationListener(new a(this));
            startAnimation(animationLoadAnimation);
        } else {
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), R.anim.f34569l);
            animationLoadAnimation2.setAnimationListener(new b(this));
            startAnimation(animationLoadAnimation2);
        }
    }

    public void setHideFooter(boolean z16) {
        this.f421171z = z16;
    }
}
