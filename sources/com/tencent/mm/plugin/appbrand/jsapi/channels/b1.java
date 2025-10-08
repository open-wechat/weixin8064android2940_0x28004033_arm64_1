package com.tencent.mm.plugin.appbrand.jsapi.channels;

import org.json.JSONObject;
import pp2.m4;

/* loaded from: classes8.dex */
public final class b1 implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f75699a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e1 f75700b;

    public b1(boolean z16, e1 e1Var) {
        this.f75699a = z16;
        this.f75700b = e1Var;
    }

    @Override // pp2.m4
    public final void a(Object obj) {
        OpenFinderFeedResult.CREATOR.getClass();
        OpenFinderFeedResult openFinderFeedResult = new OpenFinderFeedResult(l1.f75719f, 0, new JSONObject());
        boolean z16 = this.f75699a;
        e1 e1Var = this.f75700b;
        if (z16) {
            e1Var.sendResult(openFinderFeedResult);
        } else {
            e1Var.finishProcess(openFinderFeedResult);
        }
    }
}
