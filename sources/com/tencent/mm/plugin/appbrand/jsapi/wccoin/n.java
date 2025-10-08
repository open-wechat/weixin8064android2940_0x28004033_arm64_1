package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.oi3;

/* loaded from: classes.dex */
public final class n implements af4.o {

    /* renamed from: a */
    public final /* synthetic */ o f78845a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f78846b;

    public n(o oVar, com.tencent.mm.ipcinvoker.r rVar) {
        this.f78845a = oVar;
        this.f78846b = rVar;
    }

    @Override // af4.o
    public void a(int i16, int i17, String str) {
        m2.j(this.f78845a.f78847d, "[WeCoin] getWeCoinBalance onFailed,errorType:" + i16 + ",errorCode:" + i17 + ",msg:" + str, null);
        this.f78846b.a(new IPCLong(-1L));
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        oi3 data = (oi3) obj;
        kotlin.jvm.internal.o.g(data, "data");
        m2.j(this.f78845a.f78847d, "[WeCoin] getWeCoinBalance onSuccess,data:" + data, null);
        this.f78846b.a(new IPCLong(data.f406582d));
    }
}
