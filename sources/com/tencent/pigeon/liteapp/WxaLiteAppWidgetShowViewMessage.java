package com.tencent.pigeon.liteapp;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 52\u00020\u0001:\u00015Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000f\u0012\u0006\u0010\u0011\u001a\u00020\n\u00a2\u0006\u0002\u0010\u0012J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\u0011\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000fH\u00c6\u0003J\u0011\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000fH\u00c6\u0003J\t\u0010%\u001a\u00020\nH\u00c6\u0003J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\t\u0010'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\t\u0010+\u001a\u00020\nH\u00c6\u0003J\t\u0010,\u001a\u00020\fH\u00c6\u0003J\t\u0010-\u001a\u00020\u0003H\u00c6\u0003J\u0091\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\nH\u00c6\u0001J\u0013\u0010/\u001a\u00020\f2\b\u00100\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00101\u001a\u000202H\u00d6\u0001J\u000e\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fJ\t\u00104\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001aR\u0011\u0010\u0011\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014\u00a8\u00066"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetShowViewMessage;", "", "appId", "", WxaLiteAppInfo.KEY_PAGE, "query", "referrerInfo", ConstantsKinda.INTENT_LITEAPP_PATH, "signatureKey", "appUuid", "", "isTransparent", "", "sourceType", "enableActions", "", "enableViews", "openId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZLjava/lang/String;Ljava/util/List;Ljava/util/List;J)V", "getAppId", "()Ljava/lang/String;", "getAppUuid", "()J", "getEnableActions", "()Ljava/util/List;", "getEnableViews", "()Z", "getOpenId", "getPage", "getPath", "getQuery", "getReferrerInfo", "getSignatureKey", "getSourceType", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toList", "toString", "Companion", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class WxaLiteAppWidgetShowViewMessage {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String appId;
    private final long appUuid;
    private final List<String> enableActions;
    private final List<String> enableViews;
    private final boolean isTransparent;
    private final long openId;
    private final String page;
    private final String path;
    private final String query;
    private final String referrerInfo;
    private final String signatureKey;
    private final String sourceType;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetShowViewMessage$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetShowViewMessage;", "list", "", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final WxaLiteAppWidgetShowViewMessage fromList(List<? extends Object> list) {
            long jLongValue;
            long jLongValue2;
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            String str2 = (String) obj2;
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.String");
            String str3 = (String) obj3;
            Object obj4 = list.get(3);
            o.e(obj4, "null cannot be cast to non-null type kotlin.String");
            String str4 = (String) obj4;
            Object obj5 = list.get(4);
            o.e(obj5, "null cannot be cast to non-null type kotlin.String");
            String str5 = (String) obj5;
            Object obj6 = list.get(5);
            o.e(obj6, "null cannot be cast to non-null type kotlin.String");
            String str6 = (String) obj6;
            Object obj7 = list.get(6);
            if (obj7 instanceof Integer) {
                jLongValue = ((Number) obj7).intValue();
            } else {
                o.e(obj7, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj7).longValue();
            }
            Object obj8 = list.get(7);
            o.e(obj8, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj8).booleanValue();
            Object obj9 = list.get(8);
            o.e(obj9, "null cannot be cast to non-null type kotlin.String");
            String str7 = (String) obj9;
            Object obj10 = list.get(9);
            o.e(obj10, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String?>");
            List list2 = (List) obj10;
            Object obj11 = list.get(10);
            o.e(obj11, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String?>");
            List list3 = (List) obj11;
            Object obj12 = list.get(11);
            if (obj12 instanceof Integer) {
                jLongValue2 = ((Number) obj12).intValue();
            } else {
                o.e(obj12, "null cannot be cast to non-null type kotlin.Long");
                jLongValue2 = ((Long) obj12).longValue();
            }
            return new WxaLiteAppWidgetShowViewMessage(str, str2, str3, str4, str5, str6, jLongValue, zBooleanValue, str7, list2, list3, jLongValue2);
        }
    }

    public WxaLiteAppWidgetShowViewMessage(String appId, String page, String query, String referrerInfo, String path, String signatureKey, long j16, boolean z16, String sourceType, List<String> enableActions, List<String> enableViews, long j17) {
        o.g(appId, "appId");
        o.g(page, "page");
        o.g(query, "query");
        o.g(referrerInfo, "referrerInfo");
        o.g(path, "path");
        o.g(signatureKey, "signatureKey");
        o.g(sourceType, "sourceType");
        o.g(enableActions, "enableActions");
        o.g(enableViews, "enableViews");
        this.appId = appId;
        this.page = page;
        this.query = query;
        this.referrerInfo = referrerInfo;
        this.path = path;
        this.signatureKey = signatureKey;
        this.appUuid = j16;
        this.isTransparent = z16;
        this.sourceType = sourceType;
        this.enableActions = enableActions;
        this.enableViews = enableViews;
        this.openId = j17;
    }

    /* renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    public final List<String> component10() {
        return this.enableActions;
    }

    public final List<String> component11() {
        return this.enableViews;
    }

    /* renamed from: component12, reason: from getter */
    public final long getOpenId() {
        return this.openId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPage() {
        return this.page;
    }

    /* renamed from: component3, reason: from getter */
    public final String getQuery() {
        return this.query;
    }

    /* renamed from: component4, reason: from getter */
    public final String getReferrerInfo() {
        return this.referrerInfo;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* renamed from: component6, reason: from getter */
    public final String getSignatureKey() {
        return this.signatureKey;
    }

    /* renamed from: component7, reason: from getter */
    public final long getAppUuid() {
        return this.appUuid;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getIsTransparent() {
        return this.isTransparent;
    }

    /* renamed from: component9, reason: from getter */
    public final String getSourceType() {
        return this.sourceType;
    }

    public final WxaLiteAppWidgetShowViewMessage copy(String appId, String page, String query, String referrerInfo, String path, String signatureKey, long appUuid, boolean isTransparent, String sourceType, List<String> enableActions, List<String> enableViews, long openId) {
        o.g(appId, "appId");
        o.g(page, "page");
        o.g(query, "query");
        o.g(referrerInfo, "referrerInfo");
        o.g(path, "path");
        o.g(signatureKey, "signatureKey");
        o.g(sourceType, "sourceType");
        o.g(enableActions, "enableActions");
        o.g(enableViews, "enableViews");
        return new WxaLiteAppWidgetShowViewMessage(appId, page, query, referrerInfo, path, signatureKey, appUuid, isTransparent, sourceType, enableActions, enableViews, openId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WxaLiteAppWidgetShowViewMessage)) {
            return false;
        }
        WxaLiteAppWidgetShowViewMessage wxaLiteAppWidgetShowViewMessage = (WxaLiteAppWidgetShowViewMessage) other;
        return o.b(this.appId, wxaLiteAppWidgetShowViewMessage.appId) && o.b(this.page, wxaLiteAppWidgetShowViewMessage.page) && o.b(this.query, wxaLiteAppWidgetShowViewMessage.query) && o.b(this.referrerInfo, wxaLiteAppWidgetShowViewMessage.referrerInfo) && o.b(this.path, wxaLiteAppWidgetShowViewMessage.path) && o.b(this.signatureKey, wxaLiteAppWidgetShowViewMessage.signatureKey) && this.appUuid == wxaLiteAppWidgetShowViewMessage.appUuid && this.isTransparent == wxaLiteAppWidgetShowViewMessage.isTransparent && o.b(this.sourceType, wxaLiteAppWidgetShowViewMessage.sourceType) && o.b(this.enableActions, wxaLiteAppWidgetShowViewMessage.enableActions) && o.b(this.enableViews, wxaLiteAppWidgetShowViewMessage.enableViews) && this.openId == wxaLiteAppWidgetShowViewMessage.openId;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final long getAppUuid() {
        return this.appUuid;
    }

    public final List<String> getEnableActions() {
        return this.enableActions;
    }

    public final List<String> getEnableViews() {
        return this.enableViews;
    }

    public final long getOpenId() {
        return this.openId;
    }

    public final String getPage() {
        return this.page;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getQuery() {
        return this.query;
    }

    public final String getReferrerInfo() {
        return this.referrerInfo;
    }

    public final String getSignatureKey() {
        return this.signatureKey;
    }

    public final String getSourceType() {
        return this.sourceType;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.appId.hashCode() * 31) + this.page.hashCode()) * 31) + this.query.hashCode()) * 31) + this.referrerInfo.hashCode()) * 31) + this.path.hashCode()) * 31) + this.signatureKey.hashCode()) * 31) + Long.hashCode(this.appUuid)) * 31) + Boolean.hashCode(this.isTransparent)) * 31) + this.sourceType.hashCode()) * 31) + this.enableActions.hashCode()) * 31) + this.enableViews.hashCode()) * 31) + Long.hashCode(this.openId);
    }

    public final boolean isTransparent() {
        return this.isTransparent;
    }

    public final List<Object> toList() {
        return c0.i(this.appId, this.page, this.query, this.referrerInfo, this.path, this.signatureKey, Long.valueOf(this.appUuid), Boolean.valueOf(this.isTransparent), this.sourceType, this.enableActions, this.enableViews, Long.valueOf(this.openId));
    }

    public String toString() {
        return "WxaLiteAppWidgetShowViewMessage(appId=" + this.appId + ", page=" + this.page + ", query=" + this.query + ", referrerInfo=" + this.referrerInfo + ", path=" + this.path + ", signatureKey=" + this.signatureKey + ", appUuid=" + this.appUuid + ", isTransparent=" + this.isTransparent + ", sourceType=" + this.sourceType + ", enableActions=" + this.enableActions + ", enableViews=" + this.enableViews + ", openId=" + this.openId + ')';
    }
}
