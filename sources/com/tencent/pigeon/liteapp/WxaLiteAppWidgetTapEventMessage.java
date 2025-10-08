package com.tencent.pigeon.liteapp;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u0017\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H\u00c6\u0003J+\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetTapEventMessage;", "", "appUuid", "", "params", "", "(JLjava/util/Map;)V", "getAppUuid", "()J", "getParams", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class WxaLiteAppWidgetTapEventMessage {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long appUuid;
    private final Map<Object, Object> params;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetTapEventMessage$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetTapEventMessage;", "list", "", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final WxaLiteAppWidgetTapEventMessage fromList(List<? extends Object> list) {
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
            o.e(obj2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Any, kotlin.Any?>");
            return new WxaLiteAppWidgetTapEventMessage(jLongValue, (Map) obj2);
        }
    }

    public WxaLiteAppWidgetTapEventMessage(long j16, Map<Object, ? extends Object> params) {
        o.g(params, "params");
        this.appUuid = j16;
        this.params = params;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WxaLiteAppWidgetTapEventMessage copy$default(WxaLiteAppWidgetTapEventMessage wxaLiteAppWidgetTapEventMessage, long j16, Map map, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = wxaLiteAppWidgetTapEventMessage.appUuid;
        }
        if ((i16 & 2) != 0) {
            map = wxaLiteAppWidgetTapEventMessage.params;
        }
        return wxaLiteAppWidgetTapEventMessage.copy(j16, map);
    }

    /* renamed from: component1, reason: from getter */
    public final long getAppUuid() {
        return this.appUuid;
    }

    public final Map<Object, Object> component2() {
        return this.params;
    }

    public final WxaLiteAppWidgetTapEventMessage copy(long appUuid, Map<Object, ? extends Object> params) {
        o.g(params, "params");
        return new WxaLiteAppWidgetTapEventMessage(appUuid, params);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WxaLiteAppWidgetTapEventMessage)) {
            return false;
        }
        WxaLiteAppWidgetTapEventMessage wxaLiteAppWidgetTapEventMessage = (WxaLiteAppWidgetTapEventMessage) other;
        return this.appUuid == wxaLiteAppWidgetTapEventMessage.appUuid && o.b(this.params, wxaLiteAppWidgetTapEventMessage.params);
    }

    public final long getAppUuid() {
        return this.appUuid;
    }

    public final Map<Object, Object> getParams() {
        return this.params;
    }

    public int hashCode() {
        return (Long.hashCode(this.appUuid) * 31) + this.params.hashCode();
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.appUuid), this.params);
    }

    public String toString() {
        return "WxaLiteAppWidgetTapEventMessage(appUuid=" + this.appUuid + ", params=" + this.params + ')';
    }
}
