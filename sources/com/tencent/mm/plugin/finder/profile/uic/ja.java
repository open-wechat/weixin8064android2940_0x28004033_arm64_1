package com.tencent.mm.plugin.finder.profile.uic;

import android.content.res.Resources;
import org.json.JSONException;
import wq4.av0;
import wq4.rv1;

/* loaded from: classes2.dex */
public final class ja extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116991d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja(lb lbVar) {
        super(4);
        this.f116991d = lbVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) throws JSONException, Resources.NotFoundException {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        pp2.ab abVar = (pp2.ab) obj4;
        rj.l lVar = n2.f117144s;
        lb lbVar = this.f116991d;
        j2 j2Var = (j2) lVar.get(lbVar.getUsername());
        if (j2Var == null) {
            j2Var = new j2(0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, Integer.MAX_VALUE, null);
        }
        rv1 rv1Var = null;
        if (abVar != null) {
            com.tencent.mm.modelbase.o oVar = ((g32.t4) abVar).f235727h;
            if (oVar == null) {
                kotlin.jvm.internal.o.o("rr");
                throw null;
            }
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderCreateLiveNoticeResponse");
            rv1Var = (rv1) ((av0) fVar).getCustom(2);
        }
        if (rv1Var != null) {
            rv1 rv1Var2 = j2Var.f116962e;
            if ((rv1Var2 != null ? rv1Var2.getInteger(0) : Integer.MAX_VALUE) > rv1Var.getInteger(0)) {
                j2Var.f116962e = rv1Var;
            }
        }
        lVar.put(lbVar.getUsername(), j2Var);
        lbVar.t4("onSceneEnd:[NetSceneCreateLiveNotice]", "");
        return oh5.f0.f319900a;
    }
}
