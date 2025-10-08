package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.en6;
import wq4.nn6;

/* loaded from: classes13.dex */
public class t1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f140993d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f140994e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f140995f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.o f140996g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u1 f140997h;

    public t1(u1 u1Var, int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        this.f140997h = u1Var;
        this.f140993d = i16;
        this.f140994e = i17;
        this.f140995f = str;
        this.f140996g = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.protobuf.f fVar;
        int i16 = this.f140993d;
        Integer numValueOf = Integer.valueOf(i16);
        int i17 = this.f140994e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "on cgiGetSDKUserInfo result: %d, %d, %s", numValueOf, Integer.valueOf(i17), this.f140995f);
        u1 u1Var = this.f140997h;
        if (i16 != 0 || i17 != 0 || (fVar = this.f140996g.f66621b.f66604a) == null) {
            u1Var.f141027a.f141035e.f141046a.K1 = false;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkService", "hy: cgiGetSDKUserInfo fail, errType:" + i16 + ",errCode:" + i17, null);
            return;
        }
        LinkedList linkedList = ((en6) fVar).f398334d;
        c0 c0Var = u1Var.f141027a.f141035e.f141046a.f140822f;
        c0Var.getClass();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            nn6 nn6Var = (nn6) it.next();
            c0Var.f(nn6Var.f405853d, nn6Var.f405854e, 2);
        }
        v1 v1Var = u1Var.f141027a;
        i4.l(v1Var.f141035e.f141046a, v1Var.f141034d, null);
    }
}
