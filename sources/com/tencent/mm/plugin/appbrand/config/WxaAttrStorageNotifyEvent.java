package com.tencent.mm.plugin.appbrand.config;

import com.tencent.mm.sdk.event.IEvent;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/config/WxaAttrStorageNotifyEvent;", "Lcom/tencent/mm/sdk/event/IEvent;", "data-storage_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class WxaAttrStorageNotifyEvent extends IEvent {

    /* renamed from: g, reason: collision with root package name */
    public final String f72978g;

    /* renamed from: h, reason: collision with root package name */
    public final int f72979h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f72980i;

    public WxaAttrStorageNotifyEvent(String event, int i16, Object obj) {
        kotlin.jvm.internal.o.g(event, "event");
        this.f72978g = event;
        this.f72979h = i16;
        this.f72980i = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WxaAttrStorageNotifyEvent)) {
            return false;
        }
        WxaAttrStorageNotifyEvent wxaAttrStorageNotifyEvent = (WxaAttrStorageNotifyEvent) obj;
        return kotlin.jvm.internal.o.b(this.f72978g, wxaAttrStorageNotifyEvent.f72978g) && this.f72979h == wxaAttrStorageNotifyEvent.f72979h && kotlin.jvm.internal.o.b(this.f72980i, wxaAttrStorageNotifyEvent.f72980i);
    }

    public int hashCode() {
        int iHashCode = ((this.f72978g.hashCode() * 31) + Integer.hashCode(this.f72979h)) * 31;
        Object obj = this.f72980i;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "WxaAttrStorageNotifyEvent(event=" + this.f72978g + ", eventId=" + this.f72979h + ", obj=" + this.f72980i + ')';
    }
}
