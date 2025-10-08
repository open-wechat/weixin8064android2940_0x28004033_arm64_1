package eo5;

import android.util.Pair;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dl2.t;
import dz0.w6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;
import ph5.d0;
import pp2.f5;

/* loaded from: classes2.dex */
public final class m extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ List f222556d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(List list) {
        super(1);
        this.f222556d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Boolean boolValueOf;
        ad0.i iVar;
        List remainTidList = (List) obj;
        kotlin.jvm.internal.o.g(remainTidList, "remainTidList");
        HashMap map = new HashMap();
        for (ad0.i iVar2 : this.f222556d) {
            String tid = iVar2.f2500b;
            kotlin.jvm.internal.o.f(tid, "tid");
            map.put(tid, iVar2);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListB = remainTidList.isEmpty() ? null : p.f222559a.b(remainTidList, (rj.l) ((oh5.n) p.f222569k).getValue(), new l(remainTidList));
        if (arrayListB != null) {
            ArrayList arrayList2 = new ArrayList(d0.q(arrayListB, 10));
            Iterator it = arrayListB.iterator();
            while (it.hasNext()) {
                ad0.h hVar = (ad0.h) it.next();
                FinderObject finderObject = new FinderObject();
                byte[] bArr = hVar.f2497b;
                if (bArr == null) {
                    finderObject = null;
                } else {
                    try {
                        finderObject.parseFrom(bArr);
                    } catch (Exception e16) {
                        m2.m("safeParser", "", e16);
                    }
                }
                if (finderObject == null || (iVar = (ad0.i) map.get(hVar.f2496a)) == null) {
                    boolValueOf = null;
                } else {
                    FinderItem finderItemA = FinderItem.Companion.a(finderObject, iVar.f2502d);
                    finderItemA.setFeedSource(iVar.f2504f);
                    finderItemA.m129setUnreadExpiredTimeVKZWuLQ(iVar.f2503e);
                    ((w6) ((f5) n0.c(f5.class))).getClass();
                    boolValueOf = Boolean.valueOf(arrayList.add(Pair.create(hVar.f2496a, t.f214868a.p(finderItemA))));
                }
                arrayList2.add(boolValueOf);
            }
        }
        return arrayList;
    }
}
