package tl;

import com.tencent.mm.autogen.events.UINotifyEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ UINotifyEvent f365372d;

    public d(f fVar, UINotifyEvent uINotifyEvent) {
        this.f365372d = uINotifyEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.BroadcastController", "summerdiz handleEventOOB publish uiEvent", null);
        this.f365372d.e();
    }
}
