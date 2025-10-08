package com.tencent.mm.pluginsdk.res.downloader.model;

import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;

/* loaded from: classes8.dex */
public final class s implements g {

    /* renamed from: a */
    public final q3 f179407a;

    /* renamed from: b */
    public final SparseArray f179408b = new SparseArray();

    /* renamed from: c */
    public final Object f179409c = new Object();

    public s(q3 q3Var) {
        this.f179407a = q3Var;
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.g
    public void a(String str, int i16, int i17) {
        m2.j("MicroMsg.ResDownloader.NetworkEventDispatcher", "dispatchRetry, urlKey = %s, max = %d, count = %d", str, Integer.valueOf(i16), Integer.valueOf(i17));
        l0 l0Var = j0.f179380a;
        n0 n0VarE = l0Var.e(str);
        if (n0VarE != null) {
            n0VarE.field_maxRetryTimes = i16;
            n0VarE.field_retryTimes = i17;
            l0Var.g(n0VarE, true);
        }
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.g
    public void b(i iVar, v vVar) {
        m2.j("MicroMsg.ResDownloader.NetworkEventDispatcher", "dispatchResponse, response = " + vVar, null);
        int i16 = vVar.f179430g;
        q3 q3Var = this.f179407a;
        String str = vVar.f179424a;
        if (i16 == 2) {
            l0 l0Var = j0.f179380a;
            n0 n0VarE = l0Var.e(str);
            if (n0VarE != null) {
                n0VarE.field_status = 2;
                l0Var.g(n0VarE, true);
            }
            iVar.getGroupId();
            List listD = d(iVar.getGroupId());
            if (x8.L0(listD)) {
                return;
            }
            listD.size();
            q3Var.post(new q(this, listD, vVar, ((x) iVar).f()));
            return;
        }
        if (i16 == 3) {
            l0 l0Var2 = j0.f179380a;
            n0 n0VarE2 = l0Var2.e(str);
            if (n0VarE2 != null) {
                n0VarE2.field_status = 3;
                l0Var2.g(n0VarE2, true);
            }
            List listD2 = d(iVar.getGroupId());
            if (x8.L0(listD2)) {
                return;
            }
            q3Var.post(new p(this, listD2, vVar, ((x) iVar).f()));
            return;
        }
        if (i16 != 4) {
            return;
        }
        l0 l0Var3 = j0.f179380a;
        n0 n0VarE3 = l0Var3.e(str);
        if (n0VarE3 != null) {
            n0VarE3.field_status = 4;
            l0Var3.g(n0VarE3, true);
        }
        List listD3 = d(iVar.getGroupId());
        if (x8.L0(listD3)) {
            return;
        }
        q3Var.post(new r(this, listD3, vVar, ((x) iVar).f()));
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.g
    public void c(String str, long j16) {
        l0 l0Var = j0.f179380a;
        n0 n0VarE = l0Var.e(str);
        if (n0VarE != null) {
            n0VarE.field_contentLength = j16;
            l0Var.g(n0VarE, true);
        }
    }

    public final List d(String str) {
        List list;
        int iHashCode = str.hashCode();
        synchronized (this.f179409c) {
            list = (List) this.f179408b.get(iHashCode);
        }
        return list;
    }
}
