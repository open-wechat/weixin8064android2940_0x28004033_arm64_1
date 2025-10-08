package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.finder.convert.lg;
import com.tencent.mm.plugin.finder.convert.mg;
import com.tencent.mm.plugin.finder.convert.qg;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import pp2.p4;
import sf2.g1;
import sf2.j5;
import wq4.g32;
import wq4.h32;
import wq4.jp1;
import wq4.kd;
import wq4.oh5;

/* loaded from: classes2.dex */
public final class g0 extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final String f267322t;

    /* renamed from: u, reason: collision with root package name */
    public final p4 f267323u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(com.tencent.mm.protobuf.g gVar, int i16, float f16, float f17, p4 callback) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f267322t = "Finder.CgiFinderLiveStream";
        this.f267323u = callback;
        g32 g32Var = new g32();
        g32Var.set(2, gVar);
        g32Var.set(3, Integer.valueOf(i16));
        g32Var.set(4, Float.valueOf(f16));
        g32Var.set(5, Float.valueOf(f17));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = g32Var;
        h32 h32Var = new h32();
        h32Var.set(0, new kd());
        kd kdVar = (kd) h32Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = h32Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivestream";
        lVar.f66577d = 4151;
        k(lVar.a());
        m2.j("Finder.CgiFinderLiveStream", "CgiFinderLiveStream init " + g32Var.getInteger(3) + ',' + g32Var.getByteString(2), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        ArrayList arrayList;
        ArrayList arrayListI;
        jp1 liveInfo;
        h32 resp = (h32) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267322t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        mg mgVar = (mg) this.f267323u;
        mgVar.getClass();
        qg qgVar = mgVar.f98336a;
        qgVar.f98650m = false;
        if (i16 != 0 || i17 != 0) {
            qg.n(qgVar);
            m2.j("FinderFeedLiveListConvert", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + '}', null);
            return;
        }
        qg.n(qgVar);
        m2.j("FinderFeedLiveListConvert", "before merge live list:" + qgVar.f98649i, null);
        g1 g1Var = qgVar.f98649i;
        g1Var.getClass();
        LinkedList list = resp.getList(1);
        m2.j("FinderFeedLiveList", "merge remote list size:" + list.size(), null);
        g1Var.f355362d = resp.getByteString(2);
        g1Var.f355365g = resp.getInteger(3) > 0;
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = g1Var.f355363e;
            if (!zHasNext) {
                break;
            }
            FinderObject finderObject = (FinderObject) it.next();
            Iterator it5 = arrayList.iterator();
            int i18 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    i18 = -1;
                    break;
                } else {
                    if (((j5) it5.next()).getItemId() == finderObject.getId()) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
            Iterator it6 = linkedList.iterator();
            int i19 = 0;
            while (true) {
                if (!it6.hasNext()) {
                    i19 = -1;
                    break;
                } else {
                    if (((FinderObject) it6.next()).getId() == finderObject.getId()) {
                        break;
                    } else {
                        i19++;
                    }
                }
            }
            if (i18 == -1 && i19 == -1 && qd2.a.f335566a.t(finderObject)) {
                linkedList.add(finderObject);
            } else {
                StringBuilder sb6 = new StringBuilder("merge live list feed:");
                sb6.append((finderObject == null || (liveInfo = finderObject.getLiveInfo()) == null) ? 0L : liveInfo.getLong(0));
                sb6.append(',');
                sb6.append(finderObject.getNickname());
                sb6.append(" exist!");
                m2.j("FinderFeedLiveList", sb6.toString(), null);
            }
        }
        if (linkedList.size() > 0) {
            arrayListI = g1Var.i(linkedList);
            arrayList.addAll(arrayListI);
            g1Var.k();
            g1Var.g();
        } else {
            arrayListI = null;
        }
        if (!(arrayListI == null || arrayListI.isEmpty())) {
            ah0.v.V(new lg(qgVar, arrayListI));
        }
        qg.n(qgVar);
        m2.j("FinderFeedLiveListConvert", "after merge live list:" + qgVar.f98649i, null);
    }
}
