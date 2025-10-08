package com.tencent.pigeon.liteapp;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetSetForbidRightGestureEnableMessage;", "", "appUuid", "", "enable", "", "(JZ)V", "getAppUuid", "()J", "getEnable", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class WxaLiteAppWidgetSetForbidRightGestureEnableMessage {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long appUuid;
    private final boolean enable;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetSetForbidRightGestureEnableMessage$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/liteapp/WxaLiteAppWidgetSetForbidRightGestureEnableMessage;", "list", "", "wxa_lite_app_widget_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final WxaLiteAppWidgetSetForbidRightGestureEnableMessage fromList(List<? extends Object> list) {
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
            o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            return new WxaLiteAppWidgetSetForbidRightGestureEnableMessage(jLongValue, ((Boolean) obj2).booleanValue());
        }
    }

    public WxaLiteAppWidgetSetForbidRightGestureEnableMessage(long j16, boolean z16) {
        this.appUuid = j16;
        this.enable = z16;
    }

    public static /* synthetic */ WxaLiteAppWidgetSetForbidRightGestureEnableMessage copy$default(WxaLiteAppWidgetSetForbidRightGestureEnableMessage wxaLiteAppWidgetSetForbidRightGestureEnableMessage, long j16, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = wxaLiteAppWidgetSetForbidRightGestureEnableMessage.appUuid;
        }
        if ((i16 & 2) != 0) {
            z16 = wxaLiteAppWidgetSetForbidRightGestureEnableMessage.enable;
        }
        return wxaLiteAppWidgetSetForbidRightGestureEnableMessage.copy(j16, z16);
    }

    /* renamed from: component1, reason: from getter */
    public final long getAppUuid() {
        return this.appUuid;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    public final WxaLiteAppWidgetSetForbidRightGestureEnableMessage copy(long appUuid, boolean enable) {
        return new WxaLiteAppWidgetSetForbidRightGestureEnableMessage(appUuid, enable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WxaLiteAppWidgetSetForbidRightGestureEnableMessage)) {
            return false;
        }
        WxaLiteAppWidgetSetForbidRightGestureEnableMessage wxaLiteAppWidgetSetForbidRightGestureEnableMessage = (WxaLiteAppWidgetSetForbidRightGestureEnableMessage) other;
        return this.appUuid == wxaLiteAppWidgetSetForbidRightGestureEnableMessage.appUuid && this.enable == wxaLiteAppWidgetSetForbidRightGestureEnableMessage.enable;
    }

    public final long getAppUuid() {
        return this.appUuid;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public int hashCode() {
        return (Long.hashCode(this.appUuid) * 31) + Boolean.hashCode(this.enable);
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.appUuid), Boolean.valueOf(this.enable));
    }

    public String toString() {
        return "WxaLiteAppWidgetSetForbidRightGestureEnableMessage(appUuid=" + this.appUuid + ", enable=" + this.enable + ')';
    }
}
