package h32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import g32.k3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import wq4.i11;

/* loaded from: classes2.dex */
public final class y extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d */
    public final /* synthetic */ List f258836d;

    /* renamed from: e */
    public final /* synthetic */ b0 f258837e;

    /* renamed from: f */
    public final /* synthetic */ int f258838f;

    /* renamed from: g */
    public final /* synthetic */ boolean f258839g;

    /* renamed from: h */
    public final /* synthetic */ boolean f258840h;

    /* renamed from: i */
    public final /* synthetic */ k3 f258841i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(List list, b0 b0Var, int i16, boolean z16, boolean z17, k3 k3Var) {
        super(5);
        this.f258836d = list;
        this.f258837e = b0Var;
        this.f258838f = i16;
        this.f258839g = z16;
        this.f258840h = z17;
        this.f258841i = k3Var;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        List listJ;
        ArrayList arrayList;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String str = (String) obj3;
        i11 i11Var = (i11) obj4;
        Object objM = j1.u().d().m(y2.USERINFO_FINDER_TIMELINE_HEADER_WORDING_STRING_SYNC, "headWording");
        if (objM instanceof String) {
        }
        Object objM2 = j1.u().d().m(y2.USERINFO_FINDER_TIMELINE_FOOTER_WORDING_STRING_SYNC, "endWording");
        if (objM2 instanceof String) {
        }
        List list = this.f258836d;
        int i16 = this.f258838f;
        b0 b0Var = this.f258837e;
        if (iIntValue == 0 && iIntValue2 == 0) {
            ql3.f.INSTANCE.idkeyStat(1279L, 3L, 1L, false);
            LinkedList list2 = i11Var != null ? i11Var.getList(1) : null;
            kotlin.jvm.internal.o.d(list2);
            LinkedList linkedList = new LinkedList();
            if (list != null) {
                linkedList.addAll(list);
            }
            linkedList.addAll(list2);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj6 : linkedList) {
                if (j42.i0.x((FinderObject) obj6)) {
                    arrayList2.add(obj6);
                }
            }
            dl2.s sVar = dl2.t.f214868a;
            listJ = sVar.j(arrayList2, j42.y.d(b0Var.f258698g), b0Var.f258699h);
            if (i16 != 2) {
                ArrayList arrayList3 = new ArrayList(ph5.d0.q(listJ, 10));
                Iterator it = ((ArrayList) listJ).iterator();
                while (it.hasNext()) {
                    arrayList3.add(dl2.t.f214868a.p((FinderItem) it.next()));
                }
                sVar.m(arrayList3, j42.y.d(b0Var.f258698g), "", this.f258839g);
            }
        } else {
            ql3.f.INSTANCE.idkeyStat(1279L, 4L, 1L, false);
            listJ = null;
        }
        if (listJ != null) {
            arrayList = new ArrayList(ph5.d0.q(listJ, 10));
            Iterator it5 = listJ.iterator();
            while (it5.hasNext()) {
                arrayList.add(dl2.t.f214868a.p((FinderItem) it5.next()));
            }
        } else {
            arrayList = null;
        }
        StringBuilder sb6 = new StringBuilder("[getHistory] tabType=");
        sb6.append(b0Var.f258698g);
        sb6.append(" list ");
        sb6.append(listJ != null ? Integer.valueOf(listJ.size()) : null);
        sb6.append(",isFirstPage=");
        sb6.append(this.f258840h);
        sb6.append(" extraList=");
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        sb6.append(" pullType=");
        sb6.append(i16);
        sb6.append(" continue_flag=");
        sb6.append(i11Var != null ? Integer.valueOf(i11Var.getInteger(3)) : null);
        sb6.append(" errType=");
        sb6.append(iIntValue);
        sb6.append(" errCode=");
        sb6.append(iIntValue2);
        m2.j("Finder.FinderLbsFeedFetcher", sb6.toString(), null);
        com.tencent.mm.plugin.finder.feed.model.e eVar = new com.tencent.mm.plugin.finder.feed.model.e(arrayList, iIntValue, iIntValue2, str);
        eVar.f101936n = i11Var != null ? i11Var.getByteString(2) : null;
        if (iIntValue == 0 && iIntValue2 == 0) {
            eVar.f101930h = i11Var != null ? i11Var.getInteger(3) : 1;
        } else {
            eVar.f101930h = 1;
        }
        this.f258841i.a(eVar, i16);
        return oh5.f0.f319900a;
    }
}
