package com.tencent.maas.camstudio;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class MJCamGestureRecognizerSettings {
    public MJCamGestureRecognizerSettings(boolean z16, List<o> list) {
    }

    public MJCamGestureRecognizerSettings(boolean z16, int[] iArr) {
        o oVar;
        ArrayList arrayList = new ArrayList();
        for (int i16 : iArr) {
            o[] oVarArrValues = o.values();
            int length = oVarArrValues.length;
            int i17 = 0;
            while (true) {
                if (i17 >= length) {
                    oVar = o.Invalid;
                    break;
                }
                oVar = oVarArrValues[i17];
                if (oVar.f29481d == i16) {
                    break;
                } else {
                    i17++;
                }
            }
            arrayList.add(oVar);
        }
    }
}
