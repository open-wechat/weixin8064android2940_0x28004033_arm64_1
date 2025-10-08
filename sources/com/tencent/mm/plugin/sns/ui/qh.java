package com.tencent.mm.plugin.sns.ui;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class qh {

    /* renamed from: a */
    public String f160373a;

    /* renamed from: b */
    public int f160374b;

    /* renamed from: c */
    public int f160375c;

    /* renamed from: d */
    public boolean f160376d;

    /* renamed from: e */
    public int f160377e = 0;

    /* renamed from: f */
    public long f160378f;

    /* renamed from: g */
    public com.tencent.mm.plugin.sns.storage.q1 f160379g;

    /* renamed from: h */
    public qw f160380h;

    public void a() {
        SnsMethodCalculate.markStartTimeMs("markForbidAccess", "com.tencent.mm.plugin.sns.ui.SnsImageViewTag");
        this.f160378f = 0L;
        this.f160377e = 2;
        SnsMethodCalculate.markEndTimeMs("markForbidAccess", "com.tencent.mm.plugin.sns.ui.SnsImageViewTag");
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.SnsImageViewTag");
        if (!(obj instanceof qh)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.SnsImageViewTag");
            return false;
        }
        com.tencent.mm.plugin.sns.storage.q1 q1Var = this.f160379g;
        if (q1Var != null) {
            boolean zEquals = q1Var.equals(((qh) obj).f160379g);
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.SnsImageViewTag");
            return zEquals;
        }
        if (TextUtils.isEmpty(this.f160373a)) {
            boolean zEquals2 = super.equals(obj);
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.SnsImageViewTag");
            return zEquals2;
        }
        boolean zEquals3 = this.f160373a.equals(((qh) obj).f160373a);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.SnsImageViewTag");
        return zEquals3;
    }
}
