package com.tencent.mapsdk.internal;

import com.tencent.map.sdk.utilities.visualization.BaseOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.heatmap.GradientVectorOverlayProvider;
import com.tencent.map.tools.json.JsonUtils;
import com.tencent.mapsdk.internal.el;
import com.tencent.mapsdk.internal.en;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class sg implements se {
    @Override // com.tencent.mapsdk.internal.se
    public final el a(el elVar, String str) {
        return elVar;
    }

    @Override // com.tencent.mapsdk.internal.se
    public final el a(byte[] bArr) {
        return (el) JsonUtils.parseToModel(new String(bArr), en.class, new Object[0]);
    }

    @Override // com.tencent.mapsdk.internal.se
    public final BaseOverlayProvider a(el elVar) {
        el.c.d dVar;
        if (!(elVar instanceof en) || !elVar.c()) {
            return null;
        }
        en enVar = (en) elVar;
        GradientVectorOverlayProvider gradientVectorOverlayProvider = new GradientVectorOverlayProvider();
        ArrayList arrayList = new ArrayList();
        for (el.a.C0029a.AbstractC0030a abstractC0030a : enVar.f30780a.f30732c.f30734b) {
            if (abstractC0030a instanceof el.a.C0029a.e) {
                arrayList.addAll(((el.a.C0029a.e) abstractC0030a).f30748c);
            }
        }
        gradientVectorOverlayProvider.weightedData(arrayList);
        int size = enVar.f30780a.f30781a.f30782a.f30789a.f30793a.f30791b.f30764b.size();
        int[] iArr = new int[size];
        for (int i16 = 0; i16 < size; i16++) {
            iArr[i16] = enVar.f30780a.f30781a.f30782a.f30789a.f30793a.f30791b.f30764b.get(i16).intValue();
        }
        float[] fArr = new float[enVar.f30780a.f30781a.f30782a.f30789a.f30793a.f30791b.f30763a.size()];
        for (int i17 = 0; i17 < size; i17++) {
            fArr[i17] = enVar.f30780a.f30781a.f30782a.f30789a.f30793a.f30791b.f30763a.get(i17).floatValue();
        }
        gradientVectorOverlayProvider.gradient(iArr, fArr);
        gradientVectorOverlayProvider.radius(enVar.f30780a.f30781a.f30782a.f30789a.f30793a.f30790a);
        gradientVectorOverlayProvider.setMaxHeight(enVar.f30780a.f30781a.f30783b.f30787d.get(1).floatValue());
        en.a.C0036a.C0037a c0037a = enVar.f30780a.f30781a.f30783b;
        gradientVectorOverlayProvider.setIntensityRange((float) c0037a.f30785b, (float) c0037a.f30784a);
        en.a.C0036a.C0037a c0037a2 = enVar.f30780a.f30781a.f30783b;
        gradientVectorOverlayProvider.zoomRange(c0037a2.f30758k, c0037a2.f30757j);
        gradientVectorOverlayProvider.zIndex(enVar.f30780a.f30781a.f30783b.f30754g);
        gradientVectorOverlayProvider.displayLevel(enVar.f30780a.f30781a.f30783b.f30753f);
        gradientVectorOverlayProvider.enable3D(enVar.f30780a.f30781a.f30783b.f30786c);
        gradientVectorOverlayProvider.opacity((float) enVar.f30780a.f30781a.f30783b.f30756i);
        gradientVectorOverlayProvider.visibility(!enVar.f30780a.f30781a.f30783b.f30755h);
        en.a.C0036a c0036a = enVar.f30780a.f30781a;
        if (c0036a.f30783b.f30788e && (dVar = c0036a.f30782a.f30789a.f30793a.f30792c) != null) {
            gradientVectorOverlayProvider.setAnimateDuration((int) (dVar.f30762c * 1000.0d));
        } else {
            gradientVectorOverlayProvider.setAnimateDuration(0);
        }
        return gradientVectorOverlayProvider;
    }
}
