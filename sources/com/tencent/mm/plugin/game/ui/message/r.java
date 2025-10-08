package com.tencent.mm.plugin.game.ui.message;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.p1;
import vt2.s1;

/* loaded from: classes9.dex */
public class r extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final int f133172d;

    /* renamed from: e, reason: collision with root package name */
    public c1 f133173e;

    /* renamed from: f, reason: collision with root package name */
    public View f133174f;

    /* renamed from: g, reason: collision with root package name */
    public int f133175g;

    public r(Context context, int i16, boolean z16) {
        super(context);
        this.f133172d = i16;
        this.f133174f = LayoutInflater.from(getContext()).inflate(R.layout.bh9, (ViewGroup) this, false);
        if (((p1) ((s1) bv4.n0.c(s1.class))).ga().r1(2) == 0 || !z16) {
            addView(this.f133174f);
            return;
        }
        c1 c1Var = new c1(getContext(), i16);
        this.f133173e = c1Var;
        c1Var.setEmptyCallback(new q(this));
        addView(this.f133173e, new FrameLayout.LayoutParams(-1, -1));
    }

    public void a() {
        if (((p1) ((s1) bv4.n0.c(s1.class))).ga().r1(2) == 0) {
            c1 c1Var = this.f133173e;
            if (c1Var != null && indexOfChild(c1Var) >= 0) {
                removeView(this.f133173e);
            }
            View view = this.f133174f;
            if (view == null || indexOfChild(view) >= 0) {
                return;
            }
            addView(this.f133174f);
        }
    }

    public void setNewMessageCount(int i16) {
        this.f133175g = i16;
    }
}
