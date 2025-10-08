package i05;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.contact.privacy.FinderBlockListUI;
import java.util.ArrayList;
import java.util.List;
import nt0.n8;

/* loaded from: classes7.dex */
public class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f266014d;

    /* renamed from: e */
    public final /* synthetic */ FinderBlockListUI f266015e;

    public b0(FinderBlockListUI finderBlockListUI, List list) {
        this.f266015e = finderBlockListUI;
        this.f266014d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList();
        FinderBlockListUI finderBlockListUI = this.f266015e;
        finderBlockListUI.B = true;
        for (String str : this.f266014d) {
            if (!x8.K0(str)) {
                d3 d3VarN = ((o3) n8.b().r()).n(str, true);
                FinderContact finderContact = new FinderContact();
                finderContact.setUsername(d3VarN.h1());
                finderContact.setCoverImgUrl(d3VarN.f248412s1);
                arrayList.add(finderContact);
            }
        }
        finderBlockListUI.K = finderBlockListUI.H.j(arrayList, null);
    }
}
