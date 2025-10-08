package dv0;

import java.util.Queue;
import wq4.d66;

/* loaded from: classes11.dex */
public final class x extends com.tencent.mm.modelbase.n1 implements w {

    /* renamed from: d, reason: collision with root package name */
    public final d66 f216453d;

    public x(d66 syncData) {
        kotlin.jvm.internal.o.g(syncData, "syncData");
        this.f216453d = syncData;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        return -1;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 138;
    }

    public int hashCode() {
        try {
            return this.f216453d.f397197i;
        } catch (NullPointerException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMKVHandlerProcessor", e16, "NPE?", new Object[0]);
            return super.hashCode();
        }
    }

    public String toString() {
        return "MMKVHandlerProcessor[" + this.f216453d.f397197i + ']';
    }

    @Override // dv0.w
    public boolean v(Queue queue) {
        return false;
    }
}
