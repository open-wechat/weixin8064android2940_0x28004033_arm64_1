package com.tencent.mm.plugin.appbrand.keylogger;

import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.debugger.DebuggerShell;
import com.tencent.mm.plugin.appbrand.report.quality.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Database;

/* loaded from: classes8.dex */
public class s implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f79303a;

    public s(v vVar, String str) {
        this.f79303a = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.keylogger.u
    public void a(y81.e eVar) {
        u1 u1Var = (u1) eVar;
        String str = this.f79303a;
        if (str == null) {
            u1Var.getClass();
            return;
        }
        long j16 = u1Var.c().getLong(str.concat("_PROCESS_START_TICK"), Database.DictDefaultMatchValue);
        u1.f83278a.c().R(str.concat("_PROCESS_START_TICK"));
        if (j16 < Database.DictDefaultMatchValue) {
            m2.j("MicroMsg.AppBrand.WAKeyStepKvLogger", "onProcessEnd id:" + str + ", cost:" + (SystemClock.elapsedRealtime() - j16), null);
        }
        u1Var.c().remove(str);
        u1Var.c().remove(str.concat("_RUNNING_RESOURCE_PREPARING"));
        if (DebuggerShell.f73159d) {
            com.tencent.mm.plugin.appbrand.report.d.f(false);
        }
    }
}
