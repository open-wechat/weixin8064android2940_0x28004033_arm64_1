package com.tencent.mm.msgsubscription;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestDialogUiData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import uw0.a1;
import uw0.q0;
import uw0.z0;

/* loaded from: classes13.dex */
public final class a {
    public a(i iVar) {
    }

    public final SubscribeMsgRequestDialogUiData a(int i16, List itemsShowOnDialog, boolean z16) {
        o.g(itemsShowOnDialog, "itemsShowOnDialog");
        SubscribeMsgRequestDialogUiData subscribeMsgRequestDialogUiData = new SubscribeMsgRequestDialogUiData();
        subscribeMsgRequestDialogUiData.f67655e = z16 ? 1 : 0;
        int i17 = 1;
        if (i16 != 1) {
            i17 = 3;
            if (i16 != 3) {
                i17 = 2;
            }
        }
        subscribeMsgRequestDialogUiData.f67654d = i17;
        Iterator it = itemsShowOnDialog.iterator();
        while (it.hasNext()) {
            q0 q0Var = (q0) it.next();
            ArrayList arrayList = subscribeMsgRequestDialogUiData.f67656f;
            SubscribeMsgRequestDialogUiData.ItemUiData itemUiData = new SubscribeMsgRequestDialogUiData.ItemUiData();
            String str = q0Var.f376375d;
            o.g(str, "<set-?>");
            itemUiData.f67657d = str;
            itemUiData.f67658e = q0Var.f376372a ? 1 : 0;
            if (q0Var instanceof a1) {
                itemUiData.f67659f = ((a1) q0Var).f376291f;
            } else if (q0Var instanceof z0) {
                itemUiData.f67660g = ((z0) q0Var).f376414e;
            }
            arrayList.add(itemUiData);
        }
        return subscribeMsgRequestDialogUiData;
    }
}
