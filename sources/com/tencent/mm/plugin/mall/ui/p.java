package com.tencent.mm.plugin.mall.ui;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.fu4;
import wq4.lb3;

/* loaded from: classes4.dex */
public class p implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MallFunctionSettingsUI f139686a;

    public p(MallFunctionSettingsUI mallFunctionSettingsUI) {
        this.f139686a = mallFunctionSettingsUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        List list;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallFunctionSettingsUI", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b), fVar.f66522c);
        int i16 = fVar.f66520a;
        MallFunctionSettingsUI mallFunctionSettingsUI = this.f139686a;
        if (i16 == 0 && fVar.f66521b == 0) {
            lb3 lb3Var = (lb3) fVar.f66523d;
            int i17 = MallFunctionSettingsUI.f139459p;
            mallFunctionSettingsUI.getClass();
            com.tencent.mm.protobuf.g gVar = lb3Var.f403928e;
            if (gVar != null) {
                mallFunctionSettingsUI.f139462g.setText(gVar.i());
            }
            com.tencent.mm.protobuf.g gVar2 = lb3Var.f403929f;
            if (gVar2 != null) {
                mallFunctionSettingsUI.f139463h.setText(gVar2.i());
            }
            LinkedList linkedList = ((lb3) fVar.f66523d).f403927d;
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                int i18 = -1;
                while (true) {
                    boolean zHasNext = it.hasNext();
                    list = mallFunctionSettingsUI.f139466n;
                    if (!zHasNext) {
                        break;
                    }
                    fu4 fu4Var = (fu4) it.next();
                    if (i18 != fu4Var.f399389i) {
                        s sVar = new s(null);
                        sVar.f139701a = 0;
                        sVar.f139703c = fu4Var.f399390m;
                        ArrayList arrayList = (ArrayList) list;
                        arrayList.add(sVar);
                        if (arrayList.size() - 2 >= 0) {
                            ((s) arrayList.get(arrayList.size() - 2)).f139704d = true;
                        }
                    }
                    s sVar2 = new s(null);
                    sVar2.f139701a = 1;
                    sVar2.f139702b = fu4Var;
                    ((ArrayList) list).add(sVar2);
                    i18 = fu4Var.f399389i;
                }
                ArrayList arrayList2 = (ArrayList) list;
                if (!arrayList2.isEmpty()) {
                    ((s) arrayList2.get(arrayList2.size() - 1)).f139704d = true;
                }
            }
            mallFunctionSettingsUI.f139464i.notifyDataSetChanged();
        } else {
            rf4.j0.c(fVar.f66521b, fVar.f66522c).a(mallFunctionSettingsUI.getContext(), true);
        }
        return null;
    }
}
