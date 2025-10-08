package oz2;

import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class w1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ContactLabelManagerUI f323460d;

    public w1(ContactLabelManagerUI contactLabelManagerUI) {
        this.f323460d = contactLabelManagerUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        ContactLabelManagerUI contactLabelManagerUI = this.f323460d;
        HashSet hashSet2 = contactLabelManagerUI.H;
        if (hashSet2 != null && hashSet2.size() > 0) {
            Iterator it = contactLabelManagerUI.H.iterator();
            while (it.hasNext()) {
                arrayList.add((String) it.next());
            }
        }
        HashMap mapS6 = contactLabelManagerUI.S6(arrayList, false);
        if (mapS6.size() > 0) {
            Iterator it5 = mapS6.keySet().iterator();
            if (it5.hasNext()) {
                for (String str : (List) mapS6.get((Integer) it5.next())) {
                    if (!com.tencent.mm.storage.d3.G3(str)) {
                        hashSet.add(str);
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.x3.h(new v1(this, hashSet));
    }
}
