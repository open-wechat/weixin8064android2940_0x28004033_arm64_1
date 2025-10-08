package wd2;

import android.widget.TextView;

/* loaded from: classes.dex */
public final class y implements a45.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f391190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f391191e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f391192f;

    public y(TextView textView, int i16, int i17) {
        this.f391190d = textView;
        this.f391191e = i16;
        this.f391192f = i17;
    }

    @Override // a45.e
    public void K5(String str) {
    }

    @Override // a45.e
    public void f1(String str) {
        int iB = com.tencent.mm.ui.tools.q3.b(this.f391191e, str) / 2;
        if (iB < 0) {
            iB = 0;
        }
        int i16 = this.f391192f;
        TextView textView = this.f391190d;
        if (iB > i16) {
            textView.setVisibility(4);
        } else {
            textView.setText(String.valueOf(iB));
            textView.setVisibility(0);
        }
    }

    @Override // a45.e
    public void z0(String str) {
        this.f391190d.setText("0");
    }
}
