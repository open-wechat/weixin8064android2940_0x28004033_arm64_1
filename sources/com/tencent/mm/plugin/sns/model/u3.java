package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.autogen.events.SnsRemuxTaskEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.e74;

/* loaded from: classes4.dex */
public class u3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsRemuxTaskEvent f154943d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e74 f154944e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f154945f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z3 f154946g;

    public u3(z3 z3Var, SnsRemuxTaskEvent snsRemuxTaskEvent, e74 e74Var, String str) {
        this.f154946g = z3Var;
        this.f154943d = snsRemuxTaskEvent;
        this.f154944e = e74Var;
        this.f154945f = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SightCdnUpload$1");
        SnsRemuxTaskEvent snsRemuxTaskEvent = this.f154943d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCdnUpload", "event callback errcode %d", Integer.valueOf(snsRemuxTaskEvent.f52174h.f213793a));
        int i16 = snsRemuxTaskEvent.f52174h.f213793a;
        z3 z3Var = this.f154946g;
        if (i16 >= 0) {
            z3.a(z3Var);
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
            z3Var.f(this.f154944e, this.f154945f);
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        } else {
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
            z3Var.g();
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.model.SightCdnUpload");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SightCdnUpload$1");
    }
}
