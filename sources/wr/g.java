package wr;

import com.tencent.mm.autogen.events.DynamicConfigUpdatedEvent;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public final class g extends com.tencent.mm.sdk.event.n {
    public g() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        DynamicConfigUpdatedEvent event = (DynamicConfigUpdatedEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AesGcmSessionKeySwitchListener", "DynamicConfigUpdatedEvent update AesGcmSessionKeySwitch", null);
        com.tencent.mm.modelbase.a.b();
        com.tencent.mm.ipcinvoker.d0.f(z9.f182650b, IPCVoid.f64407d, y3.class);
        return false;
    }
}
