package com.tencent.mm.ui.widget.happybubble;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import hh0.a;
import l55.c;
import l55.e;
import l55.f;
import l55.g;

/* loaded from: classes12.dex */
public class BubbleLayout extends FrameLayout {
    public int A;
    public g B;
    public final Region C;

    /* renamed from: d */
    public final Paint f198679d;

    /* renamed from: e */
    public final Paint f198680e;

    /* renamed from: f */
    public final Path f198681f;

    /* renamed from: g */
    public final Path f198682g;

    /* renamed from: h */
    public f f198683h;

    /* renamed from: i */
    public int f198684i;

    /* renamed from: m */
    public int f198685m;

    /* renamed from: n */
    public int f198686n;

    /* renamed from: o */
    public int f198687o;

    /* renamed from: p */
    public int f198688p;

    /* renamed from: q */
    public int f198689q;

    /* renamed from: r */
    public int f198690r;

    /* renamed from: s */
    public int f198691s;

    /* renamed from: t */
    public int f198692t;

    /* renamed from: u */
    public int f198693u;

    /* renamed from: v */
    public int f198694v;

    /* renamed from: w */
    public int f198695w;

    /* renamed from: x */
    public int f198696x;

    /* renamed from: y */
    public int f198697y;

    /* renamed from: z */
    public int f198698z;

    public BubbleLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a() {
        Paint paint = this.f198679d;
        paint.setPathEffect(new CornerPathEffect(this.f198698z));
        paint.setShadowLayer(this.f198695w, this.f198696x, this.f198697y, this.f198694v);
        int i16 = this.f198684i;
        f fVar = this.f198683h;
        this.f198687o = (fVar == f.LEFT ? this.f198693u : 0) + i16;
        this.f198688p = (fVar == f.TOP ? this.f198693u : 0) + i16;
        this.f198689q = (this.f198685m - i16) - (fVar == f.RIGHT ? this.f198693u : 0);
        this.f198690r = (this.f198686n - i16) - (fVar == f.BOTTOM ? this.f198693u : 0);
        paint.setColor(this.A);
        this.f198680e.setColor(this.A);
        Path path = this.f198681f;
        path.reset();
        Path path2 = this.f198682g;
        path2.reset();
        int i17 = this.f198691s;
        int i18 = this.f198693u;
        int i19 = i17 + i18;
        int i26 = this.f198690r;
        int i27 = i19 > i26 ? i26 - this.f198692t : i17;
        int i28 = this.f198684i;
        if (i27 <= i28) {
            i27 = i28;
        }
        int i29 = i18 + i17;
        int i36 = this.f198689q;
        if (i29 > i36) {
            i17 = i36 - this.f198692t;
        }
        if (i17 > i28) {
            i28 = i17;
        }
        int iOrdinal = this.f198683h.ordinal();
        if (iOrdinal == 0) {
            float f16 = i27;
            path.moveTo(this.f198687o, f16);
            path2.moveTo(this.f198687o, f16);
            path2.rLineTo(-this.f198693u, this.f198692t / 2);
            path2.rLineTo(this.f198693u, this.f198692t / 2);
            path2.lineTo(this.f198687o, f16);
            path.lineTo(this.f198687o, this.f198690r);
            path.lineTo(this.f198689q, this.f198690r);
            path.lineTo(this.f198689q, this.f198688p);
            path.lineTo(this.f198687o, this.f198688p);
        } else if (iOrdinal == 1) {
            float f17 = i28;
            path.moveTo(f17, this.f198688p);
            path2.moveTo(f17, this.f198688p);
            path2.rLineTo(this.f198692t / 2, -this.f198693u);
            path2.rLineTo(this.f198692t / 2, this.f198693u);
            path2.lineTo(f17, this.f198688p);
            path.lineTo(this.f198689q, this.f198688p);
            path.lineTo(this.f198689q, this.f198690r);
            path.lineTo(this.f198687o, this.f198690r);
            path.lineTo(this.f198687o, this.f198688p);
        } else if (iOrdinal == 2) {
            float f18 = i27;
            path.moveTo(this.f198689q, f18);
            path2.moveTo(this.f198689q, f18);
            path2.rLineTo(this.f198693u, this.f198692t / 2);
            path2.rLineTo(-this.f198693u, this.f198692t / 2);
            path2.lineTo(this.f198689q, f18);
            path.lineTo(this.f198689q, this.f198690r);
            path.lineTo(this.f198687o, this.f198690r);
            path.lineTo(this.f198687o, this.f198688p);
            path.lineTo(this.f198689q, this.f198688p);
        } else if (iOrdinal == 3) {
            float f19 = i28;
            path.moveTo(f19, this.f198690r);
            path2.moveTo(f19, this.f198690r);
            path2.rLineTo(this.f198692t / 2, this.f198693u);
            path2.rLineTo(this.f198692t / 2, -this.f198693u);
            path2.lineTo(f19, this.f198690r);
            path.lineTo(this.f198689q, this.f198690r);
            path.lineTo(this.f198689q, this.f198688p);
            path.lineTo(this.f198687o, this.f198688p);
            path.lineTo(this.f198687o, this.f198690r);
        }
        path.close();
        path2.close();
    }

