package com.tencent.pigeon.liteapp;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetGenLiteAppUuidMessage;", "", "appId", "", WxaLiteAppInfo.KEY_PAGE, ConstantsKinda.INTENT_LITEAPP_PATH, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppId", "()Ljava/lang/String;", "getPage", "getPath", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class WxaLiteAppWidgetGenLiteAppUuidMessage {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String appId;
    private final String page;
    private final String path;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetGenLiteAppUuidMessage$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetGenLiteAppUuidMessage;", "list", "", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final WxaLiteAppWidgetGenLiteAppUuidMessage fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.String");
            return new WxaLiteAppWidgetGenLiteAppUuidMessage((String) obj, (String) obj2, (String) obj3);
        }
    }

    public WxaLiteAppWidgetGenLiteAppUuidMessage(String appId, String page, String path) {
        o.g(appId, "appId");
        o.g(page, "page");
        o.g(path, "path");
        this.appId = appId;
        this.page = page;
        this.path = path;
    }

    public static /* synthetic */ WxaLiteAppWidgetGenLiteAppUuidMessage copy$default(WxaLiteAppWidgetGenLiteAppUuidMessage wxaLiteAppWidgetGenLiteAppUuidMessage, String str, String str2, String str3, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = wxaLiteAppWidgetGenLiteAppUuidMessage.appId;
        }
        if ((i16 & 2) != 0) {
            str2 = wxaLiteAppWidgetGenLiteAppUuidMessage.page;
        }
        if ((i16 & 4) != 0) {
            str3 = wxaLiteAppWidgetGenLiteAppUuidMessage.path;
        }
        return wxaLiteAppWidgetGenLiteAppUuidMessage.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPage() {
        return this.page;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    public final WxaLiteAppWidgetGenLiteAppUuidMessage copy(String appId, String page, String path) {
        o.g(appId, "appId");
        o.g(page, "page");
        o.g(path, "path");
        return new WxaLiteAppWidgetGenLiteAppUuidMessage(appId, page, path);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WxaLiteAppWidgetGenLiteAppUuidMessage)) {
            return false;
        }
        WxaLiteAppWidgetGenLiteAppUuidMessage wxaLiteAppWidgetGenLiteAppUuidMessage = (WxaLiteAppWidgetGenLiteAppUuidMessage) other;
        return o.b(this.appId, wxaLiteAppWidgetGenLiteAppUuidMessage.appId) && o.b(this.page, wxaLiteAppWidgetGenLiteAppUuidMessage.page) && o.b(this.path, wxaLiteAppWidgetGenLiteAppUuidMessage.path);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getPage() {
        return this.page;
    }

    public final String getPath() {
        return this.path;
    }

    public int hashCode() {
        return (((this.appId.hashCode() * 31) + this.page.hashCode()) * 31) + this.path.hashCode();
    }

    public final List<Object> toList() {
        return c0.i(this.appId, this.page, this.path);
    }

    public String toString() {
        return "WxaLiteAppWidgetGenLiteAppUuidMessage(appId=" + this.appId + ", page=" + this.page + ", path=" + this.path + ')';
    }
}
