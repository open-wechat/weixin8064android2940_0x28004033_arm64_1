package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import wq4.sf2;
import wq4.vf2;

/* loaded from: classes.dex */
public final class u4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f97097d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97098e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q52.u0 f97099f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(Context context, BaseFinderFeed baseFinderFeed, q52.u0 u0Var) {
        super(0);
        this.f97097d = context;
        this.f97098e = baseFinderFeed;
        this.f97099f = u0Var;
    }

    @Override // di5.a
    public Object invoke() {
        sf2 sf2Var;
        m5 m5Var = m5.f96902a;
        Context context = this.f97097d;
        BaseFinderFeed baseFinderFeed = this.f97098e;
        long itemId = baseFinderFeed.getItemId();
        String objectNonceId = baseFinderFeed.getFeedObject().getObjectNonceId();
        vf2 vf2Var = this.f97099f.f333298q;
        if (vf2Var != null) {
            sf2 sf2Var2 = new sf2();
            sf2Var2.getList(0).add(Integer.valueOf(vf2Var.getInteger(0)));
            sf2Var = sf2Var2;
        } else {
            sf2Var = null;
        }
        m5.c(m5Var, context, itemId, null, objectNonceId, sf2Var, new t4(this.f97097d, baseFinderFeed), 4, null);
        return oh5.f0.f319900a;
    }
}
