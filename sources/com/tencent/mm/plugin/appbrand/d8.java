package com.tencent.mm.plugin.appbrand;

import android.os.Process;
import com.tencent.mm.hardcoder.WXHardCoderJNI;

/* loaded from: classes8.dex */
public final class d8 extends e3 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k6 f73143b;

    public d8(k6 k6Var) {
        this.f73143b = k6Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public String b() {
        return "HardCoderSetupProcess";
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public void c() {
        final WXHardCoderJNI wXHardCoderJNI = WXHardCoderJNI.getInstance();
        this.f73143b.g1(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.d8$$a
            @Override // java.lang.Runnable
            public final void run() {
                WXHardCoderJNI wXHardCoderJNI2 = wXHardCoderJNI;
                d8 d8Var = this.f73144d;
                d8Var.getClass();
                try {
                    d8Var.f73143b.f79157e2 = wXHardCoderJNI2.startPerformance(WXHardCoderJNI.getInstance().getHcMiniProgramLaunchEnable(), WXHardCoderJNI.getInstance().getHcMiniProgramLaunchDelay(), WXHardCoderJNI.getInstance().getHcMiniProgramLaunchCPU(), WXHardCoderJNI.getInstance().getHcMiniProgramLaunchIO(), WXHardCoderJNI.getInstance().getHcMiniProgramLaunchThr() ? Process.myTid() : 0, WXHardCoderJNI.getInstance().getHcMiniProgramLaunchTimeout(), com.tencent.mm.plugin.appbrand.jsapi.share.o0.CTRL_INDEX, WXHardCoderJNI.getInstance().getHcMiniProgramLaunchAction(), "MicroMsg.AppBrandRuntimeWC");
                } finally {
                    d8Var.d();
                }
            }
        });
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public boolean e() {
        return true;
    }
}
