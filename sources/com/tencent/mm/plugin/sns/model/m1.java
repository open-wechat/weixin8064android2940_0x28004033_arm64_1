package com.tencent.mm.plugin.sns.model;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public class m1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f154699d;

    /* renamed from: e */
    public final /* synthetic */ View f154700e;

    /* renamed from: f */
    public final /* synthetic */ String f154701f;

    /* renamed from: g */
    public final /* synthetic */ int f154702g;

    /* renamed from: h */
    public final /* synthetic */ boolean f154703h;

    /* renamed from: i */
    public final /* synthetic */ q84 f154704i;

    /* renamed from: m */
    public final /* synthetic */ boolean f154705m;

    /* renamed from: n */
    public final /* synthetic */ com.tencent.mm.storage.w6 f154706n;

    /* renamed from: o */
    public final /* synthetic */ String f154707o;

    /* renamed from: p */
    public final /* synthetic */ c2 f154708p;

    /* renamed from: q */
    public final /* synthetic */ i1 f154709q;

    public m1(i1 i1Var, String str, View view, String str2, int i16, boolean z16, q84 q84Var, boolean z17, com.tencent.mm.storage.w6 w6Var, String str3, c2 c2Var) {
        this.f154709q = i1Var;
        this.f154699d = str;
        this.f154700e = view;
        this.f154701f = str2;
        this.f154702g = i16;
        this.f154703h = z16;
        this.f154704i = q84Var;
        this.f154705m = z17;
        this.f154706n = w6Var;
        this.f154707o = str3;
        this.f154708p = c2Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$12");
        l4.sd().post(new l1(this, pw3.x0.o(this.f154699d)));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$12");
    }
}
