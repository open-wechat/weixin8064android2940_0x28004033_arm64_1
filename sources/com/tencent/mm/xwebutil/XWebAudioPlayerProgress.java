package com.tencent.mm.xwebutil;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class XWebAudioPlayerProgress extends RelativeLayout implements y {

    /* renamed from: d, reason: collision with root package name */
    public long f201430d;

    /* renamed from: e, reason: collision with root package name */
    public long f201431e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f201432f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f201433g;

    /* renamed from: h, reason: collision with root package name */
    public View f201434h;

    /* renamed from: i, reason: collision with root package name */
    public XWebAudioPlayerProgressBall f201435i;

    /* renamed from: m, reason: collision with root package name */
    public x f201436m;

    /* renamed from: n, reason: collision with root package name */
    public de5.c f201437n;

    /* renamed from: o, reason: collision with root package name */
    public final Runnable f201438o;

    public XWebAudioPlayerProgress(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f201430d = 0L;
        this.f201431e = 0L;
        this.f201432f = null;
        this.f201433g = null;
        this.f201434h = null;
        this.f201435i = null;
        this.f201436m = null;
        this.f201437n = null;
        this.f201438o = new u(this);
        b(context);
    }

    public String a(long j16) {
        boolean z16;
        if (j16 < 0) {
            j16 = 0;
        }
        long j17 = j16 / 1000;
        long j18 = j17 % 60;
        long j19 = (j17 / 60) % 60;
        long j26 = j17 / 3600;
        StringBuilder sb6 = new StringBuilder();
        if (j26 > 0) {
            sb6.append(j26);
            sb6.append(":");
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16 && j19 < 10) {
            sb6.append(0);
        }
        sb6.append(j19);
        sb6.append(":");
        if (j18 < 10) {
            sb6.append("0");
        }
        sb6.append(j18);
        return sb6.toString();
    }

    public final void b(Context context) {
        LayoutInflater.from(context).inflate(R.layout.d_y, this);
        this.f201432f = (TextView) findViewById(R.id.psy);
        this.f201433g = (TextView) findViewById(R.id.psz);
        this.f201434h = findViewById(R.id.psw);
        XWebAudioPlayerProgressBall xWebAudioPlayerProgressBall = (XWebAudioPlayerProgressBall) findViewById(R.id.psx);
        this.f201435i = xWebAudioPlayerProgressBall;
        xWebAudioPlayerProgressBall.setOperationCallback(this);
        this.f201432f.setText(a(this.f201430d));
        this.f201433g.setText(a(this.f201431e));
        this.f201434h.post(new s(this));
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f201434h.post(new v(this));
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
        if (this.f201435i.getTotalLength() == 0) {
            this.f201434h.post(new w(this));
        }
    }

    public void setProgressCallback(x xVar) {
        this.f201436m = xVar;
    }

    public void setTotalTime(long j16) {
        if (j16 < 0) {
            m2.e("XFilesAudioPlayerProgress", "setTotalTime invalid totalTime = " + j16, null);
            this.f201431e = 0L;
        } else {
            m2.j("XFilesAudioPlayerProgress", "setTotalTime totalTime = " + j16, null);
            this.f201431e = j16;
        }
        this.f201433g.setText(a(this.f201431e));
    }

    public XWebAudioPlayerProgress(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f201430d = 0L;
        this.f201431e = 0L;
        this.f201432f = null;
        this.f201433g = null;
        this.f201434h = null;
        this.f201435i = null;
        this.f201436m = null;
        this.f201437n = null;
        this.f201438o = new u(this);
        b(context);
    }
}
