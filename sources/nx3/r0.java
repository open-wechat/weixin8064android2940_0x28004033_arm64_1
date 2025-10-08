package nx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class r0 extends d0 {
    public final LinkedList F = new LinkedList();
    public int G = 0;
    public boolean H = true;
    public boolean I = false;

    @Override // nx3.d0
    public List a() {
        SnsMethodCalculate.markStartTimeMs("getAllChildrenCompInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageGroupListInfo");
        ArrayList arrayList = new ArrayList(super.a());
        LinkedList linkedList = this.F;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                LinkedList linkedList2 = ((v) it.next()).F;
                if (linkedList2 != null) {
                    arrayList.addAll(linkedList2);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("getAllChildrenCompInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.AdLandingPageGroupListInfo");
        return arrayList;
    }
}
