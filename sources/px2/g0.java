package px2;

import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f331719d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(List list) {
        super(0);
        this.f331719d = list;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("HandOffService", "restore from multiTaskInfoList", null);
        l0.f331755g.clear();
        l0.f331756h.clear();
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f331719d.iterator();
        while (it.hasNext()) {
            HandOff handOffA = qx2.a.f340863a.a((MultiTaskInfo) it.next());
            if (handOffA != null) {
                arrayList.add(handOffA);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            HandOff handOff = (HandOff) it5.next();
            arrayList2.add(new oh5.l(handOff.getKey(), handOff));
        }
        ConcurrentHashMap concurrentHashMap = l0.f331755g;
        ph5.c1.p(arrayList2, concurrentHashMap);
        try {
            j2 j2Var = l0.f331761p;
            Collection collectionValues = concurrentHashMap.values();
            kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
            j2Var.e(collectionValues);
        } catch (Exception e16) {
            m2.n("HandOffService", e16, "restoreFromMultiTaskInfoList fail, exp:%s", e16);
        }
        return oh5.f0.f319900a;
    }
}
