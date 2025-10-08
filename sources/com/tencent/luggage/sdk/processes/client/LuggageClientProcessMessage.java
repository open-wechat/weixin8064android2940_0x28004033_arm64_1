package com.tencent.luggage.sdk.processes.client;

import android.os.Parcelable;
import ge.n;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/luggage/sdk/processes/client/LuggageClientProcessMessage;", "Lge/n;", "RUNTIME", "Landroid/os/Parcelable;", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public abstract class LuggageClientProcessMessage<RUNTIME extends n> implements Parcelable {

    /* renamed from: d */
    public final String f29152d;

    public LuggageClientProcessMessage(String appId) {
        o.g(appId, "appId");
        this.f29152d = appId;
    }

    /* renamed from: a, reason: from getter */
    public String getF83841e() {
        return this.f29152d;
    }

    public abstract void b(n nVar);
}
