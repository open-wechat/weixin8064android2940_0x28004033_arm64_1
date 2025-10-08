package com.tencent.pigeon.liteapp;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H\u00c6\u0003J5\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetDispatchStoreMessage;", "", "appId", "", "actionName", "params", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getActionName", "()Ljava/lang/String;", "getAppId", "getParams", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class WxaLiteAppWidgetDispatchStoreMessage {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String actionName;
    private final String appId;
    private final Map<Object, Object> params;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetDispatchStoreMessage$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetDispatchStoreMessage;", "list", "", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final WxaLiteAppWidgetDispatchStoreMessage fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, kotlin.Any?>");
            return new WxaLiteAppWidgetDispatchStoreMessage((String) obj, (String) obj2, (Map) obj3);
        }
    }

    public WxaLiteAppWidgetDispatchStoreMessage(String appId, String actionName, Map<Object, ? extends Object> params) {
        o.g(appId, "appId");
        o.g(actionName, "actionName");
        o.g(params, "params");
        this.appId = appId;
        this.actionName = actionName;
        this.params = params;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WxaLiteAppWidgetDispatchStoreMessage copy$default(WxaLiteAppWidgetDispatchStoreMessage wxaLiteAppWidgetDispatchStoreMessage, String str, String str2, Map map, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = wxaLiteAppWidgetDispatchStoreMessage.appId;
        }
        if ((i16 & 2) != 0) {
            str2 = wxaLiteAppWidgetDispatchStoreMessage.actionName;
        }
        if ((i16 & 4) != 0) {
            map = wxaLiteAppWidgetDispatchStoreMessage.params;
        }
        return wxaLiteAppWidgetDispatchStoreMessage.copy(str, str2, map);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getActionName() {
        return this.actionName;
    }

    public final Map<Object, Object> component3() {
        return this.params;
    }

    public final WxaLiteAppWidgetDispatchStoreMessage copy(String appId, String actionName, Map<Object, ? extends Object> params) {
        o.g(appId, "appId");
        o.g(actionName, "actionName");
        o.g(params, "params");
        return new WxaLiteAppWidgetDispatchStoreMessage(appId, actionName, params);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WxaLiteAppWidgetDispatchStoreMessage)) {
            return false;
        }
        WxaLiteAppWidgetDispatchStoreMessage wxaLiteAppWidgetDispatchStoreMessage = (WxaLiteAppWidgetDispatchStoreMessage) other;
        return o.b(this.appId, wxaLiteAppWidgetDispatchStoreMessage.appId) && o.b(this.actionName, wxaLiteAppWidgetDispatchStoreMessage.actionName) && o.b(this.params, wxaLiteAppWidgetDispatchStoreMessage.params);
    }

    public final String getActionName() {
        return this.actionName;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final Map<Object, Object> getParams() {
        return this.params;
    }

    public int hashCode() {
        return (((this.appId.hashCode() * 31) + this.actionName.hashCode()) * 31) + this.params.hashCode();
    }

    public final List<Object> toList() {
        return c0.i(this.appId, this.actionName, this.params);
    }

    public String toString() {
        return "WxaLiteAppWidgetDispatchStoreMessage(appId=" + this.appId + ", actionName=" + this.actionName + ", params=" + this.params + ')';
    }
}
