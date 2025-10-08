package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.appbrand.launching.WeAppOpenUICallbackIPCProxy;

/* loaded from: classes8.dex */
public class w7 implements r11.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f85688d;

    public w7(k6 k6Var) {
        this.f85688d = k6Var;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        if (r11.b.BACKGROUND == bVar) {
            this.f85688d.M.c(this);
            if (this.f85688d.a0().f72877p2 != null) {
                WeAppOpenUICallbackIPCProxy weAppOpenUICallbackIPCProxy = this.f85688d.a0().f72877p2;
                boolean z16 = this.f85688d.U() != null && this.f85688d.U().isFinishing();
                if (weAppOpenUICallbackIPCProxy.f79607h) {
                    return;
                }
                weAppOpenUICallbackIPCProxy.f79604e.a(new IPCBoolean(z16));
            }
        }
    }
}
