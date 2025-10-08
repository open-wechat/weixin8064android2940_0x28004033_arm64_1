package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.lf5;
import wq4.uf5;

/* loaded from: classes8.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f179321d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f179322e;

    public l0(m0 m0Var, List list) {
        this.f179322e = m0Var;
        this.f179321d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (uf5 uf5Var : this.f179321d) {
            m0 m0Var = this.f179322e;
            String strL = m0Var.L();
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(uf5Var.f411580d);
            LinkedList linkedList = uf5Var.f411581e;
            objArr[1] = x8.L0(linkedList) ? "null" : String.valueOf(linkedList.size());
            m2.j(strL, "resType(%d) responses.size() = %s", objArr);
            if (!x8.L0(linkedList)) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    lf5 lf5Var = (lf5) it.next();
                    int i16 = uf5Var.f411580d;
                    if (lf5Var != null) {
                        m2.j(m0Var.L(), "handleOperation --START--, resType = %d, subType = %d, res.Oper = %d", Integer.valueOf(i16), Integer.valueOf(lf5Var.f404023d), Integer.valueOf(lf5Var.f404026g));
                        if (lf5Var.f404024e != null) {
                            m2.j(m0Var.L(), "resource.Info.FileFlag %d ", Integer.valueOf(lf5Var.f404024e.f409027g));
                        }
                        int i17 = lf5Var.f404026g;
                        if (i17 == 0) {
                            m2.j(m0Var.L(), "just do nothing", null);
                        } else {
                            if ((i17 & 1) > 0) {
                                m2.j(m0Var.L(), "do cache", null);
                                p.c().e(i16, lf5Var, false);
                            }
                            if ((lf5Var.f404026g & 2) > 0) {
                                m2.j(m0Var.L(), "do decrypt", null);
                                p.c().f(i16, lf5Var, false, false);
                            }
                            if ((lf5Var.f404026g & 4) > 0) {
                                m2.j(m0Var.L(), "do delete", null);
                                p.c().g(i16, lf5Var, false);
                            }
                            m2.j(m0Var.L(), "handleOperation --END--, resType = %d, subType = %d, res.Oper = %d", Integer.valueOf(i16), Integer.valueOf(lf5Var.f404023d), Integer.valueOf(lf5Var.f404026g));
                        }
                    }
                }
            }
        }
    }
}
