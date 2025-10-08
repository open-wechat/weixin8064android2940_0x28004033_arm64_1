package bv;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.b4;
import wq4.gp;
import wq4.o3;

/* loaded from: classes7.dex */
public final class f implements ol1.x {
    @Override // ol1.x
    public void Ig(LinkedList linkedList, boolean z16) {
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                gp gpVar = (gp) it.next();
                if (gpVar.f400131e == 1) {
                    o3 o3Var = new o3();
                    o3Var.parseFrom(gpVar.f400132f.f181696a);
                    b4 b4Var = o3Var.f406211d;
                    if (b4Var.f395286g == 10002) {
                        com.tencent.mm.modelbase.p0 p0Var = new com.tencent.mm.modelbase.p0(b4Var, false, false, false);
                        String strG = yy0.j1.g(b4Var.f395287h);
                        if (x8.K0(strG)) {
                            m2.e("MicroMsg.BizMergeNotification", "null msg content", null);
                        } else {
                            kotlin.jvm.internal.o.d(strG);
                            int I = wk5.n0.I(strG, "<appmsg", 0, false, 6, null);
                            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                            if (I != -1) {
                                m2.j("MicroMsg.BizMergeNotification", "msgContent start with <appmsg", null);
                                String strSubstring = strG.substring(I);
                                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                                Map mapC = da.c(strSubstring, "appmsg", null);
                                h0Var.f292782d = mapC;
                                if (mapC == null) {
                                    m2.e("MicroMsg.BizMergeNotification", "XmlParser values is null, msgContent %s", strG);
                                } else if (kotlin.jvm.internal.o.b((String) mapC.get(".appmsg.title"), "bizMergeMsgNotify")) {
                                    rj1.m.a("BrandServiceWorkerThread", new e(h0Var, p0Var), 0L);
                                } else {
                                    m2.j("MicroMsg.BizMergeNotification", "msgContent start with <appmsg, subType is not MM_DATA_SYSCMD_NEWXML_SUBTYPE_BIZ_MERGE_NOTIFY", null);
                                }
                            } else {
                                m2.e("MicroMsg.BizMergeNotification", "msgContent not start with <appmsg", null);
                            }
                        }
                    }
                }
            }
        }
    }
}
