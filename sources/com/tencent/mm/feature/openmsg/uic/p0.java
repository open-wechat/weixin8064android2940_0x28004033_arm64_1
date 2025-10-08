package com.tencent.mm.feature.openmsg.uic;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class p0 extends ob3.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        v60.a aVar;
        ArrayList arrayList;
        ft4.f fVarD3 = D3();
        if (fVarD3 == null || (aVar = (v60.a) fVarD3.getState()) == null) {
            return;
        }
        if (!aVar.f379218f) {
            ft4.f fVarD32 = D3();
            if (fVarD32 != null) {
                s60.c cVar = new s60.c();
                cVar.f352132b = sn0.g0.U0.n(aVar.f379221i, aVar.f379219g);
                m2.j("MicroMsg.OpenMsgInitUIC", "OpenMsgInitAction msgId:" + aVar.f379219g + " talker:" + aVar.f379221i + " msgInfo:" + cVar.f352132b, null);
                fVarD32.v(cVar);
                return;
            }
            return;
        }
        ft4.f fVarD33 = D3();
        if (fVarD33 != null) {
            s60.d dVar = new s60.d();
            dVar.f352133b = new ArrayList();
            List arrayList2 = aVar.f379220h;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                i8 i8VarN = sn0.g0.U0.n(aVar.f379221i, ((Number) it.next()).longValue());
                if (i8VarN != null && (arrayList = dVar.f352133b) != null) {
                    arrayList.add(i8VarN);
                }
            }
            StringBuilder sb6 = new StringBuilder("OpenMsgInitAction is multi select, talker:");
            sb6.append(aVar.f379221i);
            sb6.append(" msgInfo:");
            ArrayList arrayList3 = dVar.f352133b;
            sb6.append(arrayList3 != null ? Integer.valueOf(arrayList3.size()) : null);
            m2.j("MicroMsg.OpenMsgInitUIC", sb6.toString(), null);
            fVarD33.v(dVar);
        }
    }
}
