package com.tencent.mm.particles;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.R;
import gy0.b;
import java.util.List;

/* loaded from: classes14.dex */
public class ConfettiView extends View implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public List f68183d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f68184e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f68185f;

    /* renamed from: g, reason: collision with root package name */
    public b f68186g;

    public ConfettiView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static ConfettiView a(Context context) {
        ConfettiView confettiView = new ConfettiView(context, null);
        confettiView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        confettiView.setElevation(context.getResources().getDimensionPixelOffset(R.dimen.f37071sn));
        return confettiView;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewGroup viewGroup = (ViewGroup) getParent();
        viewGroup.removeOnLayoutChangeListener(this);
        viewGroup.addOnLayoutChangeListener(this);
        if (this.f68183d != null || this.f68184e) {
            return;
        }
        this.f68184e = true;
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestLayout();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f68184e) {
            return;
        }
        canvas.save();
        for (b bVar : this.f68183d) {
            if (bVar.D) {
                bVar.d(canvas, bVar.F + bVar.H, bVar.G + bVar.I, bVar.f257028z, bVar.f257025w);
            } else if (bVar.B && !bVar.C) {
                bVar.d(canvas, bVar.f257026x, bVar.f257027y, bVar.f257028z, bVar.f257025w);
            }
        }
        canvas.restore();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        ViewParent parent;
        if (this.f68184e && (parent = getParent()) != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            viewGroup.removeViewInLayout(this);
            viewGroup.removeOnLayoutChangeListener(this);
            viewGroup.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[LOOP:0: B:20:0x007e->B:48:?, LOOP_END, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.particles.ConfettiView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setTouchEnabled(boolean z16) {
        this.f68185f = z16;
    }
}
