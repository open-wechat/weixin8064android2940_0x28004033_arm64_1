package com.tencent.pigeon.liteapp;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetCreateStoreWithPkgPathMessage;", "", "appId", "", "aliveSeconds", "", "pkgPath", "(Ljava/lang/String;JLjava/lang/String;)V", "getAliveSeconds", "()J", "getAppId", "()Ljava/lang/String;", "getPkgPath", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class WxaLiteAppWidgetCreateStoreWithPkgPathMessage {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long aliveSeconds;
    private final String appId;
    private final String pkgPath;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetCreateStoreWithPkgPathMessage$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetCreateStoreWithPkgPathMessage;", "list", "", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final WxaLiteAppWidgetCreateStoreWithPkgPathMessage fromList(List<? extends Object> list) {
            long jLongValue;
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
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.String");
            return new WxaLiteAppWidgetCreateStoreWithPkgPathMessage(str, jLongValue, (String) obj3);
        }
    }

    public WxaLiteAppWidgetCreateStoreWithPkgPathMessage(String appId, long j16, String pkgPath) {
        o.g(appId, "appId");
        o.g(pkgPath, "pkgPath");
        this.appId = appId;
        this.aliveSeconds = j16;
        this.pkgPath = pkgPath;
    }

    public static /* synthetic */ WxaLiteAppWidgetCreateStoreWithPkgPathMessage copy$default(WxaLiteAppWidgetCreateStoreWithPkgPathMessage wxaLiteAppWidgetCreateStoreWithPkgPathMessage, String str, long j16, String str2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = wxaLiteAppWidgetCreateStoreWithPkgPathMessage.appId;
        }
        if ((i16 & 2) != 0) {
            j16 = wxaLiteAppWidgetCreateStoreWithPkgPathMessage.aliveSeconds;
        }
        if ((i16 & 4) != 0) {
            str2 = wxaLiteAppWidgetCreateStoreWithPkgPathMessage.pkgPath;
        }
        return wxaLiteAppWidgetCreateStoreWithPkgPathMessage.copy(str, j16, str2);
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
    public final String getPkgPath() {
        return this.pkgPath;
    }

    public final WxaLiteAppWidgetCreateStoreWithPkgPathMessage copy(String appId, long aliveSeconds, String pkgPath) {
        o.g(appId, "appId");
        o.g(pkgPath, "pkgPath");
        return new WxaLiteAppWidgetCreateStoreWithPkgPathMessage(appId, aliveSeconds, pkgPath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WxaLiteAppWidgetCreateStoreWithPkgPathMessage)) {
            return false;
        }
        WxaLiteAppWidgetCreateStoreWithPkgPathMessage wxaLiteAppWidgetCreateStoreWithPkgPathMessage = (WxaLiteAppWidgetCreateStoreWithPkgPathMessage) other;
        return o.b(this.appId, wxaLiteAppWidgetCreateStoreWithPkgPathMessage.appId) && this.aliveSeconds == wxaLiteAppWidgetCreateStoreWithPkgPathMessage.aliveSeconds && o.b(this.pkgPath, wxaLiteAppWidgetCreateStoreWithPkgPathMessage.pkgPath);
    }

    public final long getAliveSeconds() {
        return this.aliveSeconds;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getPkgPath() {
        return this.pkgPath;
    }

    public int hashCode() {
        return (((this.appId.hashCode() * 31) + Long.hashCode(this.aliveSeconds)) * 31) + this.pkgPath.hashCode();
    }

    public final List<Object> toList() {
        return c0.i(this.appId, Long.valueOf(this.aliveSeconds), this.pkgPath);
    }

    public String toString() {
        return "WxaLiteAppWidgetCreateStoreWithPkgPathMessage(appId=" + this.appId + ", aliveSeconds=" + this.aliveSeconds + ", pkgPath=" + this.pkgPath + ')';
    }
}
