package com.tencent.pigeon.liteapp;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetCheckAndGetLiteAppPathMessage;", "", "appId", "", "checkUpdate", "", "syncCheckUpdate", "(Ljava/lang/String;ZZ)V", "getAppId", "()Ljava/lang/String;", "getCheckUpdate", "()Z", "getSyncCheckUpdate", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class WxaLiteAppWidgetCheckAndGetLiteAppPathMessage {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String appId;
    private final boolean checkUpdate;
    private final boolean syncCheckUpdate;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetCheckAndGetLiteAppPathMessage$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetCheckAndGetLiteAppPathMessage;", "list", "", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final WxaLiteAppWidgetCheckAndGetLiteAppPathMessage fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            return new WxaLiteAppWidgetCheckAndGetLiteAppPathMessage((String) obj, zBooleanValue, ((Boolean) obj3).booleanValue());
        }
    }

    public WxaLiteAppWidgetCheckAndGetLiteAppPathMessage(String appId, boolean z16, boolean z17) {
        o.g(appId, "appId");
        this.appId = appId;
        this.checkUpdate = z16;
        this.syncCheckUpdate = z17;
    }

    public static /* synthetic */ WxaLiteAppWidgetCheckAndGetLiteAppPathMessage copy$default(WxaLiteAppWidgetCheckAndGetLiteAppPathMessage wxaLiteAppWidgetCheckAndGetLiteAppPathMessage, String str, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = wxaLiteAppWidgetCheckAndGetLiteAppPathMessage.appId;
        }
        if ((i16 & 2) != 0) {
            z16 = wxaLiteAppWidgetCheckAndGetLiteAppPathMessage.checkUpdate;
        }
        if ((i16 & 4) != 0) {
            z17 = wxaLiteAppWidgetCheckAndGetLiteAppPathMessage.syncCheckUpdate;
        }
        return wxaLiteAppWidgetCheckAndGetLiteAppPathMessage.copy(str, z16, z17);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getCheckUpdate() {
        return this.checkUpdate;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getSyncCheckUpdate() {
        return this.syncCheckUpdate;
    }

    public final WxaLiteAppWidgetCheckAndGetLiteAppPathMessage copy(String appId, boolean checkUpdate, boolean syncCheckUpdate) {
        o.g(appId, "appId");
        return new WxaLiteAppWidgetCheckAndGetLiteAppPathMessage(appId, checkUpdate, syncCheckUpdate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WxaLiteAppWidgetCheckAndGetLiteAppPathMessage)) {
            return false;
        }
        WxaLiteAppWidgetCheckAndGetLiteAppPathMessage wxaLiteAppWidgetCheckAndGetLiteAppPathMessage = (WxaLiteAppWidgetCheckAndGetLiteAppPathMessage) other;
        return o.b(this.appId, wxaLiteAppWidgetCheckAndGetLiteAppPathMessage.appId) && this.checkUpdate == wxaLiteAppWidgetCheckAndGetLiteAppPathMessage.checkUpdate && this.syncCheckUpdate == wxaLiteAppWidgetCheckAndGetLiteAppPathMessage.syncCheckUpdate;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final boolean getCheckUpdate() {
        return this.checkUpdate;
    }

    public final boolean getSyncCheckUpdate() {
        return this.syncCheckUpdate;
    }

    public int hashCode() {
        return (((this.appId.hashCode() * 31) + Boolean.hashCode(this.checkUpdate)) * 31) + Boolean.hashCode(this.syncCheckUpdate);
    }

    public final List<Object> toList() {
        return c0.i(this.appId, Boolean.valueOf(this.checkUpdate), Boolean.valueOf(this.syncCheckUpdate));
    }

    public String toString() {
        return "WxaLiteAppWidgetCheckAndGetLiteAppPathMessage(appId=" + this.appId + ", checkUpdate=" + this.checkUpdate + ", syncCheckUpdate=" + this.syncCheckUpdate + ')';
    }
}
