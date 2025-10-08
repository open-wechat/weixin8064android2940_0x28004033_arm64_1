package com.tencent.pigeon.liteapp;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0006H\u00c6\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH\u00c6\u0003J?\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001cJ\t\u0010\u001d\u001a\u00020\u0006H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetPublishEventToTopPageMessage;", "", "appUuid", "", "nodeId", "eventName", "", "data", "", "(JJLjava/lang/String;Ljava/util/Map;)V", "getAppUuid", "()J", "getData", "()Ljava/util/Map;", "getEventName", "()Ljava/lang/String;", "getNodeId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class WxaLiteAppWidgetPublishEventToTopPageMessage {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long appUuid;
    private final Map<Object, Object> data;
    private final String eventName;
    private final long nodeId;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetPublishEventToTopPageMessage$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetPublishEventToTopPageMessage;", "list", "", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final WxaLiteAppWidgetPublishEventToTopPageMessage fromList(List<? extends Object> list) {
            long jLongValue;
            long jLongValue2;
            o.g(list, "list");
            Object obj = list.get(0);
            if (obj instanceof Integer) {
                jLongValue = ((Number) obj).intValue();
            } else {
                o.e(obj, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj).longValue();
            }
            long j16 = jLongValue;
            Object obj2 = list.get(1);
            if (obj2 instanceof Integer) {
                jLongValue2 = ((Number) obj2).intValue();
            } else {
                o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                jLongValue2 = ((Long) obj2).longValue();
            }
            long j17 = jLongValue2;
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.String");
            Object obj4 = list.get(3);
            o.e(obj4, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, kotlin.Any?>");
            return new WxaLiteAppWidgetPublishEventToTopPageMessage(j16, j17, (String) obj3, (Map) obj4);
        }
    }

    public WxaLiteAppWidgetPublishEventToTopPageMessage(long j16, long j17, String eventName, Map<Object, ? extends Object> data) {
        o.g(eventName, "eventName");
        o.g(data, "data");
        this.appUuid = j16;
        this.nodeId = j17;
        this.eventName = eventName;
        this.data = data;
    }

    public static /* synthetic */ WxaLiteAppWidgetPublishEventToTopPageMessage copy$default(WxaLiteAppWidgetPublishEventToTopPageMessage wxaLiteAppWidgetPublishEventToTopPageMessage, long j16, long j17, String str, Map map, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = wxaLiteAppWidgetPublishEventToTopPageMessage.appUuid;
        }
        long j18 = j16;
        if ((i16 & 2) != 0) {
            j17 = wxaLiteAppWidgetPublishEventToTopPageMessage.nodeId;
        }
        long j19 = j17;
        if ((i16 & 4) != 0) {
            str = wxaLiteAppWidgetPublishEventToTopPageMessage.eventName;
        }
        String str2 = str;
        if ((i16 & 8) != 0) {
            map = wxaLiteAppWidgetPublishEventToTopPageMessage.data;
        }
        return wxaLiteAppWidgetPublishEventToTopPageMessage.copy(j18, j19, str2, map);
    }

    /* renamed from: component1, reason: from getter */
    public final long getAppUuid() {
        return this.appUuid;
    }

    /* renamed from: component2, reason: from getter */
    public final long getNodeId() {
        return this.nodeId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    public final Map<Object, Object> component4() {
        return this.data;
    }

    public final WxaLiteAppWidgetPublishEventToTopPageMessage copy(long appUuid, long nodeId, String eventName, Map<Object, ? extends Object> data) {
        o.g(eventName, "eventName");
        o.g(data, "data");
        return new WxaLiteAppWidgetPublishEventToTopPageMessage(appUuid, nodeId, eventName, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WxaLiteAppWidgetPublishEventToTopPageMessage)) {
            return false;
        }
        WxaLiteAppWidgetPublishEventToTopPageMessage wxaLiteAppWidgetPublishEventToTopPageMessage = (WxaLiteAppWidgetPublishEventToTopPageMessage) other;
        return this.appUuid == wxaLiteAppWidgetPublishEventToTopPageMessage.appUuid && this.nodeId == wxaLiteAppWidgetPublishEventToTopPageMessage.nodeId && o.b(this.eventName, wxaLiteAppWidgetPublishEventToTopPageMessage.eventName) && o.b(this.data, wxaLiteAppWidgetPublishEventToTopPageMessage.data);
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

    public final long getNodeId() {
        return this.nodeId;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.appUuid) * 31) + Long.hashCode(this.nodeId)) * 31) + this.eventName.hashCode()) * 31) + this.data.hashCode();
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.appUuid), Long.valueOf(this.nodeId), this.eventName, this.data);
    }

    public String toString() {
        return "WxaLiteAppWidgetPublishEventToTopPageMessage(appUuid=" + this.appUuid + ", nodeId=" + this.nodeId + ", eventName=" + this.eventName + ", data=" + this.data + ')';
    }
}
