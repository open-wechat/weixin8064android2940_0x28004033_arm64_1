package com.tencent.mm.plugin.finder.viewmodel.component;

import org.json.JSONException;

/* loaded from: classes2.dex */
public final class t1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f127824d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f127825e;

    public t1(u1 u1Var, int i16) {
        this.f127824d = u1Var;
        this.f127825e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        this.f127824d.a(this.f127825e, "FeedLoaderConsumeEnd");
    }
}
