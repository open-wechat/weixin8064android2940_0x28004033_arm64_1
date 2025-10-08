package lz0;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.w1;

/* loaded from: classes4.dex */
public class e extends y55.d {

    /* renamed from: a */
    public final /* synthetic */ g f301436a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar) {
        super(gVar);
        this.f301436a = gVar;
    }

    @Override // y55.d
    public Object a() {
        g gVar = this.f301436a;
        int iA = gVar.f430116o.a("enter_scene", 1);
        int iA2 = gVar.f430116o.a("group_solitatire_flag", 0);
        Bundle bundle = gVar.f430116o.f12834a;
        ArrayList<String> stringArrayList = bundle == null ? null : bundle.getStringArrayList("oldAmountData");
        m2.j("MicroMsg.LaunchAAByPersonAmountSelectInteractor", "getSelectMembers scene:%s oldDataList: %s", Integer.valueOf(iA), stringArrayList);
        f fVar = new f(gVar);
        if (stringArrayList != null) {
            try {
                if (stringArrayList.size() > 0) {
                    Iterator<String> it = stringArrayList.iterator();
                    while (it.hasNext()) {
                        String[] strArrSplit = it.next().split(",");
                        if (strArrSplit != null && strArrSplit.length == 2) {
                            fVar.f301438b.put(strArrSplit[0], Double.valueOf(x8.F(strArrSplit[1], 0.0d)));
                        }
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.LaunchAAByPersonAmountSelectInteractor", "getSelectMembers parse old data error: %s", e16.getMessage());
            }
        }
        if (iA == 6) {
            Bundle bundle2 = gVar.f430116o.f12834a;
            ArrayList<String> stringArrayList2 = bundle2 != null ? bundle2.getStringArrayList("third_party_usernamelist") : null;
            if (stringArrayList2 != null && stringArrayList2.size() > 0) {
                fVar.f301437a = new ArrayList();
                Iterator<String> it5 = stringArrayList2.iterator();
                while (it5.hasNext()) {
                    fVar.f301437a.add(it5.next());
                }
            }
        } else {
            if (iA2 == 1) {
                Bundle bundle3 = gVar.f430116o.f12834a;
                fVar.f301437a = bundle3 == null ? null : bundle3.getStringArrayList("group_solitatire_username_list");
                Bundle bundle4 = gVar.f430116o.f12834a;
                fVar.f301439c = bundle4 != null ? bundle4.getStringArrayList("group_solitatire_desc_list") : null;
            } else {
                String strB = gVar.f430116o.b("chatroom");
                if (!x8.K0(strB)) {
                    List listI = iz0.o.i(strB);
                    fVar.f301437a = listI;
                    if (listI.size() > 0) {
                        fVar.f301437a.remove(w1.s());
                    }
                }
            }
        }
        return fVar;
    }
}
