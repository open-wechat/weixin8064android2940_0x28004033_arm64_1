package com.tencent.mm.pluginsdk.event;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.MStorageNotifyEvent;
import com.tencent.mm.autogen.events.SwitcherEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.cy;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public abstract class IListenerMStorage extends IListener<MStorageNotifyEvent> {

    /* renamed from: d */
    public final ArrayList f178480d;

    public IListenerMStorage() {
        super(b0.f50648d);
        this.f178480d = new ArrayList(3);
        this.__eventId = -400127373;
    }

    public static void e(String str, IListenerMStorage iListenerMStorage) {
        if (!iListenerMStorage.f178480d.contains(str)) {
            iListenerMStorage.f178480d.add(str);
        }
        iListenerMStorage.alive();
        SwitcherEvent switcherEvent = new SwitcherEvent();
        cy cyVar = switcherEvent.f52213g;
        cyVar.f212523a = 1;
        cyVar.f212524b = str;
        switcherEvent.e();
    }

    public static void f(String str, IListenerMStorage iListenerMStorage) {
        SwitcherEvent switcherEvent = new SwitcherEvent();
        cy cyVar = switcherEvent.f52213g;
        cyVar.f212523a = 2;
        cyVar.f212524b = str;
        switcherEvent.e();
        iListenerMStorage.dead();
        ArrayList arrayList = iListenerMStorage.f178480d;
        if (arrayList.contains(str)) {
            arrayList.remove(str);
        }
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        IEvent iEvent2;
        MStorageNotifyEvent mStorageNotifyEvent = (MStorageNotifyEvent) iEvent;
        if (!(mStorageNotifyEvent instanceof MStorageNotifyEvent) || (iEvent2 = mStorageNotifyEvent.f51836g.f213673a) == null || !this.f178480d.contains(iEvent2.getClass().getName())) {
            return false;
        }
        d(mStorageNotifyEvent.f51836g.f213673a);
        return false;
    }

    public abstract void d(IEvent iEvent);
}
