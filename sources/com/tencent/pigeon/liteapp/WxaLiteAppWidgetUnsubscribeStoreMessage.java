package com.tencent.pigeon.liteapp;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u0011\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005H\u00c6\u0003J%\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetUnsubscribeStoreMessage;", "", "appId", "", "pointers", "", "(Ljava/lang/String;Ljava/util/List;)V", "getAppId", "()Ljava/lang/String;", "getPointers", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toList", "toString", "Companion", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class WxaLiteAppWidgetUnsubscribeStoreMessage {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String appId;
    private final List<String> pointers;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetUnsubscribeStoreMessage$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetUnsubscribeStoreMessage;", "list", "", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final WxaLiteAppWidgetUnsubscribeStoreMessage fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String?>");
            return new WxaLiteAppWidgetUnsubscribeStoreMessage((String) obj, (List) obj2);
        }
    }

    public WxaLiteAppWidgetUnsubscribeStoreMessage(String appId, List<String> pointers) {
        o.g(appId, "appId");
        o.g(pointers, "pointers");
        this.appId = appId;
        this.pointers = pointers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WxaLiteAppWidgetUnsubscribeStoreMessage copy$default(WxaLiteAppWidgetUnsubscribeStoreMessage wxaLiteAppWidgetUnsubscribeStoreMessage, String str, List list, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = wxaLiteAppWidgetUnsubscribeStoreMessage.appId;
        }
        if ((i16 & 2) != 0) {
            list = wxaLiteAppWidgetUnsubscribeStoreMessage.pointers;
        }
        return wxaLiteAppWidgetUnsubscribeStoreMessage.copy(str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    public final List<String> component2() {
        return this.pointers;
    }

    public final WxaLiteAppWidgetUnsubscribeStoreMessage copy(String appId, List<String> pointers) {
        o.g(appId, "appId");
        o.g(pointers, "pointers");
        return new WxaLiteAppWidgetUnsubscribeStoreMessage(appId, pointers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WxaLiteAppWidgetUnsubscribeStoreMessage)) {
            return false;
        }
        WxaLiteAppWidgetUnsubscribeStoreMessage wxaLiteAppWidgetUnsubscribeStoreMessage = (WxaLiteAppWidgetUnsubscribeStoreMessage) other;
        return o.b(this.appId, wxaLiteAppWidgetUnsubscribeStoreMessage.appId) && o.b(this.pointers, wxaLiteAppWidgetUnsubscribeStoreMessage.pointers);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final List<String> getPointers() {
        return this.pointers;
    }

    public int hashCode() {
        return (this.appId.hashCode() * 31) + this.pointers.hashCode();
    }

    public final List<Object> toList() {
        return c0.i(this.appId, this.pointers);
    }

    public String toString() {
        return "WxaLiteAppWidgetUnsubscribeStoreMessage(appId=" + this.appId + ", pointers=" + this.pointers + ')';
    }
}