    public void b() {
        int i16 = this.f198684i * 2;
        int iOrdinal = this.f198683h.ordinal();
        if (iOrdinal == 0) {
            setPadding(this.f198693u + i16, i16, i16, i16);
            return;
        }
        if (iOrdinal == 1) {
            setPadding(i16, this.f198693u + i16, i16, i16);
        } else if (iOrdinal == 2) {
            setPadding(i16, i16, this.f198693u + i16, i16);
        } else {
            if (iOrdinal != 3) {
                return;
            }
            setPadding(i16, i16, i16, this.f198693u + i16);
        }
    }

    public int getBubbleColor() {
        return this.A;
    }

    public int getBubblePadding() {
        return this.f198684i;
    }

    public int getBubbleRadius() {
        return this.f198698z;
    }

    public f getLook() {
        return this.f198683h;
    }

    public int getLookLength() {
        return this.f198693u;
    }

    public int getLookPosition() {
        return this.f198691s;
    }

    public int getLookWidth() {
        return this.f198692t;
    }

    public Paint getPaint() {
        return this.f198679d;
    }

    public Path getPath() {
        return this.f198681f;
    }

    public int getShadowColor() {
        return this.f198694v;
    }

    public int getShadowRadius() {
        return this.f198695w;
    }

    public int getShadowX() {
        return this.f198696x;
    }

    public int getShadowY() {
        return this.f198697y;
    }

