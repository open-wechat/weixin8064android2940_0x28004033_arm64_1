package dl2;

import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.finder.RedDotManager;
import gf5.po;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import pp2.v8;

/* loaded from: classes9.dex */
public final class f0 implements v8 {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f214836a = oh5.h.a(e0.f214829d);

    @Override // pp2.v8
    public LinkedList a() {
        String strM0 = k12.b.f285577e.m0();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<gf5.o> arrayListRedDotDataByUsername = e().redDotDataByUsername(strM0);
        LinkedList linkedList = new LinkedList();
        kotlin.jvm.internal.o.d(arrayListRedDotDataByUsername);
        Iterator<T> it = arrayListRedDotDataByUsername.iterator();
        while (it.hasNext()) {
            ra raVarB = j42.a.b((gf5.o) it.next());
            if (raVarB != null) {
                linkedList.add(raVarB);
            }
        }
        StringBuilder sb6 = new StringBuilder("queryAll size=");
        sb6.append(arrayListRedDotDataByUsername.size());
        sb6.append(" username=");
        sb6.append(strM0);
        sb6.append(" thread:");
        sb6.append(Thread.currentThread().getName());
        sb6.append(";queryAffTimeCost=");
        sb6.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb6.append(";\t nativeList=");
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            arrayList.add((ra) it5.next());
        }
        sb6.append(arrayList);
        m2.j("FinderRedDotCtrInfoAffStorage", sb6.toString(), null);
        return linkedList;
    }

    @Override // pp2.v8
    public boolean b(ra raVar, boolean z16) {
        po poVarB;
        String str = raVar != null ? raVar.field_tips_uuid : null;
        if (str == null || str.length() == 0) {
            StringBuilder sb6 = new StringBuilder("replace fail,uuid=");
            sb6.append(raVar != null ? raVar.field_tips_uuid : null);
            m2.e("FinderRedDotCtrInfoAffStorage", sb6.toString(), null);
            return false;
        }
        if (raVar == null) {
            return false;
        }
        gf5.o oVarG1 = raVar.G1();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = raVar.field_username;
        StringBuilder sb7 = new StringBuilder("updateOrInsertRedDotInfo ");
        sb7.append((oVarG1 == null || (poVarB = oVarG1.b()) == null) ? null : poVarB.getTipsUuid());
        sb7.append(",finderUsername=");
        sb7.append(str2);
        StringBuilder sb8 = new StringBuilder(sb7.toString());
        if (str2 == null || str2.length() == 0) {
            e().updateOrInsertWXRedDotInfo(oVarG1);
        } else {
            e().updateOrInsertFinderRedDotInfo(str2, oVarG1);
        }
        sb8.append(" time cost = " + (System.currentTimeMillis() - jCurrentTimeMillis));
        m2.j("FinderRedDotCtrInfoAffStorage", sb8.toString(), null);
        return true;
    }

    @Override // pp2.v8
    public boolean c(ra raVar) {
        String str = raVar != null ? raVar.field_tips_uuid : null;
        m2.j("FinderRedDotCtrInfoAffStorage", "delete RedDotInfo uuid=" + str, null);
        if (str == null || str.length() == 0) {
            return false;
        }
        e().disposeRedDotByUuidOnly(str);
        return true;
    }

    @Override // pp2.v8
    public boolean d(LinkedList linkedList) {
        boolean zClearAllRedDotInfo = e().clearAllRedDotInfo();
        m2.j("FinderRedDotCtrInfoAffStorage", "deleteAll " + zClearAllRedDotInfo, null);
        return zClearAllRedDotInfo;
    }

    public final RedDotManager e() {
        return (RedDotManager) ((oh5.n) this.f214836a).getValue();
    }
}
