package v55;

import com.tencent.mm.api.QueryImageData;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class l0 {

    /* renamed from: a */
    public static final l0 f378934a = new l0();

    public final void a(ArrayList customData, ArrayList customListData) {
        yo.d dVar;
        kotlin.jvm.internal.o.g(customData, "customData");
        kotlin.jvm.internal.o.g(customListData, "customListData");
        if ((!customListData.isEmpty()) && kotlin.jvm.internal.o.b(((yo.d) ph5.n0.g0(customListData)).f437952a, "BOTTOM")) {
            eo.l.b(customListData);
        }
        Iterator it = customData.iterator();
        while (it.hasNext()) {
            QueryImageData queryImageData = (QueryImageData) it.next();
            String strD = com.tencent.mm.ui.gridviewheaders.a.e().d(new Date(queryImageData.f50556e), a3.f181960a);
            if (strD == null) {
                strD = "";
            }
            Iterator it5 = customListData.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    dVar = null;
                    break;
                } else {
                    dVar = (yo.d) it5.next();
                    if (kotlin.jvm.internal.o.b(dVar.f437952a, strD)) {
                        break;
                    }
                }
            }
            if (dVar != null) {
                ArrayList arrayList = dVar.f437953b;
                if (arrayList.size() > 0) {
                    int iIndexOf = customListData.indexOf(dVar);
                    customListData.remove(iIndexOf);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.addAll(arrayList);
                    arrayList2.add(queryImageData);
                    customListData.add(iIndexOf, new yo.d(dVar.f437952a, arrayList2));
                }
            } else {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(queryImageData);
                customListData.add(new yo.d(strD, arrayList3));
            }
        }
    }
}
