package bi1;

import b94.t3;
import com.tencent.unit_rc.BaseObject;
import gf5.rb0;
import gf5.sb0;
import gf5.t00;

/* loaded from: classes9.dex */
public final class v0 extends BaseObject implements t3 {

    /* renamed from: d, reason: collision with root package name */
    public final t3 f16303d;

    public v0(t3 delegate) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f16303d = delegate;
    }

    @Override // b94.t3
    public void P(String sessionId, float f16) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        this.f16303d.P(sessionId, f16);
    }

    @Override // b94.t3
    public void S(t00 response, long j16, byte[] extraData) {
        kotlin.jvm.internal.o.g(response, "response");
        kotlin.jvm.internal.o.g(extraData, "extraData");
        this.f16303d.S(response, j16, extraData);
    }

    @Override // com.tencent.unit_rc.BaseObject, com.tencent.unit_rc.BaseObjectDef
    public long getStrongPointer() {
        return this.f16303d.getStrongPointer();
    }

    @Override // com.tencent.unit_rc.BaseObject, com.tencent.unit_rc.BaseObjectDef
    public long getWeakPointer() {
        return this.f16303d.getWeakPointer();
    }

    @Override // com.tencent.unit_rc.BaseObject, com.tencent.unit_rc.BaseObjectDef
    public boolean isProxy() {
        return this.f16303d.isProxy();
    }

    @Override // b94.t3
    public void n0(rb0 event, byte[] extraData) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(extraData, "extraData");
        this.f16303d.n0(event, extraData);
    }

    @Override // com.tencent.unit_rc.BaseObject, com.tencent.unit_rc.BaseObjectDef
    public void notifyFieldUpdated(int i16) {
        this.f16303d.notifyFieldUpdated(i16);
    }

    @Override // b94.t3
    public void w(String sessionId, sb0 status) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(status, "status");
        this.f16303d.w(sessionId, status);
    }
}
