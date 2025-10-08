package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class v3 implements v63.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z3 f154959a;

    public v3(z3 z3Var) {
        this.f154959a = z3Var;
    }

    @Override // v63.i
    public boolean a() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("updateVideoFile", "com.tencent.mm.plugin.sns.model.SightCdnUpload$2");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCdnUpload", "iUpdateVideoFile", null);
        z3.a(this.f154959a);
        SnsMethodCalculate.markEndTimeMs("updateVideoFile", "com.tencent.mm.plugin.sns.model.SightCdnUpload$2");
        return false;
    }
}
