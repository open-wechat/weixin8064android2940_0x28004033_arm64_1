package to2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import g32.s2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import wq4.ji2;
import wq4.po2;

/* loaded from: classes2.dex */
public final class o0 implements g32.p2 {

    /* renamed from: a */
    public final /* synthetic */ int f366314a;

    /* renamed from: b */
    public final /* synthetic */ r0 f366315b;

    /* renamed from: c */
    public final /* synthetic */ ji2 f366316c;

    public o0(int i16, r0 r0Var, ji2 ji2Var) {
        this.f366314a = i16;
        this.f366315b = r0Var;
        this.f366316c = ji2Var;
    }

    @Override // g32.p2
    public void a(int i16, int i17, String str, s2 resp, List interceptors) {
        kotlin.jvm.internal.o.g(resp, "resp");
        kotlin.jvm.internal.o.g(interceptors, "interceptors");
        r0 r0Var = this.f366315b;
        if (i16 != 0 || i17 != 0) {
            if (r0.f366345f.contains(Integer.valueOf(i17))) {
                ji2 ji2VarD3 = r0Var.D3();
                ji2VarD3.set(0, Integer.valueOf(kc.e()));
                int integer = this.f366316c.getInteger(1) * 2;
                if (integer < 300) {
                    integer = 300;
                }
                if (integer > 3600) {
                    integer = 3600;
                }
                ji2VarD3.set(1, Integer.valueOf(integer));
                rg0.j1.u().d().x(y2.USERINFO_FINDER_LOCALBACKUP_PREFETCH_DISASTER_INFO_STRING, x8.l(ji2VarD3.toByteArray()));
                return;
            }
            return;
        }
        if (resp.getList(1).isEmpty()) {
            return;
        }
        rg0.j1.u().d().x(y2.USERINFO_FINDER_LOCALBACKUP_PREFETCH_DISASTER_INFO_STRING, "");
        dl2.s sVar = dl2.t.f214868a;
        LinkedList list = resp.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            FinderObject finderObject = (FinderObject) obj;
            kotlin.jvm.internal.o.d(finderObject);
            if (j42.i0.x(finderObject)) {
                arrayList.add(obj);
            }
        }
        int i18 = this.f366314a;
        List listJ = sVar.j(arrayList, j42.y.d(i18), null);
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(listJ, 10));
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            arrayList2.add(dl2.t.f214868a.p((FinderItem) it.next()));
        }
        LinkedList linkedList = new LinkedList(arrayList2);
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            FinderItem feedObject = ((BaseFinderFeed) it5.next()).getFeedObject();
            int iE = kc.e();
            feedObject.m129setUnreadExpiredTimeVKZWuLQ(iE + (((po2) resp.getCustom(17)) != null ? r3.getInteger(34) : 259200));
        }
        r0Var.E3(linkedList, j42.y.b(i18), 1);
    }
}
