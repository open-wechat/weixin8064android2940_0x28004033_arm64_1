package com.tencent.pigeon.liteapp;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001bJ\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetCreateStoreMessage;", "", "appId", "", "aliveSeconds", "", "waitDownload", "", "downloadTimeout", "(Ljava/lang/String;JZJ)V", "getAliveSeconds", "()J", "getAppId", "()Ljava/lang/String;", "getDownloadTimeout", "getWaitDownload", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class WxaLiteAppWidgetCreateStoreMessage {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long aliveSeconds;
    private final String appId;
    private final long downloadTimeout;
    private final boolean waitDownload;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetCreateStoreMessage$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetCreateStoreMessage;", "list", "", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final WxaLiteAppWidgetCreateStoreMessage fromList(List<? extends Object> list) {
            long jLongValue;
            long jLongValue2;
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            Object obj2 = list.get(1);
            if (obj2 instanceof Integer) {
                jLongValue = ((Number) obj2).intValue();
            } else {
                o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj2).longValue();
            }
            long j16 = jLongValue;
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj3).booleanValue();
            Object obj4 = list.get(3);
            if (obj4 instanceof Integer) {
                jLongValue2 = ((Number) obj4).intValue();
            } else {
                o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                jLongValue2 = ((Long) obj4).longValue();
            }
            return new WxaLiteAppWidgetCreateStoreMessage(str, j16, zBooleanValue, jLongValue2);
        }
    }

    public WxaLiteAppWidgetCreateStoreMessage(String appId, long j16, boolean z16, long j17) {
        o.g(appId, "appId");
        this.appId = appId;
        this.aliveSeconds = j16;
        this.waitDownload = z16;
        this.downloadTimeout = j17;
    }

    public static /* synthetic */ WxaLiteAppWidgetCreateStoreMessage copy$default(WxaLiteAppWidgetCreateStoreMessage wxaLiteAppWidgetCreateStoreMessage, String str, long j16, boolean z16, long j17, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = wxaLiteAppWidgetCreateStoreMessage.appId;
        }
        if ((i16 & 2) != 0) {
            j16 = wxaLiteAppWidgetCreateStoreMessage.aliveSeconds;
        }
        long j18 = j16;
        if ((i16 & 4) != 0) {
            z16 = wxaLiteAppWidgetCreateStoreMessage.waitDownload;
        }
        boolean z17 = z16;
        if ((i16 & 8) != 0) {
            j17 = wxaLiteAppWidgetCreateStoreMessage.downloadTimeout;
        }
        return wxaLiteAppWidgetCreateStoreMessage.copy(str, j18, z17, j17);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* renamed from: component2, reason: from getter */
    public final long getAliveSeconds() {
        return this.aliveSeconds;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getWaitDownload() {
        return this.waitDownload;
    }

    /* renamed from: component4, reason: from getter */
    public final long getDownloadTimeout() {
        return this.downloadTimeout;
    }

    public final WxaLiteAppWidgetCreateStoreMessage copy(String appId, long aliveSeconds, boolean waitDownload, long downloadTimeout) {
        o.g(appId, "appId");
        return new WxaLiteAppWidgetCreateStoreMessage(appId, aliveSeconds, waitDownload, downloadTimeout);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WxaLiteAppWidgetCreateStoreMessage)) {
            return false;
        }
        WxaLiteAppWidgetCreateStoreMessage wxaLiteAppWidgetCreateStoreMessage = (WxaLiteAppWidgetCreateStoreMessage) other;
        return o.b(this.appId, wxaLiteAppWidgetCreateStoreMessage.appId) && this.aliveSeconds == wxaLiteAppWidgetCreateStoreMessage.aliveSeconds && this.waitDownload == wxaLiteAppWidgetCreateStoreMessage.waitDownload && this.downloadTimeout == wxaLiteAppWidgetCreateStoreMessage.downloadTimeout;
    }

    public final long getAliveSeconds() {
        return this.aliveSeconds;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final long getDownloadTimeout() {
        return this.downloadTimeout;
    }

    public final boolean getWaitDownload() {
        return this.waitDownload;
    }

    public int hashCode() {
        return (((((this.appId.hashCode() * 31) + Long.hashCode(this.aliveSeconds)) * 31) + Boolean.hashCode(this.waitDownload)) * 31) + Long.hashCode(this.downloadTimeout);
    }

    public final List<Object> toList() {
        return c0.i(this.appId, Long.valueOf(this.aliveSeconds), Boolean.valueOf(this.waitDownload), Long.valueOf(this.downloadTimeout));
    }

    public String toString() {
        return "WxaLiteAppWidgetCreateStoreMessage(appId=" + this.appId + ", aliveSeconds=" + this.aliveSeconds + ", waitDownload=" + this.waitDownload + ", downloadTimeout=" + this.downloadTimeout + ')';
    }
}
