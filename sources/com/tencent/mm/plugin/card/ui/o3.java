package com.tencent.mm.plugin.card.ui;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class o3 extends um1.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardNewMsgUI f89722a;

    public o3(CardNewMsgUI cardNewMsgUI) {
        this.f89722a = cardNewMsgUI;
    }

    @Override // um1.p, um1.q
    public void a() {
        fm1.f0 f0VarYa = gm1.t0.ya();
        List list = f0VarYa.f231663b;
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() != 0) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(list);
            for (int i16 = 0; i16 < arrayList2.size(); i16++) {
                gm1.k kVar = (gm1.k) arrayList2.get(i16);
                if (kVar != null) {
                    arrayList.remove(kVar);
                    f0VarYa.c(kVar);
                }
            }
            arrayList2.clear();
        }
        int i17 = CardNewMsgUI.f89516o;
        CardNewMsgUI cardNewMsgUI = this.f89722a;
        cardNewMsgUI.K6();
        cardNewMsgUI.f89518f.f();
    }
}
