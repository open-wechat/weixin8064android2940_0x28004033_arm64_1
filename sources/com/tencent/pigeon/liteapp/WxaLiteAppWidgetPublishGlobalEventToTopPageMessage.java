package com.tencent.pigeon.liteapp;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u0017\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007H\u00c6\u0003J5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0019J\t\u0010\u001a\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetPublishGlobalEventToTopPageMessage;", "", "appUuid", "", "eventName", "", "data", "", "(JLjava/lang/String;Ljava/util/Map;)V", "getAppUuid", "()J", "getData", "()Ljava/util/Map;", "getEventName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class WxaLiteAppWidgetPublishGlobalEventToTopPageMessage {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long appUuid;
    private final Map<Object, Object> data;
    private final String eventName;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetPublishGlobalEventToTopPageMessage$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetPublishGlobalEventToTopPageMessage;", "list", "", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final WxaLiteAppWidgetPublishGlobalEventToTopPageMessage fromList(List<? extends Object> list) {
            long jLongValue;
            o.g(list, "list");
            Object obj = list.get(0);
            if (obj instanceof Integer) {
                jLongValue = ((Number) obj).intValue();
            } else {
                o.e(obj, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj).longValue();
            }
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, kotlin.Any?>");
            return new WxaLiteAppWidgetPublishGlobalEventToTopPageMessage(jLongValue, (String) obj2, (Map) obj3);
        }
    }

    public WxaLiteAppWidgetPublishGlobalEventToTopPageMessage(long j16, String eventName, Map<Object, ? extends Object> data) {
        o.g(eventName, "eventName");
        o.g(data, "data");
        this.appUuid = j16;
        this.eventName = eventName;
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WxaLiteAppWidgetPublishGlobalEventToTopPageMessage copy$default(WxaLiteAppWidgetPublishGlobalEventToTopPageMessage wxaLiteAppWidgetPublishGlobalEventToTopPageMessage, long j16, String str, Map map, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = wxaLiteAppWidgetPublishGlobalEventToTopPageMessage.appUuid;
        }
        if ((i16 & 2) != 0) {
            str = wxaLiteAppWidgetPublishGlobalEventToTopPageMessage.eventName;
        }
        if ((i16 & 4) != 0) {
            map = wxaLiteAppWidgetPublishGlobalEventToTopPageMessage.data;
        }
        return wxaLiteAppWidgetPublishGlobalEventToTopPageMessage.copy(j16, str, map);
    }

    /* renamed from: component1, reason: from getter */
    public final long getAppUuid() {
        return this.appUuid;
    }

    /* renamed from: component2, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    public final Map<Object, Object> component3() {
        return this.data;
    }

    public final WxaLiteAppWidgetPublishGlobalEventToTopPageMessage copy(long appUuid, String eventName, Map<Object, ? extends Object> data) {
        o.g(eventName, "eventName");
        o.g(data, "data");
        return new WxaLiteAppWidgetPublishGlobalEventToTopPageMessage(appUuid, eventName, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WxaLiteAppWidgetPublishGlobalEventToTopPageMessage)) {
            return false;
        }
        WxaLiteAppWidgetPublishGlobalEventToTopPageMessage wxaLiteAppWidgetPublishGlobalEventToTopPageMessage = (WxaLiteAppWidgetPublishGlobalEventToTopPageMessage) other;
        return this.appUuid == wxaLiteAppWidgetPublishGlobalEventToTopPageMessage.appUuid && o.b(this.eventName, wxaLiteAppWidgetPublishGlobalEventToTopPageMessage.eventName) && o.b(this.data, wxaLiteAppWidgetPublishGlobalEventToTopPageMessage.data);
    }

    public final long getAppUuid() {
        return this.appUuid;
    }

    public final Map<Object, Object> getData() {
        return this.data;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public int hashCode() {
        return (((Long.hashCode(this.appUuid) * 31) + this.eventName.hashCode()) * 31) + this.data.hashCode();
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.appUuid), this.eventName, this.data);
    }

    public String toString() {
        return "WxaLiteAppWidgetPublishGlobalEventToTopPageMessage(appUuid=" + this.appUuid + ", eventName=" + this.eventName + ", data=" + this.data + ')';
    }
}
