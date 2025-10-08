package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import wq4.ns0;
import wq4.w92;

/* loaded from: classes2.dex */
public final class bo implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gp f100533d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f100534e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f100535f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f100536g;

    public bo(gp gpVar, boolean z16, BaseFinderFeed baseFinderFeed, c75.s0 s0Var) {
        this.f100533d = gpVar;
        this.f100534e = z16;
        this.f100535f = baseFinderFeed;
        this.f100536g = s0Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        w92 req = (w92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        boolean z16 = this.f100534e;
        gp gpVar = this.f100533d;
        if (integer == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(gpVar.f100974r, "modifyFeedBullet: isClose = " + z16 + ", success", null);
            ah0.v.V(new ao(z16, this.f100535f, gpVar, this.f100536g));
            tw4.u7.makeText(gpVar.f100963d, z16 ? R.string.f47284cv3 : R.string.cwe, 0).show();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(gpVar.f100974r, "modifyFeedBullet: isClose = " + z16 + ", resultCode = " + ret.getInteger(1), null);
        tw4.u7.makeText(gpVar.f100963d, z16 ? R.string.f47283cv2 : R.string.cwd, 0).show();
    }
}
