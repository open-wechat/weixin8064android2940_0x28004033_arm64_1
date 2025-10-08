package com.tencent.pigeon.liteapp;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u0017\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H\u00c6\u0003J+\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetPublishGlobalEventToAllMessage;", "", "eventName", "", "data", "", "(Ljava/lang/String;Ljava/util/Map;)V", "getData", "()Ljava/util/Map;", "getEventName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class WxaLiteAppWidgetPublishGlobalEventToAllMessage {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Map<Object, Object> data;
    private final String eventName;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetPublishGlobalEventToAllMessage$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetPublishGlobalEventToAllMessage;", "list", "", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final WxaLiteAppWidgetPublishGlobalEventToAllMessage fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, kotlin.Any?>");
            return new WxaLiteAppWidgetPublishGlobalEventToAllMessage((String) obj, (Map) obj2);
        }
    }

    public WxaLiteAppWidgetPublishGlobalEventToAllMessage(String eventName, Map<Object, ? extends Object> data) {
        o.g(eventName, "eventName");
        o.g(data, "data");
        this.eventName = eventName;
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WxaLiteAppWidgetPublishGlobalEventToAllMessage copy$default(WxaLiteAppWidgetPublishGlobalEventToAllMessage wxaLiteAppWidgetPublishGlobalEventToAllMessage, String str, Map map, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = wxaLiteAppWidgetPublishGlobalEventToAllMessage.eventName;
        }
        if ((i16 & 2) != 0) {
            map = wxaLiteAppWidgetPublishGlobalEventToAllMessage.data;
        }
        return wxaLiteAppWidgetPublishGlobalEventToAllMessage.copy(str, map);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    public final Map<Object, Object> component2() {
        return this.data;
    }

    public final WxaLiteAppWidgetPublishGlobalEventToAllMessage copy(String eventName, Map<Object, ? extends Object> data) {
        o.g(eventName, "eventName");
        o.g(data, "data");
        return new WxaLiteAppWidgetPublishGlobalEventToAllMessage(eventName, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WxaLiteAppWidgetPublishGlobalEventToAllMessage)) {
            return false;
        }
        WxaLiteAppWidgetPublishGlobalEventToAllMessage wxaLiteAppWidgetPublishGlobalEventToAllMessage = (WxaLiteAppWidgetPublishGlobalEventToAllMessage) other;
        return o.b(this.eventName, wxaLiteAppWidgetPublishGlobalEventToAllMessage.eventName) && o.b(this.data, wxaLiteAppWidgetPublishGlobalEventToAllMessage.data);
    }

    public final Map<Object, Object> getData() {
        return this.data;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public int hashCode() {
        return (this.eventName.hashCode() * 31) + this.data.hashCode();
    }

    public final List<Object> toList() {
        return c0.i(this.eventName, this.data);
    }

    public String toString() {
        return "WxaLiteAppWidgetPublishGlobalEventToAllMessage(eventName=" + this.eventName + ", data=" + this.data + ')';
    }
}
