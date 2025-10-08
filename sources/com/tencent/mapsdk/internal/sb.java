package com.tencent.mapsdk.internal;

import com.tencent.map.sdk.utilities.visualization.BaseOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.aggregation.AggregationOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.aggregation.HoneyCombVectorOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.aggregation.SquareVectorOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.datamodels.WeightedLatLng;
import com.tencent.map.tools.json.JsonUtils;
import com.tencent.mapsdk.internal.eg;
import com.tencent.mapsdk.internal.el;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class sb implements se {
    private static eg b(byte[] bArr) {
        return (eg) JsonUtils.parseToModel(new String(bArr), eg.class, new Object[0]);
    }

    @Override // com.tencent.mapsdk.internal.se
    public final el a(el elVar, String str) {
        return elVar;
    }

    @Override // com.tencent.mapsdk.internal.se
    public final BaseOverlayProvider a(el elVar) {
        el.c.d dVar;
        if (!(elVar instanceof eg) || !elVar.c()) {
            return null;
        }
        eg egVar = (eg) elVar;
        AggregationOverlayProvider honeyCombVectorOverlayProvider = egVar.f30685a.f30686a.f30687a.f30694a.f30700a.f30697c.equals("hexagon") ? new HoneyCombVectorOverlayProvider() : egVar.f30685a.f30686a.f30687a.f30694a.f30700a.f30697c.equals("grid") ? new SquareVectorOverlayProvider() : null;
        if (honeyCombVectorOverlayProvider == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (el.a.C0029a.AbstractC0030a abstractC0030a : egVar.f30685a.f30732c.f30734b) {
            if (abstractC0030a instanceof el.a.C0029a.e) {
                arrayList.addAll(((el.a.C0029a.e) abstractC0030a).f30748c);
            }
        }
        AggregationOverlayProvider aggregationOverlayProviderNodes = honeyCombVectorOverlayProvider.nodes((WeightedLatLng[]) arrayList.toArray(new WeightedLatLng[0]));
        int size = egVar.f30685a.f30686a.f30687a.f30694a.f30700a.f30698d.f30764b.size();
        int[] iArr = new int[size];
        for (int i16 = 0; i16 < size; i16++) {
            iArr[i16] = egVar.f30685a.f30686a.f30687a.f30694a.f30700a.f30698d.f30764b.get(i16).intValue();
        }
        double[] dArr = new double[egVar.f30685a.f30686a.f30687a.f30694a.f30700a.f30698d.f30763a.size()];
        for (int i17 = 0; i17 < size; i17++) {
            dArr[i17] = egVar.f30685a.f30686a.f30687a.f30694a.f30700a.f30698d.f30763a.get(i17).doubleValue();
        }
        aggregationOverlayProviderNodes.colors(iArr, dArr);
        aggregationOverlayProviderNodes.size(egVar.f30685a.f30686a.f30687a.f30694a.f30700a.f30696b);
        aggregationOverlayProviderNodes.gap(egVar.f30685a.f30686a.f30687a.f30694a.f30700a.f30695a);
        aggregationOverlayProviderNodes.setHeightRange(egVar.f30685a.f30686a.f30688b.f30692d.get(0).doubleValue(), egVar.f30685a.f30686a.f30688b.f30692d.get(1).doubleValue());
        eg.a.C0019a.C0020a c0020a = egVar.f30685a.f30686a.f30688b;
        aggregationOverlayProviderNodes.setIntensityRange(c0020a.f30690b, c0020a.f30689a);
        eg.a.C0019a.C0020a c0020a2 = egVar.f30685a.f30686a.f30688b;
        aggregationOverlayProviderNodes.zoomRange(c0020a2.f30758k, c0020a2.f30757j);
        aggregationOverlayProviderNodes.zIndex(egVar.f30685a.f30686a.f30688b.f30754g);
        aggregationOverlayProviderNodes.displayLevel(egVar.f30685a.f30686a.f30688b.f30753f);
        aggregationOverlayProviderNodes.enable3D(egVar.f30685a.f30686a.f30688b.f30691c);
        aggregationOverlayProviderNodes.opacity((float) egVar.f30685a.f30686a.f30688b.f30756i);
        aggregationOverlayProviderNodes.visibility(!egVar.f30685a.f30686a.f30688b.f30755h);
        eg.a.C0019a c0019a = egVar.f30685a.f30686a;
        if (!c0019a.f30688b.f30693e || (dVar = c0019a.f30687a.f30694a.f30700a.f30699e) == null) {
            aggregationOverlayProviderNodes.setAnimateDuration(0);
        } else {
            aggregationOverlayProviderNodes.setAnimateDuration((int) (dVar.f30762c * 1000.0d));
        }
        return aggregationOverlayProviderNodes;
    }

    @Override // com.tencent.mapsdk.internal.se
    public final /* synthetic */ el a(byte[] bArr) {
        return (eg) JsonUtils.parseToModel(new String(bArr), eg.class, new Object[0]);
    }
}