    @Override // android.view.View
    public void invalidate() {
        a();
        super.invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.f198679d;
        paint.setPathEffect(new CornerPathEffect(this.f198698z));
        canvas.drawPath(this.f198681f, paint);
        paint.setPathEffect(null);
        canvas.drawPath(this.f198682g, this.f198680e);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f198691s = bundle.getInt("mLookPosition");
        this.f198692t = bundle.getInt("mLookWidth");
        this.f198693u = bundle.getInt("mLookLength");
        this.f198694v = bundle.getInt("mShadowColor");
        this.f198695w = bundle.getInt("mShadowRadius");
        this.f198696x = bundle.getInt("mShadowX");
        this.f198697y = bundle.getInt("mShadowY");
        this.f198698z = bundle.getInt("mBubbleRadius");
        this.f198685m = bundle.getInt("mWidth");
        this.f198686n = bundle.getInt("mHeight");
        this.f198687o = bundle.getInt("mLeft");
        this.f198688p = bundle.getInt("mTop");
        this.f198689q = bundle.getInt("mRight");
        this.f198690r = bundle.getInt("mBottom");
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mLookPosition", this.f198691s);
        bundle.putInt("mLookWidth", this.f198692t);
        bundle.putInt("mLookLength", this.f198693u);
        bundle.putInt("mShadowColor", this.f198694v);
        bundle.putInt("mShadowRadius", this.f198695w);
        bundle.putInt("mShadowX", this.f198696x);
        bundle.putInt("mShadowY", this.f198697y);
        bundle.putInt("mBubbleRadius", this.f198698z);
        bundle.putInt("mWidth", this.f198685m);
        bundle.putInt("mHeight", this.f198686n);
        bundle.putInt("mLeft", this.f198687o);
        bundle.putInt("mTop", this.f198688p);
        bundle.putInt("mRight", this.f198689q);
        bundle.putInt("mBottom", this.f198690r);
        return bundle;
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        this.f198685m = i16;
        this.f198686n = i17;
        a();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        g gVar;
        if (motionEvent.getAction() == 0) {
            RectF rectF = new RectF();
            Path path = this.f198681f;
            path.computeBounds(rectF, true);
            Region region = this.C;
            region.setPath(path, new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom));
            if (!region.contains((int) motionEvent.getX(), (int) motionEvent.getY()) && (gVar = this.B) != null) {
                e eVar = ((c) gVar).f296072a;
                if (eVar.f296085n) {
                    eVar.dismiss();
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void postInvalidate() {
        a();
        super.postInvalidate();
    }

    public void setBubbleColor(int i16) {
        this.A = i16;
    }

    public void setBubblePadding(int i16) {
        this.f198684i = i16;
    }

    public void setBubbleRadius(int i16) {
        this.f198698z = i16;
    }

    public void setLook(f fVar) {
        this.f198683h = fVar;
        b();
    }

    public void setLookLength(int i16) {
        this.f198693u = i16;
        b();
    }

    public void setLookPosition(int i16) {
        this.f198691s = i16;
    }

    public void setLookWidth(int i16) {
        this.f198692t = i16;
    }

    public void setOnClickEdgeListener(g gVar) {
        this.B = gVar;
    }

    public void setShadowColor(int i16) {
        this.f198694v = i16;
    }

    public void setShadowRadius(int i16) {
        this.f198695w = i16;
    }

    public void setShadowX(int i16) {
        this.f198696x = i16;
    }

    public void setShadowY(int i16) {
        this.f198697y = i16;
    }

    public BubbleLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.C = new Region();
        setLayerType(1, null);
        setWillNotDraw(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f261574d, i16, 0);
        int i17 = typedArrayObtainStyledAttributes.getInt(3, 4);
        f fVar = f.BOTTOM;
        if (i17 == 1) {
            fVar = f.LEFT;
        } else if (i17 == 2) {
            fVar = f.TOP;
        } else if (i17 == 3) {
            fVar = f.RIGHT;
        }
        this.f198683h = fVar;
        this.f198691s = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
        this.f198692t = typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, is4.a.a(getContext(), 17.0f));
        this.f198693u = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, is4.a.a(getContext(), 17.0f));
        this.f198695w = typedArrayObtainStyledAttributes.getDimensionPixelOffset(8, is4.a.a(getContext(), 3.3f));
        this.f198696x = typedArrayObtainStyledAttributes.getDimensionPixelOffset(9, is4.a.a(getContext(), 1.0f));
        this.f198697y = typedArrayObtainStyledAttributes.getDimensionPixelOffset(10, is4.a.a(getContext(), 1.0f));
        this.f198698z = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, is4.a.a(getContext(), 7.0f));
        this.f198684i = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, is4.a.a(getContext(), 8.0f));
        this.f198694v = typedArrayObtainStyledAttributes.getColor(7, -7829368);
        this.A = typedArrayObtainStyledAttributes.getColor(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint(5);
        this.f198679d = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(5);
        this.f198680e = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f198681f = new Path();
        this.f198682g = new Path();
        b();
    }
}
