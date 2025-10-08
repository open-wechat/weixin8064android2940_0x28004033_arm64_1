package com.tencent.mm.ui.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.traceroute.ui.NetworkDiagnoseUI;
import com.tencent.mm.plugin.traceroute.ui.s;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.j;
import tw4.e5;
import tw4.f5;

/* loaded from: classes11.dex */
public class MMProgressBar extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f185920d;

    /* renamed from: e, reason: collision with root package name */
    public int f185921e;

    /* renamed from: f, reason: collision with root package name */
    public int f185922f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f185923g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f185924h;

    /* renamed from: i, reason: collision with root package name */
    public f5 f185925i;

    /* renamed from: m, reason: collision with root package name */
    public final e4 f185926m;

    public MMProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f185920d = 100;
        this.f185921e = 0;
        this.f185922f = 0;
        this.f185926m = new e4(new e5(this), false);
        View.inflate(getContext(), R.layout.c19, this);
        this.f185923g = (TextView) findViewById(R.id.jm8);
        this.f185924h = (TextView) findViewById(R.id.jm9);
    }

    public static void a(MMProgressBar mMProgressBar, int i16) {
        mMProgressBar.f185923g.setWidth(mMProgressBar.getProgressLength());
        f5 f5Var = mMProgressBar.f185925i;
        if (f5Var != null) {
            NetworkDiagnoseUI networkDiagnoseUI = ((s) f5Var).f165360a;
            if (i16 < 5) {
                networkDiagnoseUI.f165339i.setText(networkDiagnoseUI.getString(R.string.bb_));
            } else if (i16 < 5 || i16 >= 95) {
                networkDiagnoseUI.f165339i.setText(networkDiagnoseUI.getString(R.string.k49));
            } else {
                networkDiagnoseUI.f165339i.setText(networkDiagnoseUI.getString(R.string.f48083fs0));
            }
        }
    }

    private int getProgressLength() {
        int width = (getWidth() * this.f185921e) / this.f185920d;
        return width < j.d(getContext(), 20.0f) ? j.d(getContext(), 20.0f) : width;
    }

    public int getMax() {
        return this.f185920d;
    }

    public int getProgress() {
        return this.f185922f;
    }

    public void setAutoProgress(boolean z16) {
        e4 e4Var = this.f185926m;
        if (z16) {
            e4Var.c(40L, 40L);
        } else {
            e4Var.d();
        }
    }

    public void setMax(int i16) {
        this.f185920d = i16;
    }

    public void setOnProgressChangedListener(f5 f5Var) {
        this.f185925i = f5Var;
    }

    public void setProgress(int i16) {
        int i17 = this.f185920d;
        if (i16 > i17) {
            i16 = i17;
        }
        this.f185922f = i16;
        if (this.f185926m.e()) {
            setAutoProgress(true);
        }
    }

    public void setTips(CharSequence charSequence) {
        this.f185924h.setText(charSequence);
    }
}
