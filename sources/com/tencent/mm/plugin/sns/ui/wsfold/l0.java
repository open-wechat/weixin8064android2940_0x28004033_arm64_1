package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.n2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import rg0.j1;
import wq4.sy5;

/* loaded from: classes4.dex */
public final class l0 extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public long f161542d = -1;

    @Override // qb3.a, qb3.f
    public /* bridge */ /* synthetic */ kotlinx.coroutines.flow.j a(us4.i iVar, Object obj) {
        SnsMethodCalculate.markStartTimeMs("getData", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource");
        kotlinx.coroutines.flow.j jVarA = a(iVar, (qb3.c) obj);
        SnsMethodCalculate.markEndTimeMs("getData", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource");
        return jVarA;
    }

    @Override // qb3.a
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        androidx.lifecycle.c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("getData", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource");
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        Object obj = request.f335201d;
        if (!(obj instanceof Long)) {
            h2 h2VarB = q2.b(0, 0, null, 7, null);
            us4.i.d(scope, null, new i0(request, this, h2VarB, null), 1, null);
            SnsMethodCalculate.markEndTimeMs("getData", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource");
            return h2VarB;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Long");
        long jLongValue = ((Long) obj).longValue();
        SnsMethodCalculate.markStartTimeMs("buildDBCacheResponse", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource");
        qb3.d dVar = new qb3.d(request);
        dVar.f335203b = true;
        n2 n2VarX0 = l4.jd().x0(jLongValue);
        byte[] bArr = n2VarX0 != null ? n2VarX0.field_groupStrcut : null;
        if (bArr != null) {
            try {
                if (!(bArr.length == 0)) {
                    sy5 sy5Var = new sy5();
                    sy5Var.parseFrom(bArr);
                    synchronized (ug0.k.f372755i) {
                        j1.b().c();
                        if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                            throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                        }
                        c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(pz3.g.class);
                    }
                    pz3.f fVar = (pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class);
                    LinkedList snsIds = sy5Var.f410291d;
                    kotlin.jvm.internal.o.f(snsIds, "snsIds");
                    for (Long l16 : ph5.n0.I0(snsIds, Math.min(10, sy5Var.f410291d.size()))) {
                        if (l16 == null || jLongValue != l16.longValue()) {
                            kotlin.jvm.internal.o.d(l16);
                            nz3.p pVarM3 = fVar.M3(l16.longValue());
                            if (pVarM3 != null) {
                                dVar.f335204c.add(new pz3.a(pVarM3, false));
                            }
                        }
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.SnsWsFoldDataUIC", "parse SnsWsGroupStruct fail:%s", e16.getMessage());
            }
        }
        m2.j("MicroMsg.SnsWsFoldDataUIC", "load db count:" + dVar.f335204c.size() + " id:" + ph5.n0.e0(dVar.f335204c, ";", null, null, 0, null, h0.f161523d, 30, null), null);
        SnsMethodCalculate.markEndTimeMs("buildDBCacheResponse", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource");
        h2 h2VarB2 = q2.b(0, 0, null, 7, null);
        us4.i.d(scope, null, new pb3.q0(h2VarB2, dVar, null), 1, null);
        SnsMethodCalculate.markEndTimeMs("getData", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource");
        return h2VarB2;
    }
}
