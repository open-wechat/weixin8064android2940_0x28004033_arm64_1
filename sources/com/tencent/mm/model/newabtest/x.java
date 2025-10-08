package com.tencent.mm.model.newabtest;

import tq4.bg;
import tq4.jg;
import tq4.kg;
import tq4.rh;

/* loaded from: classes11.dex */
public class x implements tf1.j {
    @Override // tf1.j
    public void onAuthResponse(jg jgVar, kg kgVar, boolean z16) {
        if (!z16) {
            if (jgVar == null || jgVar.getSceneStatus() != 16) {
                return;
            }
            d.e();
            return;
        }
        if (jgVar != null && (jgVar instanceof bg) && jgVar.getSceneStatus() == 12) {
            d.e();
        }
    }

    @Override // tf1.j
    public void onRegResponse(rh rhVar, String str, int i16, String str2, String str3, int i17) {
    }
}
