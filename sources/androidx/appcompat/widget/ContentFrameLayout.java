package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;

/* loaded from: classes12.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: d */
    public TypedValue f5245d;

    /* renamed from: e */
    public TypedValue f5246e;

    /* renamed from: f */
    public TypedValue f5247f;

    /* renamed from: g */
    public TypedValue f5248g;

    /* renamed from: h */
    public TypedValue f5249h;

    /* renamed from: i */
    public TypedValue f5250i;

    /* renamed from: m */
    public final Rect f5251m;

    /* renamed from: n */
    public v0 f5252n;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(Rect rect) {
        fitSystemWindows(rect);
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f5249h == null) {
            this.f5249h = new TypedValue();
        }
        return this.f5249h;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f5250i == null) {
            this.f5250i = new TypedValue();
        }
        return this.f5250i;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f5247f == null) {
            this.f5247f = new TypedValue();
        }
        return this.f5247f;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f5248g == null) {
            this.f5248g = new TypedValue();
        }
        return this.f5248g;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f5245d == null) {
            this.f5245d = new TypedValue();
        }
        return this.f5245d;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f5246e == null) {
            this.f5246e = new TypedValue();
        }
        return this.f5246e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        v0 v0Var = this.f5252n;
        if (v0Var != null) {
            v0Var.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        q qVar;
        super.onDetachedFromWindow();
        v0 v0Var = this.f5252n;
        if (v0Var != null) {
            androidx.appcompat.app.g0 g0Var = ((androidx.appcompat.app.r) v0Var).f5064a;
            w0 w0Var = g0Var.f4970p;
            if (w0Var != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) w0Var;
                actionBarOverlayLayout.f();
                ActionMenuView actionMenuView = ((z2) actionBarOverlayLayout.f5172h).f5606a.f5337d;
                if (actionMenuView != null && (qVar = actionMenuView.f5193z) != null) {
                    qVar.l();
                    i iVar = qVar.B;
                    if (iVar != null && iVar.b()) {
                        iVar.f294877j.dismiss();
                    }
                }
            }
            if (g0Var.f4975u != null) {
                g0Var.f4963f.getDecorView().removeCallbacks(g0Var.f4976v);
                if (g0Var.f4975u.isShowing()) {
                    try {
                        g0Var.f4975u.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                g0Var.f4975u = null;
            }
            g4.b2 b2Var = g0Var.f4977w;
            if (b2Var != null) {
                b2Var.b();
            }
            l0.r rVar = g0Var.q(0, false).f4946h;
            if (rVar != null) {
                rVar.c(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0062  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(v0 v0Var) {
        this.f5252n = v0Var;
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f5251m = new Rect();
    }
}
