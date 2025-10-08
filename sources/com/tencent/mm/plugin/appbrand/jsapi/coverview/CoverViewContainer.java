package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.tencent.mm.plugin.appbrand.jsapi.container.AppBrandNativeContainerView;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class CoverViewContainer extends AppBrandNativeContainerView implements w71.u, ma5.a {
    public static final HashMap C = new HashMap();
    public final float[] A;
    public c B;

    /* renamed from: e, reason: collision with root package name */
    public float f75905e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f75906f;

    /* renamed from: g, reason: collision with root package name */
    public float f75907g;

    /* renamed from: h, reason: collision with root package name */
    public int f75908h;

    /* renamed from: i, reason: collision with root package name */
    public int f75909i;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f75910m;

    /* renamed from: n, reason: collision with root package name */
    public View f75911n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f75912o;

    /* renamed from: p, reason: collision with root package name */
    public String f75913p;

    /* renamed from: q, reason: collision with root package name */
    public int f75914q;

    /* renamed from: r, reason: collision with root package name */
    public int f75915r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f75916s;

    /* renamed from: t, reason: collision with root package name */
    public float f75917t;

    /* renamed from: u, reason: collision with root package name */
    public float f75918u;

    /* renamed from: v, reason: collision with root package name */
    public long f75919v;

    /* renamed from: w, reason: collision with root package name */
    public View.OnClickListener f75920w;

    /* renamed from: x, reason: collision with root package name */
    public int f75921x;

    /* renamed from: y, reason: collision with root package name */
    public int f75922y;

    /* renamed from: z, reason: collision with root package name */
    public final GradientDrawable f75923z;

    public CoverViewContainer(Context context, View view) {
        this(context, null, 0);
        e();
        setTargetView(view);
        e();
    }

    public static RectF a(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], r2 + view.getWidth(), iArr[1] + view.getHeight());
    }

    private Drawable getShadowDrawable() {
        int i16;
        int i17 = this.f75909i;
        GradientDrawable gradientDrawable = this.f75923z;
        if (i17 != 0) {
            gradientDrawable.setColor(i17);
        }
        float[] fArr = this.f75906f;
        float f16 = fArr[0];
        float[] fArr2 = this.A;
        fArr2[0] = f16;
        fArr2[1] = fArr[0];
        float f17 = fArr[1];
        fArr2[2] = f17;
        fArr2[3] = f17;
        float f18 = fArr[3];
        fArr2[4] = f18;
        fArr2[5] = f18;
        float f19 = fArr[2];
        fArr2[6] = f19;
        fArr2[7] = f19;
        gradientDrawable.setCornerRadii(fArr2);
        float f26 = this.f75907g;
        if (f26 > 0.0f && (i16 = this.f75908h) != 0) {
            gradientDrawable.setStroke((int) f26, i16);
        }
        return gradientDrawable;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16) {
        if (i16 < 0) {
            i16 = 0;
        } else if (i16 > getChildCount() - 1) {
            i16 = getChildCount() - 1;
        }
        super.addView(view, i16 + 1);
    }

    public Object d(Class cls) {
        try {
            if (cls.isAssignableFrom(this.f75911n.getClass())) {
                return this.f75911n;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zContains = a(this).contains(motionEvent.getRawX(), motionEvent.getRawY());
        if (motionEvent.getActionMasked() != 0 || h(motionEvent.getX(), motionEvent.getY()) || zContains) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        float[] fArr = this.f75906f;
        if (fArr != null && fArr.length > 0) {
            super.draw(canvas);
            return;
        }
        float f16 = 0.0f;
        boolean z16 = true;
        boolean z17 = this.f75905e > 0.0f;
        if (z17) {
            canvas.save();
            Path path = new Path();
            RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
            float f17 = this.f75905e;
            path.addRoundRect(rectF, f17, f17, Path.Direction.CW);
            canvas.clipPath(path);
        }
        int i16 = this.f75909i;
        if (i16 != 0) {
            canvas.drawColor(i16);
        }
        float f18 = this.f75907g;
        if (f18 > 0.0f) {
            float f19 = f18 / 2.0f;
            RectF rectF2 = new RectF(f19, f19, getWidth() - f19, getHeight() - f19);
            float f26 = this.f75905e;
            canvas.drawRoundRect(rectF2, f26, f26, this.f75910m);
            if (z17) {
                canvas.restore();
            }
            canvas.save();
            Path path2 = new Path();
            float f27 = this.f75905e;
            if (f27 > 0.0f) {
                float f28 = this.f75907g;
                if (f27 - f28 > 0.0f) {
                    f16 = f27 - f28;
                }
            }
            float f29 = this.f75907g;
            path2.addRoundRect(new RectF(f29, f29, getWidth() - this.f75907g, getHeight() - this.f75907g), f16, f16, Path.Direction.CW);
            canvas.clipPath(path2);
        } else {
            z16 = z17;
        }
        super.draw(canvas);
        if (z16) {
            canvas.restore();
        }
    }

    public void e() {
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.f75910m;
        paint.setStyle(style);
        paint.setAntiAlias(true);
        setWillNotDraw(false);
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        if (this.f75921x == 0) {
            this.f75921x = windowManager.getDefaultDisplay().getWidth();
            this.f75922y = windowManager.getDefaultDisplay().getHeight();
        }
    }

    public boolean h(float f16, float f17) {
        float f18 = this.f75905e;
        if (f18 <= 0.0f) {
            return true;
        }
        double dPow = Math.pow(f18, 2.0d);
        float width = getWidth();
        float height = getHeight();
        float f19 = this.f75905e;
        if (f16 < f19) {
            if (f17 < f19) {
                if (Math.pow(f19 - f16, 2.0d) + Math.pow(this.f75905e - f17, 2.0d) > dPow) {
                    return false;
                }
            } else if (f17 > height - f19 && Math.pow(f19 - f16, 2.0d) + Math.pow((f17 + this.f75905e) - height, 2.0d) > dPow) {
                return false;
            }
        } else if (f16 > width - f19) {
            if (f17 < f19) {
                if (Math.pow((f16 + f19) - width, 2.0d) + Math.pow(this.f75905e - f17, 2.0d) > dPow) {
                    return false;
                }
            } else if (f17 > height - f19 && Math.pow((f16 + f19) - width, 2.0d) + Math.pow((f17 + this.f75905e) - height, 2.0d) > dPow) {
                return false;
            }
        }
        return true;
    }

    @Override // ma5.a
    public boolean h0(Canvas canvas) {
        if (getWidth() != 0 && getHeight() != 0) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getWidth(), getHeight());
            draw(canvas);
            canvas.restore();
        }
        return true;
    }

    public final boolean i(ViewGroup viewGroup, ViewGroup viewGroup2) {
        if (viewGroup == viewGroup2) {
            return false;
        }
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = viewGroup.getChildAt(i16);
            if (childAt == viewGroup2) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && i((ViewGroup) childAt, viewGroup2)) {
                return true;
            }
        }
        return false;
    }

    public final void j(String str, CoverViewContainer coverViewContainer, MotionEvent motionEvent) throws JSONException {
        JSONObject jSONObject;
        c cVar = this.B;
        if (cVar != null) {
            String str2 = coverViewContainer.f75913p;
            int i16 = coverViewContainer.f75914q;
            JSONObject jSONObject2 = null;
            try {
                jSONObject = new JSONObject();
                jSONObject.put("viewId", i16);
                jSONObject.put("left", coverViewContainer.getX() / zc1.z.f());
                jSONObject.put("top", coverViewContainer.getY() / zc1.z.f());
            } catch (JSONException unused) {
                jSONObject = null;
            }
            try {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("viewId", this.f75914q);
                jSONObject3.put("x", motionEvent.getRawX() / zc1.z.f());
                jSONObject3.put("y", motionEvent.getRawY() / zc1.z.f());
                jSONObject2 = jSONObject3;
            } catch (JSONException unused2) {
            }
            cVar.a(str, str2, jSONObject, jSONObject2);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) throws JSONException {
        CoverViewContainer coverViewContainer;
        View.OnClickListener onClickListener;
        motionEvent.getAction();
        if (this.f75912o) {
            coverViewContainer = this;
        } else {
            int i16 = this.f75915r;
            coverViewContainer = i16 > 0 ? (CoverViewContainer) C.get(Integer.valueOf(i16)) : null;
        }
        if (!this.f75912o && (!this.f75916s || !i(coverViewContainer, this))) {
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f75917t = motionEvent.getRawX();
            this.f75918u = motionEvent.getRawY();
            this.f75919v = System.currentTimeMillis();
            if (coverViewContainer != null) {
                j("start", coverViewContainer, motionEvent);
            }
        } else if (action == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = this.f75919v;
            long j17 = jCurrentTimeMillis - j16;
            if (j16 != 0 && j17 < 300 && j17 >= 0 && (onClickListener = this.f75920w) != null) {
                onClickListener.onClick(this);
            }
            if (coverViewContainer != null) {
                j("end", coverViewContainer, motionEvent);
            }
        } else if (action == 2) {
            float rawX = motionEvent.getRawX() - this.f75917t;
            float rawY = motionEvent.getRawY() - this.f75918u;
            if (coverViewContainer != null && (Math.abs(rawX) > 1.0f || Math.abs(rawY) > 1.0f)) {
                int x16 = (int) (coverViewContainer.getX() + rawX);
                int y16 = (int) (coverViewContainer.getY() + rawY);
                if (x16 < 0) {
                    x16 = 0;
                } else {
                    int width = coverViewContainer.getWidth() + x16;
                    int i17 = this.f75921x;
                    if (width > i17) {
                        x16 = i17 - coverViewContainer.getWidth();
                    }
                }
                coverViewContainer.setX(x16);
                if (y16 < 0) {
                    y16 = 0;
                } else {
                    int height = coverViewContainer.getHeight() + y16;
                    int i18 = this.f75922y;
                    if (height > i18) {
                        y16 = i18 - coverViewContainer.getHeight();
                    }
                }
                coverViewContainer.setY(y16);
                this.f75917t = motionEvent.getRawX();
                this.f75918u = motionEvent.getRawY();
                j("dragging", coverViewContainer, motionEvent);
            }
        }
        return true;
    }

    @Override // w71.u
    public void setBgColor(int i16) {
        this.f75909i = i16;
    }

    @Override // w71.u
    public void setBorderColor(int i16) {
        this.f75908h = i16;
        this.f75910m.setColor(i16);
    }

    @Override // w71.u
    public void setBorderRadius(float f16) {
        this.f75905e = f16;
    }

    @Override // w71.u
    public void setBorderWidth(float f16) {
        this.f75907g = f16;
        this.f75910m.setStrokeWidth(f16);
    }

    public void setDragConfig(String str) {
    }

    public void setDragEventCallback(c cVar) {
        this.B = cVar;
    }

    public void setIsInterceptEvent(boolean z16) {
        this.f75916s = z16;
    }

    public void setOnCustomerClickListener(View.OnClickListener onClickListener) {
        this.f75920w = onClickListener;
    }

    public void setTargetView(View view) {
        this.f75911n = view;
        super.addView(view, 0, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // w71.u
    public void setBorderRadius(float[] fArr) {
        this.f75906f = fArr;
        if (fArr == null || fArr.length <= 0) {
            return;
        }
        setBackground(getShadowDrawable());
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        if (i16 < 0) {
            i16 = 0;
        } else if (i16 > getChildCount() - 1) {
            i16 = getChildCount() - 1;
        }
        super.addView(view, i16 + 1, layoutParams);
    }

    public CoverViewContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        e();
    }

    public CoverViewContainer(Context context, AttributeSet attributeSet, int i16) {
        super(d.a(context), attributeSet, i16);
        this.f75910m = new Paint();
        this.f75912o = false;
        this.f75913p = "";
        this.f75916s = false;
        this.f75921x = 0;
        this.f75922y = 0;
        this.f75923z = new GradientDrawable();
        this.A = new float[8];
        e();
    }
}
