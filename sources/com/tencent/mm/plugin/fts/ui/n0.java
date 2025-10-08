package com.tencent.mm.plugin.fts.ui;

import com.tencent.mm.plugin.fts.ui.FTSBaseMainUI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f129811a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final List f129812b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public boolean f129813c = false;

    public n0(FTSBaseMainUI fTSBaseMainUI, FTSBaseMainUI.AnonymousClass1 anonymousClass1) {
    }

    public void a(k2 k2Var, js2.g gVar) {
        if (k2Var != null) {
            boolean z16 = gVar instanceof rs2.b1;
            if (z16) {
                k2Var.f129797a = 256;
            }
            ((ArrayList) this.f129811a).add(k2Var);
            if (z16) {
                d(k2Var, true);
            } else if (k2Var.f129797a == 16384) {
                d(k2Var, false);
            } else {
                c(k2Var);
            }
        }
    }

    public Boolean b() {
        List list = this.f129811a;
        if (list == null || ((ArrayList) list).isEmpty()) {
            return null;
        }
        int i16 = ((k2) ((ArrayList) list).get(0)).f129797a;
        return Boolean.valueOf(i16 == 256 || i16 == 16384);
    }

    public void c(k2 k2Var) {
        Boolean boolB = b();
        Iterator it = ((ArrayList) this.f129812b).iterator();
        while (it.hasNext()) {
            try {
                ((p0) it.next()).a(k2Var, true, this.f129813c, boolB, false, ((ArrayList) this.f129811a).isEmpty());
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FTS.FTSMainUI", "notifyAdapterAdded error", e16);
            }
        }
    }

    public void d(k2 k2Var, boolean z16) {
        Boolean boolB = b();
        Iterator it = ((ArrayList) this.f129812b).iterator();
        while (it.hasNext()) {
            try {
                ((p0) it.next()).a(k2Var, z16, this.f129813c, boolB, true, ((ArrayList) this.f129811a).isEmpty());
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FTS.FTSMainUI", "notifyRelevantSearchAdded error", e16);
            }
        }
    }
}
