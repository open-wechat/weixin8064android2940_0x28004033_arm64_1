package jy3;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f284696a;

    /* renamed from: b, reason: collision with root package name */
    public final View f284697b;

    /* renamed from: c, reason: collision with root package name */
    public ValueAnimator f284698c;

    /* renamed from: d, reason: collision with root package name */
    public c f284699d;

    /* renamed from: e, reason: collision with root package name */
    public int f284700e;

    /* renamed from: f, reason: collision with root package name */
    public int f284701f;

    /* renamed from: g, reason: collision with root package name */
    public int f284702g;

    /* renamed from: h, reason: collision with root package name */
    public int f284703h;

    /* renamed from: i, reason: collision with root package name */
    public int f284704i;

    /* renamed from: j, reason: collision with root package name */
    public int f284705j;

    /* renamed from: k, reason: collision with root package name */
    public int f284706k;

    /* renamed from: l, reason: collision with root package name */
    public int f284707l;

    /* renamed from: m, reason: collision with root package name */
    public int f284708m;

    /* renamed from: n, reason: collision with root package name */
    public int f284709n;

    public b(Activity activity, View view, boolean z16) {
        this.f284696a = activity;
        this.f284697b = view;
    }

    public void a(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("putParams", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeAnimation");
        this.f284700e = bundle.getInt("param_thumb_left");
        this.f284701f = bundle.getInt("param_thumb_top");
        this.f284702g = bundle.getInt("param_thumb_width");
        this.f284703h = bundle.getInt("param_thumb_height");
        this.f284707l = bundle.getInt("param_target_width");
        this.f284706k = bundle.getInt("param_target_height");
        this.f284708m = bundle.getInt("param_target_left");
        this.f284709n = bundle.getInt("param_target_top");
        this.f284704i = this.f284706k - this.f284703h;
        this.f284705j = this.f284707l - this.f284702g;
        m2.j("MicroMsg.SnsAdAnimation", "left=%s, top=%s, width=%s, height=%s, targetW=%s, targetH=%s, targetLeft=%s, targetTop=%s", Integer.valueOf(this.f284700e), Integer.valueOf(this.f284701f), Integer.valueOf(this.f284702g), Integer.valueOf(this.f284703h), Integer.valueOf(this.f284707l), Integer.valueOf(this.f284706k), Integer.valueOf(this.f284708m), Integer.valueOf(this.f284709n));
        SnsMethodCalculate.markEndTimeMs("putParams", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeAnimation");
    }

    public void b(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        SnsMethodCalculate.markStartTimeMs("setOriginAndTargetParams", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeAnimation");
        Bundle bundle = new Bundle();
        bundle.putInt("param_thumb_left", i16);
        bundle.putInt("param_thumb_top", i17);
        bundle.putInt("param_thumb_width", i18);
        bundle.putInt("param_thumb_height", i19);
        bundle.putInt("param_target_left", i26);
        bundle.putInt("param_target_top", i27);
        bundle.putInt("param_target_width", i28);
        bundle.putInt("param_target_height", i29);
        a(bundle);
        SnsMethodCalculate.markEndTimeMs("setOriginAndTargetParams", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeAnimation");
    }

    public void c(c cVar) {
        SnsMethodCalculate.markStartTimeMs("setSnsAnimaListener", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeAnimation");
        this.f284699d = cVar;
        SnsMethodCalculate.markEndTimeMs("setSnsAnimaListener", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeAnimation");
    }

    public void d(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeAnimation");
        ValueAnimator valueAnimator = this.f284698c;
        if (valueAnimator != null && !valueAnimator.isStarted()) {
            this.f284698c.setStartDelay(j16);
            this.f284698c.start();
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeAnimation");
    }
}
