package com.tencent.mm.plugin.game.ui.message;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.p1;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.o3;
import vt2.s1;

/* loaded from: classes9.dex */
public class c extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final int f133086d;

    /* renamed from: e, reason: collision with root package name */
    public t0 f133087e;

    /* renamed from: f, reason: collision with root package name */
    public View f133088f;

    /* renamed from: g, reason: collision with root package name */
    public int f133089g;

    public c(Context context, int i16, boolean z16) {
        super(context);
        this.f133086d = i16;
        this.f133088f = LayoutInflater.from(getContext()).inflate(R.layout.bh9, (ViewGroup) this, false);
        if (((p1) ((s1) bv4.n0.c(s1.class))).ga().r1(1) == 0 || !z16) {
            addView(this.f133088f);
            return;
        }
        t0 t0Var = new t0(getContext(), i16);
        this.f133087e = t0Var;
        t0Var.setEmptyCallback(new a(this));
        addView(this.f133087e, new FrameLayout.LayoutParams(-1, -1));
        r2 r2VarD = rg0.j1.u().d();
        y2 y2Var = y2.USERINFO_GAME_NOT_DISTURB_GUIDANCE_COUNT_INT;
        int iQ1 = x8.q1((Integer) r2VarD.m(y2Var, 0));
        if (iQ1 > 0) {
            return;
        }
        rg0.j1.u().d().x(y2Var, Integer.valueOf(iQ1 + 1));
        o3 o3Var = new o3(getContext(), 2, 0, true);
        o3Var.w(getResources().getString(R.string.fmq));
        o3Var.v(1);
        o3Var.F = new b(this, o3Var);
        o3Var.j(LayoutInflater.from(getContext()).inflate(R.layout.bh_, (ViewGroup) null));
        o3Var.A();
    }

    public void a() {
        if (((p1) ((s1) bv4.n0.c(s1.class))).ga().r1(1) == 0) {
            t0 t0Var = this.f133087e;
            if (t0Var != null && indexOfChild(t0Var) >= 0) {
                removeView(this.f133087e);
            }
            View view = this.f133088f;
            if (view == null || indexOfChild(view) >= 0) {
                return;
            }
            addView(this.f133088f);
        }
    }

    public void setNewMessageCount(int i16) {
        this.f133089g = i16;
    }
}
