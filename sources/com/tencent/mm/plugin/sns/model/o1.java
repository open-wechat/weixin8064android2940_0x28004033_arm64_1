package com.tencent.mm.plugin.sns.model;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public class o1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f154775d;

    /* renamed from: e */
    public final /* synthetic */ View f154776e;

    /* renamed from: f */
    public final /* synthetic */ String f154777f;

    /* renamed from: g */
    public final /* synthetic */ int f154778g;

    /* renamed from: h */
    public final /* synthetic */ boolean f154779h;

    /* renamed from: i */
    public final /* synthetic */ int f154780i;

    /* renamed from: m */
    public final /* synthetic */ q84 f154781m;

    /* renamed from: n */
    public final /* synthetic */ com.tencent.mm.storage.w6 f154782n;

    /* renamed from: o */
    public final /* synthetic */ String f154783o;

    /* renamed from: p */
    public final /* synthetic */ boolean f154784p;

    /* renamed from: q */
    public final /* synthetic */ c2 f154785q;

    /* renamed from: r */
    public final /* synthetic */ i1 f154786r;

    public o1(i1 i1Var, String str, View view, String str2, int i16, boolean z16, int i17, q84 q84Var, com.tencent.mm.storage.w6 w6Var, String str3, boolean z17, c2 c2Var) {
        this.f154786r = i1Var;
        this.f154775d = str;
        this.f154776e = view;
        this.f154777f = str2;
        this.f154778g = i16;
        this.f154779h = z16;
        this.f154780i = i17;
        this.f154781m = q84Var;
        this.f154782n = w6Var;
        this.f154783o = str3;
        this.f154784p = z17;
        this.f154785q = c2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$13");
        l4.sd().post(new n1(this, com.tencent.mm.plugin.sns.storage.h2.e0(pw3.x0.o(this.f154775d))));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$13");
    }
}
