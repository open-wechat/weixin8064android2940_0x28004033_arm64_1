package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes2.dex */
public final class gl implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kl f100956d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f100957e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f100958f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f100959g;

    public gl(kl klVar, boolean z16, BaseFinderFeed baseFinderFeed, c75.s0 s0Var) {
        this.f100956d = klVar;
        this.f100957e = z16;
        this.f100958f = baseFinderFeed;
        this.f100959g = s0Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        boolean z16 = this.f100957e;
        kl klVar = this.f100956d;
        if (integer == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(klVar.f101243r, "modifyFeedBullet: isClose = " + z16 + ", success", null);
            ah0.v.V(new fl(z16, this.f100958f, klVar, this.f100959g));
            tw4.u7.makeText(klVar.f101370d, z16 ? R.string.f47284cv3 : R.string.cwe, 0).show();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(klVar.f101243r, "modifyFeedBullet: isClose = " + z16 + ", resultCode = " + ret.getInteger(1), null);
        tw4.u7.makeText(klVar.f101370d, z16 ? R.string.f47283cv2 : R.string.cwd, 0).show();
    }
}
