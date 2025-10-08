package g02;

import com.tencent.mm.pluginsdk.model.t1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import vz1.o1;
import vz1.u3;
import wq4.ex;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes13.dex */
public final class f0 extends ug0.g {

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f234590f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f234591g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f234592h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(ug0.o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
        this.f234590f = oh5.h.a(e0.f234587d);
        this.f234591g = oh5.h.a(a0.f234558d);
        this.f234592h = oh5.h.a(new b0(service));
    }

    public final void I3(List list, Map map, tl0 tl0Var, int i16) {
        LinkedList<zk0> linkedList;
        if (tl0Var == null || (linkedList = tl0Var.f410838f) == null) {
            return;
        }
        for (zk0 zk0Var : linkedList) {
            String str = zk0Var.T;
            kotlin.jvm.internal.o.f(str, "getDataId(...)");
            map.put(str, zk0Var);
            if (o1.c0(zk0Var.I)) {
                I3(list, map, zk0Var.f416102p2, i16);
            } else {
                ArrayList<ex> arrayList = new ArrayList();
                if (zk0Var.I != 6) {
                    if (!zk0Var.f416108s1) {
                        ex exVar = new ex();
                        exVar.f398566g = (int) zk0Var.R;
                        exVar.f398564e = zk0Var.M;
                        exVar.f398565f = zk0Var.P;
                        exVar.f398563d = zk0Var.T;
                        exVar.f398568i = zk0Var.f416091l1;
                        exVar.f398567h = i16;
                        exVar.f398569m = 0;
                        arrayList.add(exVar);
                    }
                    if (!zk0Var.f416112u1) {
                        ex exVar2 = new ex();
                        exVar2.f398566g = (int) zk0Var.f416118x0;
                        exVar2.f398564e = zk0Var.X;
                        exVar2.f398565f = zk0Var.Z;
                        exVar2.f398568i = zk0Var.f416091l1;
                        exVar2.f398567h = i16;
                        exVar2.f398563d = "thumb_" + zk0Var.T;
                        exVar2.f398569m = 1;
                        arrayList.add(exVar2);
                    }
                }
                if (!(!arrayList.isEmpty())) {
                    arrayList = null;
                }
                if (arrayList != null) {
                    for (ex exVar3 : arrayList) {
                        StringBuilder sb6 = new StringBuilder("check CDN ");
                        sb6.append(exVar3.f398569m == 1 ? "thumb" : "data");
                        sb6.append(" dataId ");
                        sb6.append(exVar3.f398563d);
                        sb6.append(" dataType ");
                        sb6.append(zk0Var.I);
                        sb6.append(" dataSourceId ");
                        sb6.append(exVar3.f398568i);
                        sb6.append(" DataSourceType ");
                        sb6.append(exVar3.f398567h);
                        sb6.append(" FullSize ");
                        sb6.append(exVar3.f398566g);
                        sb6.append(", FullMd5 ");
                        sb6.append(exVar3.f398564e);
                        sb6.append(", Head256Md5 ");
                        sb6.append(exVar3.f398565f);
                        m2.j("MicroMsg.Fav.FavCheckCdnFSC", sb6.toString(), null);
                    }
                    list.addAll(arrayList);
                }
            }
        }
    }

    public final void J3(tl0 tl0Var) {
        LinkedList linkedList;
        if (tl0Var == null || (linkedList = tl0Var.f410838f) == null) {
            return;
        }
        int i16 = 0;
        for (Object obj : linkedList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            zk0 zk0Var = (zk0) obj;
            if (o1.c0(zk0Var.I)) {
                J3(zk0Var.f416102p2);
                u3 u3Var = (u3) bv4.n0.c(u3.class);
                tl0 tl0Var2 = zk0Var.f416102p2;
                String str = tl0Var2 != null ? tl0Var2.f410846q : null;
                if (str == null) {
                    str = "";
                }
                String str2 = tl0Var2 != null ? tl0Var2.f410848s : null;
                String str3 = str2 != null ? str2 : "";
                if (tl0Var2 == null) {
                    tl0Var2 = new tl0();
                }
                zk0Var.E0(((t1) u3Var).aa(str, str3, tl0Var2, zk0Var.I));
            }
            i16 = i17;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:31|(1:350)|32|33|352|34|35|344|36|37|(1:39)(7:40|346|41|42|54|(0)(0)|(0)(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(11:31|350|32|33|352|34|35|344|36|37|(1:39)(7:40|346|41|42|54|(0)(0)|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x02b4, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x02b6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x02b7, code lost:
    
        r40 = r48;
        r4 = r9;
        r33 = r10;
        r5 = r11;
        r38 = r12;
        r34 = r13;
        r39 = r14;
        r35 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x02c5, code lost:
    
        r9 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x02db, code lost:
    
        r15 = r5;
        r32 = r7;
        r14 = r33;
        r12 = r34;
        r5 = r35;
        r10 = r37;
        r13 = r38;
        r11 = r40;
        r33 = r1;
        r1 = r6;
        r34 = r8;
        r6 = r29;
        r29 = r4;
        r4 = r9;
        r9 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0767  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0812  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x08db  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x08e2  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x08eb  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0915  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x098d  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x09da  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x09ed  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0a0b  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0ada  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0ae1  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0aea  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0b16  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0b84  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0bd1  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0be2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v29, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v29, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v41, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v46 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:199:0x08bb -> B:200:0x08d7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:217:0x096a -> B:218:0x0987). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:244:0x0ab2 -> B:245:0x0ad6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:262:0x0b6c -> B:263:0x0b7e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0282 -> B:346:0x029d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x02f5 -> B:54:0x032d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object K3(vz1.d2 r48, kotlin.coroutines.Continuation r49) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 3554
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g02.f0.K3(vz1.d2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
