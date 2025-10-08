package com.tencent.mm.plugin.emoji.sync;

import androidx.lifecycle.y;
import com.tencent.mm.autogen.events.ActivateEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import rd5.t0;

/* loaded from: classes10.dex */
class BKGLoaderManager$2 extends IListener<ActivateEvent> {

    /* renamed from: d */
    public final /* synthetic */ k f92242d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BKGLoaderManager$2(k kVar, y yVar) {
        super(yVar);
        this.f92242d = kVar;
        this.__eventId = -1435144905;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        final ActivateEvent activateEvent = (ActivateEvent) iEvent;
        ((t0) t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.plugin.emoji.sync.BKGLoaderManager$2$$a
            @Override // java.lang.Runnable
            public final void run() {
                BKGLoaderManager$2 bKGLoaderManager$2 = this.f92240d;
                bKGLoaderManager$2.getClass();
                ActivateEvent activateEvent2 = activateEvent;
                if (!(activateEvent2 instanceof ActivateEvent) || activateEvent2.f51310g.f212526a) {
                    return;
                }
                bKGLoaderManager$2.f92242d.f();
            }
        }, "BKG-mActivateEvent");
        return false;
    }
}
