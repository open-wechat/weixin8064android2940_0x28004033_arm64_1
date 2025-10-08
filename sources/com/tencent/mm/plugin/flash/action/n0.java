package com.tencent.mm.plugin.flash.action;

import com.tencent.mars.cdn.CronetLogic;

/* loaded from: classes13.dex */
public class n0 extends de5.b {

    /* renamed from: e */
    public final /* synthetic */ CronetLogic.CronetHttpsCreateResult f128966e;

    /* renamed from: f */
    public final /* synthetic */ s0 f128967f;

    public n0(s0 s0Var, CronetLogic.CronetHttpsCreateResult cronetHttpsCreateResult) {
        this.f128967f = s0Var;
        this.f128966e = cronetHttpsCreateResult;
    }

    @Override // de5.g
    public String getKey() {
        return "GetFaceCheckAction_use_http_timeout";
    }

    @Override // java.lang.Runnable
    public void run() {
        CronetLogic.CronetHttpsCreateResult cronetHttpsCreateResult = this.f128966e;
        if (cronetHttpsCreateResult != null) {
            CronetLogic.cancelCronetTask(cronetHttpsCreateResult.taskId);
            ((rd5.t0) rd5.t0.f344539d).B(new m0(this));
        }
    }
}
