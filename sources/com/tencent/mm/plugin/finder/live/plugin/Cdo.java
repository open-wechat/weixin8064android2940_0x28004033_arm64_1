package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.m02;

/* renamed from: com.tencent.mm.plugin.finder.live.plugin.do, reason: invalid class name */
/* loaded from: classes3.dex */
public final class Cdo extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f106426d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ no f106427e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z52.h f106428f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qb2.g f106429g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m02 f106430h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cdo(String str, no noVar, z52.h hVar, qb2.g gVar, m02 m02Var) {
        super(3);
        this.f106426d = str;
        this.f106427e = noVar;
        this.f106428f = hVar;
        this.f106429g = gVar;
        this.f106430h = m02Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String str;
        int i16;
        String str2;
        String str3;
        ph5.p0 p0Var;
        ph5.p0 p0Var2;
        int iIntValue = ((Number) obj).intValue();
        String str4 = (String) obj2;
        String str5 = (String) obj3;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftSendPlugin", "doPostGift, giftId:" + this.f106426d + ", cnt:" + iIntValue + ", pkgBatchId:" + str4 + ", pkgDurationId:" + str5, null);
        no noVar = this.f106427e;
        int i17 = !noVar.f107603x ? 0 : 8;
        qb2.dd ddVarV0 = noVar.V0();
        if (ddVarV0 != null) {
            Context context = this.f106427e.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            long j16 = ((zd2.x0) this.f106427e.P0(zd2.x0.class)).f444317q.getLong(0);
            long j17 = ((zd2.x0) this.f106427e.P0(zd2.x0.class)).f444313m;
            String str6 = this.f106426d;
            int iR0 = (int) this.f106428f.R0();
            qb2.g gVar = this.f106429g;
            String str7 = this.f106427e.N;
            com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(this.f106430h.toByteArray());
            cl0 cl0Var = this.f106427e.Y;
            if (cl0Var != null) {
                str3 = str5;
                str = str4;
                ArrayList arrayList = new ArrayList();
                synchronized (cl0Var) {
                    i16 = i17;
                    str2 = str7;
                    com.tencent.mm.sdk.platformtools.m2.j(cl0Var.f106252b, "onBatch prepareSuccList:" + cl0Var.f106254d.size() + ", rawList:" + cl0Var.f106253c.size() + ", prepareJobList:" + cl0Var.f106255e, null);
                    arrayList.addAll(cl0Var.f106254d);
                    arrayList.addAll(cl0Var.f106253c);
                    cl0Var.f106254d.clear();
                    cl0Var.f106253c.clear();
                    Iterator it = cl0Var.f106255e.iterator();
                    ph5.p0 p0Var3 = arrayList;
                    while (it.hasNext()) {
                        ph5.p0 p0Var4 = p0Var3;
                        kotlinx.coroutines.o2.a((kotlinx.coroutines.q2) it.next(), null, 1, null);
                        p0Var3 = p0Var4;
                    }
                    p0Var2 = p0Var3;
                }
                p0Var = p0Var2;
            } else {
                str = str4;
                i16 = i17;
                str2 = str7;
                str3 = str5;
                p0Var = ph5.p0.f327427d;
            }
            ((qb2.e4) ddVarV0).F(context, j16, j17, str6, iIntValue, iR0, gVar, str2, i16, gVarB, p0Var, str, str3, ((zd2.x0) this.f106427e.P0(zd2.x0.class)).f444322v, ((zd2.x0) this.f106427e.P0(zd2.x0.class)).f444314n, this.f106427e.L);
        }
        return oh5.f0.f319900a;
    }
}
