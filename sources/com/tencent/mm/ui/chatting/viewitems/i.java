package com.tencent.mm.ui.chatting.viewitems;

import org.json.JSONException;
import org.json.JSONObject;
import wq4.a21;
import wq4.hj0;
import wq4.s12;

/* loaded from: classes9.dex */
public final class i extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ j f191446d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191447e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, com.tencent.mm.storage.i8 i8Var) {
        super(2);
        this.f191446d = jVar;
        this.f191447e = i8Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        pp2.c cVar;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jLongValue = ((Number) obj2).longValue();
        j jVar = this.f191446d;
        if (zBooleanValue) {
            jVar.f191534u = nt0.kc.c();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("BaseChattingItemAppMsgFinderLiveFeed", "onViewExposedListener false, cancel it", null);
            kotlinx.coroutines.q2 q2Var = jVar.f191533t;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            long j16 = jVar.f191534u;
            com.tencent.mm.storage.i8 i8Var = this.f191447e;
            rn0.q qVarU = rn0.q.u(i8Var.X1());
            s12 s12Var = (qVarU == null || (cVar = (pp2.c) qVarU.x(pp2.c.class)) == null) ? null : cVar.f329411b;
            if (s12Var != null) {
                a21 a21VarQc = ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).qc(ah0.v.Y(s12Var.getString(0)));
                if (a21VarQc != null && a21VarQc.getBoolean(26)) {
                    com.tencent.mm.sdk.platformtools.m2.j("ChatingItemAppMsgFinderLiveFeed", "reportExtReport: server close expose ext report, feedId=" + s12Var.getString(2) + ", liveId=" + s12Var.getString(0), null);
                } else {
                    hj0 hj0Var = new hj0();
                    hj0Var.set(0, Long.valueOf(ah0.v.Y(s12Var.getString(2))));
                    hj0Var.set(1, s12Var.getString(1));
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("feedActionType", 117);
                    jSONObject.put("value", j16);
                    jSONObject.put("duration", jLongValue);
                    jSONObject.put("AutoPlayDuration", 0);
                    jSONObject.put("GMsgID", ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).ic(i8Var.P0(), zu4.o.c(i8Var), zu4.o.b(i8Var), i8Var.getCreateTime()));
                    nx4.c cVar2 = jVar.f191537x;
                    jSONObject.put("EntranceScene", cVar2 != null && cVar2.A() ? 3 : 2);
                    nx4.c cVar3 = jVar.f191537x;
                    if (cVar3 != null && cVar3.A()) {
                        nx4.c cVar4 = jVar.f191537x;
                        String strV = cVar4 != null ? cVar4.v() : null;
                        if (strV == null) {
                            strV = "";
                        }
                        jSONObject.put("share_chatroom", strV);
                    }
                    hj0Var.set(3, jSONObject.toString());
                    ((j00.m) ((m00.h0) bv4.n0.c(m00.h0.class))).da(null, 18054, hj0Var);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
