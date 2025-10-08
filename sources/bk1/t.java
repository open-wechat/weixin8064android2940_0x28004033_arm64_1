package bk1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.brandservice.ui.base.BrandServiceSortView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;
import wq4.im;

/* loaded from: classes7.dex */
public class t implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f16643d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final List f16644e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final List f16645f = new LinkedList();

    public t() {
        j1.d().a(387, this);
        j1.d().g(new b0());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List a(int r8) {
        /*
            r7 = this;
            java.lang.Class<iu.j> r0 = iu.j.class
            r1 = 0
            java.lang.String r2 = "fromList"
            java.util.List r3 = r7.f16645f
            r4 = 1
            if (r8 == 0) goto L4f
            if (r8 == r4) goto L15
            r0 = 2
            if (r8 == r0) goto L11
            goto L8a
        L11:
            java.util.List r3 = r7.f16644e
            goto L8a
        L15:
            kotlin.jvm.internal.o.g(r3, r2)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r2 = r3.iterator()
        L21:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L89
            java.lang.Object r3 = r2.next()
            r5 = r3
            wq4.im r5 = (wq4.im) r5
            vj.o r6 = r5.f401716f
            boolean r6 = r6.V0()
            if (r6 == 0) goto L48
            bv4.m r6 = bv4.n0.c(r0)
            iu.j r6 = (iu.j) r6
            java.lang.String r5 = r5.f401714d
            gu.g2 r6 = (gu.g2) r6
            boolean r5 = r6.fa(r5)
            if (r5 == 0) goto L48
            r5 = r4
            goto L49
        L48:
            r5 = r1
        L49:
            if (r5 == 0) goto L21
            r8.add(r3)
            goto L21
        L4f:
            kotlin.jvm.internal.o.g(r3, r2)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r2 = r3.iterator()
        L5b:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L89
            java.lang.Object r3 = r2.next()
            r5 = r3
            wq4.im r5 = (wq4.im) r5
            vj.o r6 = r5.f401716f
            boolean r6 = r6.Y0()
            if (r6 == 0) goto L82
            bv4.m r6 = bv4.n0.c(r0)
            iu.j r6 = (iu.j) r6
            java.lang.String r5 = r5.f401714d
            gu.g2 r6 = (gu.g2) r6
            boolean r5 = r6.fa(r5)
            if (r5 == 0) goto L82
            r5 = r4
            goto L83
        L82:
            r5 = r1
        L83:
            if (r5 == 0) goto L5b
            r8.add(r3)
            goto L5b
        L89:
            r3 = r8
        L8a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: bk1.t.a(int):java.util.List");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        List<im> list;
        boolean z16;
        m2.s("MicroMsg.BrandService.BrandServiceMgr", "on scene end code(%d, %d)", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 0 && i17 == 0 && n1Var.getType() == 387) {
            LinkedList linkedList = ((b0) n1Var).f16593f;
            if (linkedList == null) {
                m2.e("MicroMsg.BrandService.BrandServiceMgr", "nameList is null.", null);
                return;
            }
            List<im> list2 = this.f16644e;
            if (list2 == null || (list = this.f16645f) == null) {
                m2.e("MicroMsg.BrandService.BrandServiceMgr", "enterpriseItemList or subscribeAndServiceItemList is null.", null);
                return;
            }
            boolean z17 = true;
            if (linkedList.size() == ((LinkedList) list2).size() + ((LinkedList) list).size()) {
                for (im imVar : list2) {
                    if (imVar == null || !linkedList.contains(imVar.f401714d)) {
                        z16 = true;
                        break;
                    }
                }
                z16 = false;
                if (z16) {
                    z17 = z16;
                } else {
                    for (im imVar2 : list) {
                        if (imVar2 == null || !linkedList.contains(imVar2.f401714d)) {
                            break;
                        }
                    }
                    z17 = z16;
                }
            }
            if (z17) {
                Iterator it = this.f16643d.iterator();
                while (it.hasNext()) {
                    ((BrandServiceSortView) ((s) it.next())).i();
                }
            }
        }
    }
}
