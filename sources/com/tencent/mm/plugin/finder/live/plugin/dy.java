package com.tencent.mm.plugin.finder.live.plugin;

import java.util.LinkedList;
import wq4.pu1;
import wq4.tu1;
import wq4.tz3;
import wq4.uz3;

/* loaded from: classes3.dex */
public final class dy extends qb2.y8 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ fy f106445b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy(fy fyVar, Class cls) {
        super(cls);
        this.f106445b = fyVar;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) {
        com.tencent.mm.protobuf.g gVar;
        pu1 result = (pu1) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        StringBuilder sb6 = new StringBuilder("onPollingSuccess multistream sequence: ");
        fy fyVar = this.f106445b;
        sb6.append(fyVar.f106682s);
        sb6.append(" op: ");
        sb6.append(result.getInteger(1));
        sb6.append(" resSeq: ");
        sb6.append(result.getLong(0));
        com.tencent.mm.sdk.platformtools.m2.j("MultiStreamPlugin", sb6.toString(), null);
        qb2.p9 p9Var = qb2.nc.f334695h;
        tu1 tu1Var = new tu1();
        tu1Var.set(0, Long.valueOf(fyVar.f106682s));
        p9Var.h(13, tu1Var);
        if (result.getInteger(1) == 0) {
            fyVar.f106682s = result.getLong(0);
            tz3 tz3Var = (tz3) result.getCustom(2);
            if (tz3Var == null || (gVar = tz3Var.f411177m) == null) {
                return;
            }
            com.tencent.mm.protobuf.f from = new uz3().parseFrom(gVar.f181696a);
            uz3 uz3Var = from instanceof uz3 ? (uz3) from : null;
            if (uz3Var != null) {
                StringBuilder sb7 = new StringBuilder("update multistream list: ");
                LinkedList channel_params_desc = uz3Var.f412117g;
                sb7.append(channel_params_desc);
                com.tencent.mm.sdk.platformtools.m2.j("MultiStreamPlugin", sb7.toString(), null);
                kotlin.jvm.internal.o.f(channel_params_desc, "channel_params_desc");
                fy.s1(fyVar, channel_params_desc);
            }
        }
    }
}
