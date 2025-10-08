package com.tencent.mm.plugin.appbrand.ui.authrize;

import com.tencent.mm.sdk.event.IEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/authrize/OnWxaAuthorizeScopeModifyEvent;", "Lcom/tencent/mm/sdk/event/IEvent;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class OnWxaAuthorizeScopeModifyEvent extends IEvent {

    /* renamed from: g, reason: collision with root package name */
    public final String f84288g;

    /* renamed from: h, reason: collision with root package name */
    public final List f84289h;

    public OnWxaAuthorizeScopeModifyEvent(String username, List authorizeInfoList) {
        o.g(username, "username");
        o.g(authorizeInfoList, "authorizeInfoList");
        this.f84288g = username;
        this.f84289h = authorizeInfoList;
    }
}
