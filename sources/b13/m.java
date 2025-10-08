package b13;

import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.mm.autogen.mmdata.rpt.FinishSelectPOIStruct;
import com.tencent.mm.plugin.location.ui.PoiPoint;
import com.tencent.mm.plugin.location.ui.impl.w1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tencentmap.mapsdk.map.TencentMap;

/* loaded from: classes13.dex */
public class m implements TencentMap.OnMarkerClickListener {

    /* renamed from: a */
    public final /* synthetic */ PoiPoint f11020a;

    public m(PoiPoint poiPoint) {
        this.f11020a = poiPoint;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnMarkerClickListener
    public boolean onMarkerClick(Marker marker) {
        m2.j("MicroMsg.PoiPoint", "onClick.", null);
        PoiPoint poiPoint = this.f11020a;
        n nVar = poiPoint.C;
        if (nVar == null) {
            return false;
        }
        o oVar = poiPoint.B;
        com.tencent.mm.plugin.location.ui.impl.r0 r0Var = (com.tencent.mm.plugin.location.ui.impl.r0) nVar;
        o oVar2 = o.SIT;
        if (oVar2 == oVar) {
            w1 w1Var = r0Var.f136217a;
            if (-1 == w1Var.f136259t.f136091f) {
                w1Var.s(true);
            }
            PoiPoint poiPoint2 = w1Var.f136274z1;
            if (poiPoint2 != null && o.STAND == poiPoint2.B) {
                poiPoint2.B = oVar2;
                poiPoint2.f135969q.reverse();
                poiPoint2.f135970r.reverse();
                poiPoint2.f135971s.reverse();
            }
            w1Var.f136239e.getIController().animateTo(poiPoint.getLat(), poiPoint.getLng());
            w1Var.f136274z1 = poiPoint;
            poiPoint.c();
            w1.o(w1Var, poiPoint.getPosition());
            w1Var.f136259t.f136091f = poiPoint.getPosition();
            w1Var.f136259t.notifyDataSetChanged();
            long position = poiPoint.getPosition() + 1;
            FinishSelectPOIStruct finishSelectPOIStruct = w1Var.f136268x0;
            finishSelectPOIStruct.f55273g = position;
            finishSelectPOIStruct.f55272f = 2;
        }
        return true;
    }
}
