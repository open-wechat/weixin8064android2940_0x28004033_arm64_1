package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Scroller;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class GameCenterListView extends ListView implements r75.a0 {

    /* renamed from: q */
    public static boolean f132277q;

    /* renamed from: r */
    public static int f132278r;

    /* renamed from: d */
    public final Context f132279d;

    /* renamed from: e */
    public boolean f132280e;

    /* renamed from: f */
    public float f132281f;

    /* renamed from: g */
    public int f132282g;

    /* renamed from: h */
    public boolean f132283h;

    /* renamed from: i */
    public boolean f132284i;

    /* renamed from: m */
    public Scroller f132285m;

    /* renamed from: n */
    public ImageView f132286n;

    /* renamed from: o */
    public ImageView f132287o;

    /* renamed from: p */
    public View f132288p;

    public GameCenterListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f132279d = context;
    }

    public static void setCanPulldown(boolean z16) {
        f132277q = z16;
    }

    public static void setDefaultPadding(int i16) {
        f132278r = i16;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f132288p != null && this.f132285m.computeScrollOffset()) {
            this.f132288p.setPadding(0, this.f132285m.getCurrY(), 0, 0);
            int i16 = (int) (((r1 - r0) / f132278r) * 255.0f);
            this.f132287o.setAlpha(255 - i16);
            this.f132286n.setAlpha(i16);
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!f132277q || this.f132288p == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f132284i = false;
            this.f132281f = motionEvent.getRawY();
        } else if (action == 2 && this.f132283h) {
            if (this.f132284i) {
                return true;
            }
            int rawY = (int) (motionEvent.getRawY() - this.f132281f);
            if (this.f132288p.getPaddingTop() <= f132278r + this.f132282g) {
                if (rawY > 0 && Math.abs(rawY) >= this.f132282g) {
                    this.f132284i = true;
                    this.f132285m.startScroll(0, this.f132288p.getPaddingTop(), 0, -this.f132288p.getPaddingTop(), 500);
                    this.f132286n.setClickable(true);
                    invalidate();
                    motionEvent.setAction(3);
                    super.dispatchTouchEvent(motionEvent);
                    return true;
                }
            } else if (this.f132288p.getPaddingTop() >= (-this.f132282g) && rawY < 0 && Math.abs(rawY) >= this.f132282g) {
                this.f132284i = true;
                this.f132285m.startScroll(0, 0, 0, f132278r, 500);
                invalidate();
                motionEvent.setAction(3);
                super.dispatchTouchEvent(motionEvent);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        Context context = this.f132279d;
        this.f132282g = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f132285m = new Scroller(context);
        super.setOnScrollListener(new i0(this));
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (!z16 || this.f132280e) {
            return;
        }
        View childAt = getChildAt(0);
        this.f132288p = childAt;
        this.f132287o = (ImageView) childAt.findViewById(R.id.n0h);
        this.f132286n = (ImageView) this.f132288p.findViewById(R.id.ahg);
        this.f132280e = true;
    }
}
