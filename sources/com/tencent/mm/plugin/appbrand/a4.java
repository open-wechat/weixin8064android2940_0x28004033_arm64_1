package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import java.util.Queue;

/* loaded from: classes8.dex */
public class a4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f70561a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h3 f70562b;

    public a4(h3 h3Var, String str) {
        this.f70562b = h3Var;
        this.f70561a = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.plugin.appbrand.page.h7 h7Var;
        Boolean bool = (Boolean) obj;
        if (this.f70562b.f73819d) {
            this.f70562b.g("tryGetProcessPreloadedPageView process EXPIRED, hasWaited[%b]", bool);
            return null;
        }
        com.tencent.mm.plugin.appbrand.task.v0 v0Var = com.tencent.mm.plugin.appbrand.task.v0.WASERVICE;
        com.tencent.mm.plugin.appbrand.task.z zVar = com.tencent.mm.plugin.appbrand.task.q.f83951a;
        nh5.a.e(v0Var, com.tencent.mm.plugin.appbrand.task.v0.NIL);
        Queue queue = (Queue) com.tencent.mm.plugin.appbrand.task.q.f83953c.get(v0Var);
        if (queue == null || queue.isEmpty()) {
            h7Var = null;
        } else {
            h7Var = (com.tencent.mm.plugin.appbrand.page.h7) queue.poll();
            nh5.a.g(null, queue.isEmpty());
        }
        h3 h3Var = this.f70562b;
        Object[] objArr = new Object[2];
        objArr[0] = bool;
        objArr[1] = Boolean.valueOf(h7Var != null);
        h3Var.h("tryGetProcessPreloadedPageView hasWaited[%b] loaded[%b]", objArr);
        if (h7Var == null) {
            return null;
        }
        if (!bool.booleanValue()) {
            com.tencent.mm.plugin.appbrand.keylogger.w.g(this.f70562b.f73817b.f70470m, KSProcessWeAppLaunch.stepWaitForWebViewPreloadDone);
        }
        if (this.f70562b.f73817b.l2(false) == null) {
            e65.u.b().a(new RuntimeException("Runtime.getLibReader() == NULL"));
            h7Var.F();
            return null;
        }
        boolean z16 = h7Var.z().compareTo(this.f70562b.f73817b.l2(false)) == 0;
        this.f70562b.h("tryGetProcessPreloadedPageView process preloaded, hasWaited[%b] commLibMatched[%b]", bool, Boolean.valueOf(z16));
        if (!z16) {
            h7Var.F();
            com.tencent.mm.plugin.appbrand.keylogger.w.b(this.f70562b.f73817b.f70470m, KSProcessWeAppLaunch.stepWaitForWebViewPreloadDone);
            return null;
        }
        com.tencent.mm.plugin.appbrand.keylogger.w.e(this.f70562b.f73817b.f70470m, KSProcessWeAppLaunch.stepWaitForWebViewPreloadDone);
        try {
            com.tencent.mm.plugin.appbrand.report.quality.c.b(this.f70561a, true).E = com.tencent.mm.plugin.appbrand.report.quality.m0.PreloadOnProcessCreated;
        } catch (Exception unused) {
            this.f70562b.g("tryGetProcessPreloadedPageView process preloaded but get NULL session", new Object[0]);
        }
        return h7Var;
    }
}
