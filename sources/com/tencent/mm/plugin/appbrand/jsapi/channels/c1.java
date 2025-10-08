package com.tencent.mm.plugin.appbrand.jsapi.channels;

import org.json.JSONObject;
import pp2.m4;

/* loaded from: classes8.dex */
public final class c1 implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e1 f75702a;

    public c1(e1 e1Var) {
        this.f75702a = e1Var;
    }

    @Override // pp2.m4
    public void a(Object obj) {
        Integer num = (Integer) obj;
        a1 a1Var = OpenFinderFeedResult.CREATOR;
        kotlin.jvm.internal.o.d(num);
        int iIntValue = num.intValue();
        a1Var.getClass();
        this.f75702a.finishProcess(new OpenFinderFeedResult(l1.f75719f, iIntValue, new JSONObject()));
    }
}
