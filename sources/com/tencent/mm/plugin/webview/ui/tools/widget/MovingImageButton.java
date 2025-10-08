package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public class MovingImageButton extends ImageView implements r75.a0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f176887d;

    /* renamed from: e, reason: collision with root package name */
    public int f176888e;

    /* renamed from: f, reason: collision with root package name */
    public int f176889f;

    /* renamed from: g, reason: collision with root package name */
    public int f176890g;

    /* renamed from: h, reason: collision with root package name */
    public int f176891h;

    /* renamed from: i, reason: collision with root package name */
    public int f176892i;

    /* renamed from: m, reason: collision with root package name */
    public int f176893m;

    /* renamed from: n, reason: collision with root package name */
    public int f176894n;

    /* renamed from: o, reason: collision with root package name */
    public int f176895o;

    /* renamed from: p, reason: collision with root package name */
    public ViewGroup.MarginLayoutParams f176896p;

    /* renamed from: q, reason: collision with root package name */
    public int f176897q;

    /* renamed from: r, reason: collision with root package name */
    public int f176898r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f176899s;

    public MovingImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f176894n = 0;
        this.f176895o = 0;
        this.f176899s = true;
        this.f176887d = context;
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        Context context = this.f176887d;
        this.f176897q = is4.a.b(context, 100);
        is4.a.B(context);
        is4.a.k(context);
        this.f176898r = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f176899s) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.f176894n == 0 || this.f176895o == 0) {
            Rect rect = new Rect();
            getWindowVisibleDisplayFrame(rect);
            this.f176894n = rect.right - rect.left;
            this.f176895o = rect.bottom - rect.top;
        }
        this.f176888e = (int) motionEvent.getRawX();
        this.f176889f = (int) motionEvent.getRawY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f176892i = this.f176888e;
            this.f176893m = this.f176889f;
        } else if (action != 1) {
            if (action == 2) {
                int i16 = this.f176888e - this.f176890g;
                int i17 = this.f176889f - this.f176891h;
                if (i16 != 0 || i17 != 0) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                    this.f176896p = marginLayoutParams;
                    int i18 = marginLayoutParams.rightMargin + (-i16);
                    marginLayoutParams.rightMargin = i18;
                    marginLayoutParams.topMargin += i17;
                    if (i18 < 0) {
                        marginLayoutParams.rightMargin = 0;
                    } else if (i18 > this.f176894n - getWidth()) {
                        this.f176896p.rightMargin = this.f176894n - getWidth();
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = this.f176896p;
                    int i19 = marginLayoutParams2.topMargin;
                    if (i19 < 0) {
                        marginLayoutParams2.topMargin = 0;
                    } else if (i19 > this.f176895o - getHeight()) {
                        this.f176896p.topMargin = this.f176895o - getHeight();
                    }
                    requestLayout();
                }
            }
        } else if (Math.abs(this.f176892i - this.f176888e) + Math.abs(this.f176893m - this.f176889f) > this.f176898r) {
            int i26 = this.f176889f;
            int i27 = this.f176897q;
            if (i26 < i27) {
                this.f176896p.topMargin = 0;
            } else {
                int i28 = this.f176895o;
                if (i26 > i28 - i27) {
                    this.f176896p.topMargin = i28 - getHeight();
                } else {
                    int i29 = this.f176888e;
                    int i36 = this.f176894n;
                    if (i29 > i36 / 2) {
                        this.f176896p.rightMargin = 0;
                    } else {
                        this.f176896p.rightMargin = i36 - getWidth();
                    }
                }
            }
            requestLayout();
        } else {
            performClick();
        }
        this.f176890g = this.f176888e;
        this.f176891h = this.f176889f;
        return true;
    }

    public void setCanMove(boolean z16) {
        this.f176899s = z16;
    }

    public MovingImageButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f176894n = 0;
        this.f176895o = 0;
        this.f176899s = true;
        this.f176887d = context;
    }
}
