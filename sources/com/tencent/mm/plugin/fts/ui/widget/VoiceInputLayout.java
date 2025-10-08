package com.tencent.mm.plugin.fts.ui.widget;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.view.x2c.X2CLinearLayout;

/* loaded from: classes15.dex */
public abstract class VoiceInputLayout extends X2CLinearLayout {

    /* renamed from: d */
    public c1 f129885d;

    /* renamed from: e */
    public gw0.d f129886e;

    /* renamed from: f */
    public int f129887f;

    /* renamed from: g */
    public Activity f129888g;

    /* renamed from: h */
    public final int f129889h;

    /* renamed from: i */
    public final int f129890i;

    /* renamed from: m */
    public b1 f129891m;

    /* renamed from: n */
    public final q3 f129892n;

    /* renamed from: o */
    public final q3 f129893o;

    /* renamed from: p */
    public final e4 f129894p;

    public VoiceInputLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f129885d = null;
        this.f129887f = 1;
        this.f129888g = null;
        this.f129889h = 3000;
        this.f129890i = 10000;
        this.f129892n = new x0(this);
        this.f129893o = new z0(this);
        this.f129894p = new e4(new a1(this), true);
    }

    public void d() {
        if (this.f129887f == 1) {
            return;
        }
        this.f129887f = 1;
        c1 c1Var = this.f129885d;
        if (c1Var != null) {
            c1Var.getClass();
        }
        gw0.d dVar = this.f129886e;
        if (dVar != null) {
            dVar.cancel(true);
        }
        j();
    }

    public abstract void e(boolean z16);

    public int getCurrentState() {
        return this.f129887f;
    }

    public abstract void i(int i16);

    public abstract void j();

    public void k(boolean z16) {
        c1 c1Var;
        if (this.f129887f == 1) {
            return;
        }
        this.f129887f = 1;
        j();
        if (!z16 || (c1Var = this.f129885d) == null) {
            return;
        }
        c1Var.getClass();
    }

    public void setActivity(Activity activity) {
        this.f129888g = activity;
    }

    public void setFromFullScreen(boolean z16) {
    }

    public void setLongClickLisnter(b1 b1Var) {
        this.f129891m = b1Var;
    }

    public void setVoiceDetectListener(c1 c1Var) {
        this.f129885d = c1Var;
    }

    public VoiceInputLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f129885d = null;
        this.f129887f = 1;
        this.f129888g = null;
        this.f129889h = 3000;
        this.f129890i = 10000;
        this.f129892n = new x0(this);
        this.f129893o = new z0(this);
        this.f129894p = new e4(new a1(this), true);
    }
}
