package com.tencent.mm.plugin.music.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import da3.g1;
import da3.h1;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class LyricView extends View {
    public static final int F = is4.a.b(a3.f181960a, 16);
    public static final int G = is4.a.b(a3.f181960a, 10);
    public float A;
    public int B;
    public float C;
    public final int[] D;
    public final int[] E;

    /* renamed from: d */
    public long f141862d;

    /* renamed from: e */
    public g1 f141863e;

    /* renamed from: f */
    public GestureDetector f141864f;

    /* renamed from: g */
    public int f141865g;

    /* renamed from: h */
    public TextPaint f141866h;

    /* renamed from: i */
    public TextPaint f141867i;

    /* renamed from: m */
    public Paint.Align f141868m;

    /* renamed from: n */
    public boolean f141869n;

    /* renamed from: o */
    public int f141870o;

    /* renamed from: p */
    public int f141871p;

    /* renamed from: q */
    public int f141872q;

    /* renamed from: r */
    public int f141873r;

    /* renamed from: s */
    public int f141874s;

    /* renamed from: t */
    public int f141875t;

    /* renamed from: u */
    public int f141876u;

    /* renamed from: v */
    public int f141877v;

    /* renamed from: w */
    public boolean f141878w;

    /* renamed from: x */
    public int f141879x;

    /* renamed from: y */
    public int f141880y;

    /* renamed from: z */
    public boolean f141881z;

    public LyricView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f141865g = 1;
        this.f141868m = Paint.Align.CENTER;
        this.f141869n = false;
        this.f141870o = 0;
        int i16 = F;
        this.f141871p = i16;
        int i17 = G;
        this.f141872q = i17;
        this.f141875t = -1;
        int i18 = 0 + i16 + i17;
        this.f141876u = i18;
        this.f141877v = i18;
        this.D = new int[2];
        this.E = new int[2];
        a();
    }

    public final void a() {
        setNestedScrollingEnabled(true);
        TextPaint textPaint = new TextPaint();
        this.f141866h = textPaint;
        textPaint.setTextSize(this.f141871p);
        this.f141866h.setColor(-1);
        this.f141866h.setAntiAlias(true);
        this.f141866h.setTextAlign(this.f141868m);
        TextPaint textPaint2 = new TextPaint();
        this.f141867i = textPaint2;
        textPaint2.setTextSize(this.f141871p);
        this.f141867i.setColor(-1);
        this.f141867i.setAlpha(127);
        this.f141867i.setAntiAlias(true);
        this.f141867i.setTextAlign(this.f141868m);
        GestureDetector gestureDetector = new GestureDetector(getContext(), new i(this, null));
        this.f141864f = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
    }

    public float getTextSize() {
        return (int) this.f141866h.getTextSize();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int iDescent;
        super.onDraw(canvas);
        g1 g1Var = this.f141863e;
        if (g1Var == null || ((h1) g1Var).e() <= 2) {
            int i16 = this.f141879x;
            if (i16 > 300) {
                i16 = this.f141876u;
            }
            int iDescent2 = ((i16 / 2) + this.f141870o) - (((int) (this.f141866h.descent() + this.f141866h.ascent())) / 2);
            if (iDescent2 >= i16 || iDescent2 <= 0) {
                return;
            }
            canvas.drawText("", 0.0f, iDescent2, this.f141866h);
            return;
        }
        if (this.f141879x == 0 || this.f141880y == 0) {
            this.f141879x = getMeasuredHeight();
            this.f141880y = getMeasuredWidth();
        }
        if (this.f141875t < 0) {
            return;
        }
        if (Paint.Align.LEFT == this.f141868m) {
            int i17 = this.f141877v;
            g1 g1Var2 = this.f141863e;
            if (g1Var2 != null) {
                int iE = ((h1) g1Var2).e();
                int i18 = this.f141875t;
                if (iE > i18) {
                    int i19 = this.f141870o;
                    this.f141876u = this.f141871p + i19 + this.f141872q;
                    if (!this.f141869n) {
                        int i26 = this.f141879x;
                        int i27 = ((i26 / 2) - i17) + i19;
                        if (i27 < i26 && i27 > 0 && ((h1) this.f141863e).d(i18) != null) {
                            if (!((h1) this.f141863e).d(this.f141875t).a()) {
                                canvas.drawText(((h1) this.f141863e).d(this.f141875t).f209457b, 0.0f, i27, this.f141866h);
                            }
                        }
                        int i28 = this.f141875t;
                        while (true) {
                            i28--;
                            if (i28 < 0) {
                                break;
                            }
                            int i29 = i27 - ((this.f141875t - i28) * this.f141876u);
                            if (i29 > 0 && i29 < this.f141879x && ((h1) this.f141863e).d(i28) != null && !((h1) this.f141863e).d(i28).a()) {
                                canvas.drawText(((h1) this.f141863e).d(i28).f209457b, 0.0f, i29, this.f141867i);
                            }
                        }
                        int i36 = this.f141875t;
                        while (true) {
                            i36++;
                            if (i36 >= ((h1) this.f141863e).e()) {
                                break;
                            }
                            int i37 = ((i36 - this.f141875t) * this.f141876u) + i27;
                            if (i37 < this.f141879x && i37 > 0 && ((h1) this.f141863e).d(i36) != null && !((h1) this.f141863e).d(i36).a()) {
                                canvas.drawText(((h1) this.f141863e).d(i36).f209457b, 0.0f, i37, this.f141867i);
                            }
                        }
                    } else {
                        g1 g1Var3 = this.f141863e;
                        if (g1Var3 != null && ((h1) g1Var3).e() > this.f141875t && (iDescent = ((this.f141879x / 2) + this.f141870o) - (((int) (this.f141866h.descent() + this.f141866h.ascent())) / 2)) < this.f141879x && iDescent > 0) {
                            if (((h1) this.f141863e).d(this.f141875t) != null) {
                                if (!((h1) this.f141863e).d(this.f141875t).a()) {
                                    canvas.drawText(((h1) this.f141863e).d(this.f141875t).f209457b, 0.0f, iDescent, this.f141866h);
                                }
                            }
                        }
                    }
                }
            }
        } else {
            int i38 = this.f141877v;
            g1 g1Var4 = this.f141863e;
            if (g1Var4 != null) {
                int iE2 = ((h1) g1Var4).e();
                int i39 = this.f141875t;
                if (iE2 > i39) {
                    int i46 = this.f141879x;
                    int i47 = ((i46 / 2) - i38) + this.f141870o;
                    if (i47 < i46 && i47 > 0 && ((h1) this.f141863e).d(i39) != null) {
                        canvas.drawText(((h1) this.f141863e).d(this.f141875t).f209457b, this.f141880y / 2, i47, this.f141866h);
                    }
                    int i48 = this.f141875t;
                    while (true) {
                        i48--;
                        if (i48 < 0) {
                            break;
                        }
                        int i49 = i47 - ((this.f141875t - i48) * this.f141876u);
                        if (i49 > 0 && i49 < this.f141879x && ((h1) this.f141863e).d(i48) != null) {
                            canvas.drawText(((h1) this.f141863e).d(i48).f209457b, this.f141880y / 2, i49, this.f141867i);
                        }
                    }
                    int i56 = this.f141875t;
                    while (true) {
                        i56++;
                        if (i56 >= ((h1) this.f141863e).e()) {
                            break;
                        }
                        int i57 = ((i56 - this.f141875t) * this.f141876u) + i47;
                        if (i57 < this.f141879x && i57 > 0 && ((h1) this.f141863e).d(i56) != null) {
                            canvas.drawText(((h1) this.f141863e).d(i56).f209457b, this.f141880y / 2, i57, this.f141867i);
                        }
                    }
                }
            }
        }
        if (this.f141878w) {
            int i58 = this.f141877v;
            if (i58 != 0) {
                this.f141877v = (int) (i58 * 0.9f);
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        this.f141879x = i17;
        this.f141880y = i16;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.f141864f;
        ArrayList arrayList = new ArrayList();
        arrayList.add(motionEvent);
        Collections.reverse(arrayList);
        ie0.a.d(gestureDetector, arrayList.toArray(), "com/tencent/mm/plugin/music/ui/LyricView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        ie0.a.g(gestureDetector, gestureDetector.onTouchEvent((MotionEvent) arrayList.get(0)), "com/tencent/mm/plugin/music/ui/LyricView", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        int pointerId = motionEvent.getPointerId(0);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.A = motionEvent.getY();
            motionEvent.getX();
            this.B = this.f141877v;
            this.f141881z = true;
            this.f141878w = false;
            int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
            float y16 = iFindPointerIndex < 0 ? -1.0f : motionEvent.getY(iFindPointerIndex);
            this.C = y16;
            if (y16 == -1.0f) {
                return false;
            }
            if (2 == this.f141865g) {
                startNestedScroll(2);
            }
        } else if (action == 1) {
            this.f141881z = false;
        } else if (action == 2) {
            motionEvent.getX();
            int y17 = this.B - ((int) (motionEvent.getY() - this.A));
            if (y17 > 0) {
                int i16 = this.f141874s;
                if (y17 > i16) {
                    y17 = i16;
                }
                this.f141877v = y17;
            } else {
                int i17 = -this.f141873r;
                if (y17 < i17) {
                    y17 = i17;
                }
                this.f141877v = y17;
            }
            invalidate();
            if (2 == this.f141865g) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(pointerId);
                float y18 = iFindPointerIndex2 < 0 ? -1.0f : motionEvent.getY(iFindPointerIndex2);
                if (y18 == -1.0f) {
                    return false;
                }
                float f16 = y18 - this.C;
                dispatchNestedPreScroll(0, 0, this.D, this.E);
                dispatchNestedScroll(0, (int) f16, 0, 0, null);
            }
        }
        return true;
    }

    public void setCurrentTime(long j16) {
        int i16;
        if (this.f141862d != j16) {
            this.f141862d = j16;
            g1 g1Var = this.f141863e;
            if (g1Var == null || ((h1) g1Var).e() == 0) {
                return;
            }
            int i17 = -1;
            int i18 = 0;
            while (true) {
                int i19 = i18;
                i16 = i17;
                i17 = i19;
                if (i17 >= ((h1) this.f141863e).e() || ((h1) this.f141863e).d(i17).f209456a >= j16) {
                    break;
                }
                ((h1) this.f141863e).d(i17).getClass();
                i18 = i17 + 1;
            }
            if (this.f141881z || i16 == this.f141875t) {
                return;
            }
            this.f141875t = i16;
            int i26 = this.f141876u;
            this.f141873r = i16 * i26;
            this.f141874s = i26 * ((((h1) this.f141863e).e() - this.f141875t) - 1);
            if (this.f141877v == 0) {
                this.f141877v = -this.f141876u;
            }
            this.f141878w = true;
            invalidate();
        }
    }

    public void setLyricColor(int i16) {
        this.f141866h.setColor(i16);
        this.f141866h.setAlpha(255);
        this.f141867i.setColor(i16);
        this.f141867i.setAlpha(127);
    }

    public void setLyricObj(g1 g1Var) {
        this.f141863e = g1Var;
        invalidate();
    }

    public void setMode(int i16) {
        this.f141865g = i16;
        this.f141869n = 1 == i16;
    }

    public void setTextSize(float f16) {
        this.f141866h.setTextSize(f16);
        this.f141867i.setTextSize(f16);
    }

    public LyricView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f141865g = 1;
        this.f141868m = Paint.Align.CENTER;
        this.f141869n = false;
        this.f141870o = 0;
        int i17 = F;
        this.f141871p = i17;
        int i18 = G;
        this.f141872q = i18;
        this.f141875t = -1;
        int i19 = 0 + i17 + i18;
        this.f141876u = i19;
        this.f141877v = i19;
        this.D = new int[2];
        this.E = new int[2];
        a();
    }
}
