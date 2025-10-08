package com.tencent.mm.ipcinvoker.wx_extension;

import com.tencent.mm.ipcinvoker.wx_extension.service.IPCRunCgiRespWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class d0 implements com.tencent.mm.ipcinvoker.s, c65.a {

    /* renamed from: d, reason: collision with root package name */
    public v f64427d;

    public d0(v vVar, c65.b bVar) {
        this.f64427d = vVar;
        if (bVar != null) {
            bVar.keep(this);
        }
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCRunCgiRespWrapper iPCRunCgiRespWrapper = (IPCRunCgiRespWrapper) obj;
        v vVar = this.f64427d;
        if (vVar != null) {
            try {
                if (iPCRunCgiRespWrapper != null) {
                    try {
                        vVar.a(iPCRunCgiRespWrapper.f64455d, iPCRunCgiRespWrapper.f64456e, iPCRunCgiRespWrapper.f64457f, iPCRunCgiRespWrapper.f64458g);
                    } catch (Exception e16) {
                        m2.n("MicroMsg.IPCRunCgi", e16, "remoteCgiImpl do callback", new Object[0]);
                    }
                }
            } finally {
                this.f64427d = null;
            }
        }
    }

    @Override // com.tencent.mm.ipcinvoker.s
    public void b(Exception exc) {
        c(String.format(Locale.ENGLISH, "onCaughtInvokeException(%s)", exc));
    }

    public final void c(String str) {
        v vVar = this.f64427d;
        if (vVar != null) {
            try {
                try {
                    vVar.a(3, -1, str, null);
                } catch (Exception e16) {
                    m2.n("MicroMsg.IPCRunCgi", e16, "remoteCgiImpl do callbackUnexpectedError(%s)", str);
                }
            } finally {
                this.f64427d = null;
            }
        }
    }

    @Override // com.tencent.mm.ipcinvoker.s
    public void d() {
        c("onBridgeNotFound");
    }

    @Override // c65.a
    public void dead() {
        this.f64427d = null;
    }
}
