package com.tencent.mapsdk.internal;

import com.tencent.map.sdk.utilities.visualization.BaseOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.datamodels.FromToLatLng;
import com.tencent.map.sdk.utilities.visualization.od.ArcLineOverlayProvider;
import com.tencent.map.tools.json.JsonUtils;
import com.tencent.mapsdk.internal.eh;
import com.tencent.mapsdk.internal.el;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class sc implements se {
    @Override // com.tencent.mapsdk.internal.se
    public final el a(el elVar, String str) {
        return elVar;
    }

    @Override // com.tencent.mapsdk.internal.se
    public final el a(byte[] bArr) {
        return (el) JsonUtils.parseToModel(new String(bArr), eh.class, new Object[0]);
    }

    @Override // com.tencent.mapsdk.internal.se
    public final BaseOverlayProvider a(el elVar) {
        if (!(elVar instanceof eh) || !elVar.c()) {
            return null;
        }
        eh ehVar = (eh) elVar;
        ArcLineOverlayProvider arcLineOverlayProvider = new ArcLineOverlayProvider();
        if (ehVar.f30701a.f30732c.f30734b != null) {
            ArrayList arrayList = new ArrayList();
            for (el.a.C0029a.AbstractC0030a abstractC0030a : ehVar.f30701a.f30732c.f30734b) {
                if (abstractC0030a instanceof el.a.C0029a.b) {
                    el.a.C0029a.b bVar = (el.a.C0029a.b) abstractC0030a;
                    arrayList.add(new FromToLatLng(bVar.f30737c.get(0), bVar.f30737c.get(1)));
                }
            }
            arcLineOverlayProvider.data(arrayList);
        }
        el.c.e eVar = ehVar.f30701a.f30702a.f30703a.f30711a.f30718a.f30714c;
        if (eVar != null) {
            int size = eVar.f30764b.size();
            int[] iArr = new int[size];
            for (int i16 = 0; i16 < size; i16++) {
                iArr[i16] = ehVar.f30701a.f30702a.f30703a.f30711a.f30718a.f30714c.f30764b.get(i16).intValue();
            }
            arcLineOverlayProvider.gradient(iArr);
        }
        arcLineOverlayProvider.width(ehVar.f30701a.f30702a.f30703a.f30711a.f30718a.f30712a);
        arcLineOverlayProvider.radian((float) (ehVar.f30701a.f30702a.f30703a.f30711a.f30718a.f30713b * 90.0d));
        eh.a.C0023a.C0024a c0024a = ehVar.f30701a.f30702a.f30704b;
        arcLineOverlayProvider.zoomRange(c0024a.f30758k, c0024a.f30757j);
        arcLineOverlayProvider.zIndex(ehVar.f30701a.f30702a.f30704b.f30754g);
        arcLineOverlayProvider.displayLevel(ehVar.f30701a.f30702a.f30704b.f30753f);
        arcLineOverlayProvider.enable3D(ehVar.f30701a.f30702a.f30704b.f30705a);
        arcLineOverlayProvider.opacity((float) ehVar.f30701a.f30702a.f30704b.f30756i);
        arcLineOverlayProvider.visibility(!ehVar.f30701a.f30702a.f30704b.f30755h);
        eh.a.C0023a.C0024a c0024a2 = ehVar.f30701a.f30702a.f30704b;
        if (c0024a2.f30706b) {
            arcLineOverlayProvider.setAnimateDuration((int) (c0024a2.f30707c.f30710c * 1000.0d));
            arcLineOverlayProvider.setHighlightDuration((int) (ehVar.f30701a.f30702a.f30704b.f30707c.f30708a * 1000.0d));
            arcLineOverlayProvider.animateColor(ehVar.f30701a.f30702a.f30704b.f30707c.f30709b);
        } else {
            arcLineOverlayProvider.setAnimateDuration(0);
        }
        return arcLineOverlayProvider;
    }
}
