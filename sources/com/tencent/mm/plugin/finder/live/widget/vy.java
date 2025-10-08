package com.tencent.mm.plugin.finder.live.widget;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.jp1;

/* loaded from: classes.dex */
public final class vy extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xy f113482d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f113483e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f113484f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f113485g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vy(xy xyVar, int i16, com.tencent.mm.ui.widget.dialog.v1 v1Var, RecyclerView recyclerView) {
        super(1);
        this.f113482d = xyVar;
        this.f113483e = i16;
        this.f113484f = v1Var;
        this.f113485g = recyclerView;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        boolean zC;
        jp1 jp1Var;
        sh0.u uVar;
        jp1 jp1Var2;
        od2.v2 definitionInfo = (od2.v2) obj;
        kotlin.jvm.internal.o.g(definitionInfo, "definitionInfo");
        HashMap map = qb2.da.f334271c;
        xy xyVar = this.f113482d;
        tb2.e eVar = xyVar.f113663c;
        long j16 = 0;
        map.put(Long.valueOf((eVar == null || (jp1Var2 = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q) == null) ? 0L : jp1Var2.getLong(0)), 1);
        vh0.r rVar = definitionInfo.f318632b;
        int i16 = rVar.f381743b;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("element", 1);
        jSONObject.put("sub_element", i16);
        jSONObject.put("sub_type", this.f113483e);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.J1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        ni0.s sVarQ0 = qb2.nc.f334681a.q0();
        if (sVarQ0 == null || (uVar = sVarQ0.G1) == null) {
            zC = false;
        } else {
            tb2.e eVar2 = xyVar.f113663c;
            zC = uVar.c(definitionInfo.f318631a, rVar, definitionInfo.f318633c, eVar2 != null ? ((h62.z) eVar2.a(h62.z.class)).C3() : null);
        }
        xyVar.f113665e = zC;
        if (zC) {
            this.f113484f.o();
            y52.i iVarLd = ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).ld();
            tb2.e eVar3 = xyVar.f113663c;
            if (eVar3 != null && (jp1Var = ((zd2.x0) eVar3.a(zd2.x0.class)).f444317q) != null) {
                j16 = jp1Var.getLong(0);
            }
            iVarLd.O0(j16, rVar.f381743b);
            if (((Boolean) ((oh5.n) xyVar.f113662b).getValue()).booleanValue()) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVideoDefinitionWidget", "modifyVideoDefinition uiStyleNew!", null);
            } else {
                tw4.u7.f(this.f113485g.getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.egt), uy.f113353a);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVideoDefinitionWidget", "modifyVideoDefinition failed!", null);
        }
        return oh5.f0.f319900a;
    }
}
