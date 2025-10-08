package com.tencent.mm.ui.base;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w4;
import tw4.w1;

/* loaded from: classes6.dex */
public class MMFalseProgressBar extends ProgressBar {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f185731o = 0;

    /* renamed from: d, reason: collision with root package name */
    public boolean f185732d;

    /* renamed from: e, reason: collision with root package name */
    public float f185733e;

    /* renamed from: f, reason: collision with root package name */
    public float f185734f;

    /* renamed from: g, reason: collision with root package name */
    public float f185735g;

    /* renamed from: h, reason: collision with root package name */
    public float f185736h;

    /* renamed from: i, reason: collision with root package name */
    public float f185737i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f185738m;

    /* renamed from: n, reason: collision with root package name */
    public final q3 f185739n;

    public MMFalseProgressBar(Context context) {
        this(context, null);
        b();
    }

    public void a() {
        q3 q3Var = this.f185739n;
        if (q3Var != null) {
            q3Var.sendEmptyMessage(1002);
        }
    }

    public final void b() {
        if (w4.A(a3.f181960a)) {
            this.f185734f = 4.0f;
            this.f185735g = 1.0f;
            this.f185736h = 0.3f;
            this.f185737i = 50.0f;
            return;
        }
        this.f185734f = 2.0f;
        this.f185735g = 0.5f;
        this.f185736h = 0.15f;
        this.f185737i = 50.0f;
    }

    public void c() {
        if (this.f185738m && !this.f185732d) {
            this.f185732d = true;
            b();
            q3 q3Var = this.f185739n;
            if (q3Var != null) {
                q3Var.sendEmptyMessage(1000);
                q3Var.sendEmptyMessage(1001);
            }
        }
    }

    public MMFalseProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MMFalseProgressBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f185732d = false;
        this.f185733e = 0.0f;
        this.f185738m = true;
        this.f185739n = new w1(this, Looper.getMainLooper());
        setMax(1000);
        b();
    }
}
