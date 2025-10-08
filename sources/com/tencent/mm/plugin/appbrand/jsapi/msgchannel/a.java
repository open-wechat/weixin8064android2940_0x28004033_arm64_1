package com.tencent.mm.plugin.appbrand.jsapi.msgchannel;

import com.tencent.luggage.sdk.processes.s;
import di5.l;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class a extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ String f77431d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f77432e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, ArrayList arrayList) {
        super(1);
        this.f77431d = str;
        this.f77432e = arrayList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        s it = (s) obj;
        o.g(it, "it");
        return new AppBrandOnReceiveCacheMsgChannelBatchIPCMessage(this.f77431d, this.f77432e);
    }
}
