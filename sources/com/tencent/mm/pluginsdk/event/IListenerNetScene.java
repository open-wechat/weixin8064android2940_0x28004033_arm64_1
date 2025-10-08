package com.tencent.mm.pluginsdk.event;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.NetSceneResponseEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.vk;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public abstract class IListenerNetScene extends IListener<NetSceneResponseEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f178481d;

    public IListenerNetScene(int i16) {
        super(b0.f50648d, i16);
        this.f178481d = new ArrayList(3);
        this.__eventId = 949432826;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        IEvent iEvent2;
        NetSceneResponseEvent netSceneResponseEvent = (NetSceneResponseEvent) iEvent;
        if (!(netSceneResponseEvent instanceof NetSceneResponseEvent) || (iEvent2 = netSceneResponseEvent.f51870g.f214380d) == null || !this.f178481d.contains(iEvent2.getClass().getName())) {
            return false;
        }
        vk vkVar = netSceneResponseEvent.f51870g;
        d(vkVar.f214377a, vkVar.f214378b, vkVar.f214379c, vkVar.f214380d);
        return false;
    }

    public abstract void d(int i16, int i17, String str, IEvent iEvent);
}
