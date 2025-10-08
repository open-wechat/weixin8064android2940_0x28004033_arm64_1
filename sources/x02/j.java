package x02;

import com.tencent.mm.plugin.fav.ui.ob;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.t1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import vz1.d2;

/* loaded from: classes13.dex */
public final class j implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f419166a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f419167b;

    public j(List list, r rVar) {
        this.f419166a = list;
        this.f419167b = rVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            Iterator it = this.f419166a.iterator();
            while (it.hasNext()) {
                m2.j("MicroMsg.FavFinderFilterUI", "[handleMoreFooterDelete] positiveClick remove favItemInfo = " + ((d2) it.next()).field_id, null);
            }
            r rVar = this.f419167b;
            List listF3 = rVar.D3().F3();
            List listE3 = rVar.D3().E3();
            StringBuilder sb6 = new StringBuilder("[handleMoreFooterDelete] selectItems size = ");
            ArrayList arrayList = (ArrayList) listF3;
            sb6.append(arrayList.size());
            sb6.append(", selectIndexs size = ");
            ArrayList arrayList2 = (ArrayList) listE3;
            sb6.append(arrayList2.size());
            m2.j("MicroMsg.FavFinderFilterUI", sb6.toString(), null);
            StringBuilder sb7 = new StringBuilder("[handleMoreFooterDelete] selectItem field_id = ");
            sb7.append(((d2) arrayList.get(0)).field_id);
            sb7.append(", selectItem index = ");
            sb7.append(((Number) arrayList2.get(0)).intValue());
            m2.j("MicroMsg.FavFinderFilterUI", sb7.toString(), null);
            if (arrayList2.isEmpty() || arrayList.isEmpty() || arrayList2.size() != arrayList.size()) {
                m2.e("MicroMsg.FavFinderFilterUI", "[handleMoreFooterDelete] selectIndex size or selectItem size error, undo delete", null);
                rVar.f419179f.invoke(14);
                return;
            }
            int size = arrayList2.size();
            for (int i16 = 0; i16 < size; i16++) {
                m2.j("MicroMsg.FavFinderFilterUI", "[handleMoreFooterDelete] removeFavItemInfoList selectItem field_id = " + ((d2) arrayList.get(i16)).field_id + ", selectItem index = " + ((Number) arrayList2.get(i16)).intValue(), null);
            }
            d dVarD3 = rVar.D3();
            ob.a(dVarD3.getContext(), dVarD3.F3(), new b(dVarD3, new i(rVar)), 25);
        }
    }
}
