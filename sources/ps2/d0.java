package ps2;

import com.tencent.mm.repairer.config.fts.RepairerConfigFTSSugCount;
import com.tencent.mm.repairer.config.fts.RepairerConfigNativeRecallDelay;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import v55.c1;
import wq4.h10;
import wq4.ot4;
import wq4.x46;
import wq4.z46;

/* loaded from: classes4.dex */
public final class d0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ e0 f330524a;

    /* renamed from: b */
    public final /* synthetic */ long f330525b;

    /* renamed from: c */
    public final /* synthetic */ String f330526c;

    /* renamed from: d */
    public final /* synthetic */ boolean f330527d;

    /* renamed from: e */
    public final /* synthetic */ boolean f330528e;

    public d0(e0 e0Var, long j16, String str, boolean z16, boolean z17) {
        this.f330524a = e0Var;
        this.f330525b = j16;
        this.f330526c = str;
        this.f330527d = z16;
        this.f330528e = z17;
    }

    @Override // a65.a
    public Object call(Object obj) throws InterruptedException {
        int iG;
        String str;
        LinkedList linkedList;
        z46 z46Var;
        boolean z16;
        ArrayList arrayList;
        boolean z17;
        oh5.f0 f0Var;
        z46 z46Var2;
        h10 h10Var;
        z46 z46Var3;
        h10 h10Var2;
        z46 z46Var4;
        h10 h10Var3;
        z46 z46Var5;
        h10 h10Var4;
        z46 z46Var6;
        h10 h10Var5;
        z46 z46Var7;
        h10 h10Var6;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        e0 e0Var = this.f330524a;
        m2.j(e0Var.f330530d, "[fts][sug] OnPardusSearchSceneEnd " + fVar.f66520a + ' ' + fVar.f66521b + ' ' + fVar.f66522c, null);
        c1 c1Var = c1.f378898a;
        Thread.sleep((long) c1Var.g(new RepairerConfigNativeRecallDelay()));
        long j16 = e0Var.f330531e;
        long j17 = this.f330525b;
        String str2 = this.f330526c;
        boolean z18 = (j16 == j17 && kotlin.jvm.internal.o.b(e0Var.f330532f, str2) && e0Var.f330533g) ? true : this.f330527d;
        ot4 ot4Var = (ot4) fVar.f66523d;
        if (ot4Var == null || (z46Var7 = ot4Var.f406789m) == null || (h10Var6 = z46Var7.f415739g) == null || (iG = h10Var6.f400454f) == 0 || z18) {
            iG = 3;
        }
        if (c1Var.g(new RepairerConfigFTSSugCount()) != 0) {
            iG = c1Var.g(new RepairerConfigFTSSugCount());
        }
        ot4 ot4Var2 = (ot4) fVar.f66523d;
        if (ot4Var2 != null && (z46Var6 = ot4Var2.f406789m) != null && (h10Var5 = z46Var6.f415739g) != null) {
            z18 = h10Var5.f400452d;
        }
        if (ot4Var2 == null || (z46Var5 = ot4Var2.f406789m) == null || (h10Var4 = z46Var5.f415739g) == null || (str = h10Var4.f400453e) == null) {
            str = "";
        }
        StringBuilder sb6 = new StringBuilder("[fts][sug] stickBottom:");
        ot4 ot4Var3 = (ot4) fVar.f66523d;
        sb6.append((ot4Var3 == null || (z46Var4 = ot4Var3.f406789m) == null || (h10Var3 = z46Var4.f415739g) == null) ? null : Boolean.valueOf(h10Var3.f400452d));
        sb6.append(", stickBottomClient:");
        sb6.append(z18);
        sb6.append(", sugTitle:");
        ot4 ot4Var4 = (ot4) fVar.f66523d;
        sb6.append((ot4Var4 == null || (z46Var3 = ot4Var4.f406789m) == null || (h10Var2 = z46Var3.f415739g) == null) ? null : h10Var2.f400453e);
        sb6.append(", recommendNum:");
        ot4 ot4Var5 = (ot4) fVar.f66523d;
        sb6.append((ot4Var5 == null || (z46Var2 = ot4Var5.f406789m) == null || (h10Var = z46Var2.f415739g) == null) ? null : Integer.valueOf(h10Var.f400454f));
        String string = sb6.toString();
        String str3 = e0Var.f330530d;
        m2.j(str3, string, null);
        LinkedList linkedList2 = new LinkedList();
        x46 x46Var = new x46();
        x46Var.f414009d = str2;
        x46Var.f414010e = str2;
        x46Var.f414017o = "<em class=\"highlight\">" + str2 + "</em>";
        linkedList2.add(x46Var);
        int i16 = fVar.f66520a;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (i16 == 0 && fVar.f66521b == 0) {
            ot4 ot4Var6 = (ot4) fVar.f66523d;
            if (ot4Var6 == null || (z46Var = ot4Var6.f406789m) == null) {
                linkedList = linkedList2;
            } else {
                String str4 = this.f330526c;
                long j18 = this.f330525b;
                boolean z19 = this.f330528e;
                StringBuilder sb7 = new StringBuilder("[fts][sug] relatedResults: ");
                LinkedList linkedList3 = z46Var.f415736d;
                if (linkedList3 != null) {
                    z16 = z19;
                    arrayList = new ArrayList(ph5.d0.q(linkedList3, 10));
                    Iterator it = linkedList3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((x46) it.next()).f414009d);
                    }
                } else {
                    z16 = z19;
                    arrayList = null;
                }
                sb7.append(arrayList);
                sb7.append(" ExtInfo:");
                sb7.append(z46Var.f415738f);
                m2.j(str3, sb7.toString(), null);
                LinkedList linkedList4 = z46Var.f415736d;
                if (linkedList4 == null || linkedList4.isEmpty()) {
                    z46Var.f415736d = linkedList2;
                    z17 = true;
                } else {
                    z17 = false;
                }
                ft4.f fVarD3 = e0Var.D3();
                if (fVarD3 != null) {
                    ot4 ot4Var7 = (ot4) fVar.f66523d;
                    String str5 = ot4Var7 != null ? ot4Var7.f406783d : null;
                    String str6 = str5 == null ? "" : str5;
                    LinkedList linkedList5 = z46Var.f415736d;
                    if (linkedList5 == null) {
                        linkedList5 = new LinkedList();
                    }
                    LinkedList linkedList6 = linkedList5;
                    String str7 = z46Var.f415738f;
                    if (str7 == null) {
                        str7 = "";
                    }
                    linkedList = linkedList2;
                    fVarD3.v(new tc0.c(str4, j18, str6, 0, linkedList6, z18, str7, str, iG, z16, z17));
                    f0Var = f0Var2;
                } else {
                    linkedList = linkedList2;
                    f0Var = null;
                }
                if (f0Var == null) {
                }
            }
            String str8 = this.f330526c;
            long j19 = this.f330525b;
            boolean z26 = this.f330528e;
            ft4.f fVarD32 = e0Var.D3();
            if (fVarD32 != null) {
                ot4 ot4Var8 = (ot4) fVar.f66523d;
                String str9 = ot4Var8 != null ? ot4Var8.f406783d : null;
                fVarD32.v(new tc0.c(str8, j19, str9 == null ? "" : str9, 0, linkedList, z18, "", str, iG, z26, true));
            }
        } else {
            ft4.f fVarD33 = e0Var.D3();
            if (fVarD33 != null) {
                String str10 = this.f330526c;
                long j26 = this.f330525b;
                ot4 ot4Var9 = (ot4) fVar.f66523d;
                String str11 = ot4Var9 != null ? ot4Var9.f406783d : null;
                fVarD33.v(new tc0.c(str10, j26, str11 == null ? "" : str11, fVar.f66521b, linkedList2, z18, "", str, iG, this.f330528e, false));
            }
        }
        e0Var.f330534h = null;
        return f0Var2;
    }
}
