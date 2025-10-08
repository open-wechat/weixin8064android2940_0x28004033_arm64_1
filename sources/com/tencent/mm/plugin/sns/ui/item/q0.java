package com.tencent.mm.plugin.sns.ui.item;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class q0 implements wx3.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f159494a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r0 f159495b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f159496c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f159497d;

    public q0(s0 s0Var, String str, r0 r0Var, String str2) {
        this.f159497d = s0Var;
        this.f159494a = str;
        this.f159495b = r0Var;
        this.f159496c = str2;
    }

    @Override // wx3.u
    public void a(boolean z16, String str, Bitmap bitmap, String str2) {
        SnsMethodCalculate.markStartTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$4");
        if (str2 == null || !str2.equals(this.f159494a)) {
            SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$4");
            return;
        }
        r0 r0Var = this.f159495b;
        if (bitmap != null) {
            r0Var.Q0.setImageBitmap(bitmap);
        } else {
            m2.j("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "show progressView", null);
            r0Var.R0.setVisibility(0);
            r0Var.R0.a();
            String str3 = this.f159496c;
            if (TextUtils.isEmpty(str3)) {
                m2.e("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "thumbUrl is empty", null);
            } else {
                m2.j("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "no shot and thumb cache, start download thumb image", null);
                mx3.t0.c(str3, false, 133, 0, new uz3.y(this));
            }
        }
        SnsMethodCalculate.markEndTimeMs("onFinish", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$4");
    }

    @Override // wx3.u
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$4");
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$4");
    }
}
