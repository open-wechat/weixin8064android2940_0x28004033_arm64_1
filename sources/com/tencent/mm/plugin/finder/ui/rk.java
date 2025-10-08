package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class rk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zk f122053d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk(zk zkVar) {
        super(0);
        this.f122053d = zkVar;
    }

    @Override // di5.a
    public Object invoke() {
        DataBuffer dataListJustForAdapter;
        boolean zA = j42.e.a();
        zk zkVar = this.f122053d;
        com.tencent.mm.sdk.platformtools.m2.j(zkVar.V, "PersonalizedUpdate " + zA, null);
        if (zA) {
            BaseFeedLoader baseFeedLoader = zkVar.f101244s;
            if (baseFeedLoader != null && (dataListJustForAdapter = baseFeedLoader.getDataListJustForAdapter()) != null) {
                k32.q qVar = k32.q.f286040e;
                MMActivity mMActivity = zkVar.f101370d;
                com.tencent.mm.plugin.finder.feed.r0 r0Var = zkVar.f101373g;
                if (qVar.t(mMActivity, r0Var != null ? r0Var.l() : null, dataListJustForAdapter, null, 0)) {
                    zkVar.f122334u1 = true;
                }
            }
            zkVar.f122334u1 = false;
        }
        return oh5.f0.f319900a;
    }
}
