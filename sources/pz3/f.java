package pz3;

import android.content.ContentValues;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import gl.m6;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lt4.d0;
import lt4.h0;
import lt4.i0;
import lt4.k0;
import lt4.v;
import nz3.p;
import ph5.n0;
import wq4.mv5;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lpz3/f;", "Lcom/tencent/mm/sdk/storage/mvvm/MvvmStorage;", "Lnz3/p;", "Ljt4/b;", "dbProvider", "<init>", "(Ljt4/b;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class f extends MvvmStorage<p> {

    /* renamed from: h */
    public final oh5.g f331943h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(jt4.b dbProvider) {
        super(dbProvider);
        o.g(dbProvider, "dbProvider");
        this.f331943h = oh5.h.a(e.f331942d);
    }

    @Override // com.tencent.mm.sdk.storage.mvvm.MvvmStorage, ht4.a1
    /* renamed from: B3 */
    public String getF366429h() {
        SnsMethodCalculate.markStartTimeMs("getLogTag", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        SnsMethodCalculate.markEndTimeMs("getLogTag", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        return "MicroMsg.Improve.DataFlow";
    }

    public final boolean L3(long j16, long j17, int i16) {
        SnsMethodCalculate.markStartTimeMs("deleteByLocalId", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        h0 h0VarI = m6.A.i(Long.valueOf(j16));
        i0 i0Var = m6.f250925z;
        i0Var.getClass();
        if (i0Var instanceof v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        String table = i0Var.c();
        String strC = h0VarI.c();
        String[] strArrE = h0VarI.e();
        o.g(table, "table");
        ht4.i0 i0VarL2 = this.f182664g.L2();
        boolean z16 = (i0VarL2 != null ? i0VarL2.delete(table, strC, strArrE) : -1) >= 0;
        m2.o("MicroMsg.Improve.DataFlow", "deleteByLocalId localid:" + j16 + " result:" + z16, new Object[0]);
        if (z16) {
            p pVar = new p();
            pVar.systemRowid = j16;
            pVar.setSnsId(j17);
            pVar.setCreateTime(i16);
            kt4.b bVar = kt4.b.f294019b;
            kt4.b bVar2 = kt4.b.f294022e;
            String strValueOf = String.valueOf(j16);
            getF366429h();
            kt4.c cVar = new kt4.c(bVar2, strValueOf, "MicroMsg.Improve.DataFlow");
            cVar.f294028d = pVar;
            m6.f250924x0.notify(cVar);
        }
        SnsMethodCalculate.markEndTimeMs("deleteByLocalId", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        return z16;
    }

    public final p M3(long j16) {
        SnsMethodCalculate.markStartTimeMs("getBaseImproveSnsInfo", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        ContentValues contentValues = new ContentValues();
        contentValues.put("snsId", Long.valueOf(j16));
        p pVar = (p) G3(contentValues, kotlin.jvm.internal.i0.a(p.class));
        SnsMethodCalculate.markEndTimeMs("getBaseImproveSnsInfo", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        return pVar;
    }

    public final p N3(long j16) {
        SnsMethodCalculate.markStartTimeMs("getBaseImproveSnsInfoByLocalID", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        ContentValues contentValues = new ContentValues();
        contentValues.put("rowid", Long.valueOf(j16));
        p pVar = (p) G3(contentValues, kotlin.jvm.internal.i0.a(p.class));
        SnsMethodCalculate.markEndTimeMs("getBaseImproveSnsInfoByLocalID", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        return pVar;
    }

    public final p O3(String localId) {
        SnsMethodCalculate.markStartTimeMs("getBaseImproveSnsInfoByLocalIDStr", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        o.g(localId, "localId");
        if (!r2.g(localId)) {
            SnsMethodCalculate.markEndTimeMs("getBaseImproveSnsInfoByLocalIDStr", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
            return null;
        }
        p pVarN3 = N3(r2.m(localId));
        SnsMethodCalculate.markEndTimeMs("getBaseImproveSnsInfoByLocalIDStr", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        return pVarN3;
    }

    public final p P3(int i16) {
        SnsMethodCalculate.markStartTimeMs("getBaseImproveSnsInfoByPosition", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        k0 k0Var = new k0(m6.C.z(), 2, 0);
        d0 d0VarI = m6.f250925z.i();
        d0VarI.f300464c = "MicroMsg.Improve.DataFlow";
        d0VarI.f300465d = k0Var;
        d0VarI.e(new lt4.d("createTime", false));
        d0VarI.c(1, i16);
        List listK = d0VarI.a().k(this.f182664g.L2(), p.class);
        if (((ArrayList) listK).isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("getBaseImproveSnsInfoByPosition", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
            return null;
        }
        p pVar = (p) n0.V(listK);
        SnsMethodCalculate.markEndTimeMs("getBaseImproveSnsInfoByPosition", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        return pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011f A[PHI: r15
  0x011f: PHI (r15v5 int) = (r15v4 int), (r15v12 int) binds: [B:70:0x00f1, B:75:0x0116] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List Q3(qb3.c r23) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pz3.f.Q3(qb3.c):java.util.List");
    }

    public final boolean R3(int i16, kt4.b eventID) {
        SnsMethodCalculate.markStartTimeMs("postADInfoUpdateEventByLocalID", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        o.g(eventID, "eventID");
        AdSnsInfo adSnsInfoS0 = l4.Ba().S0(i16);
        if (adSnsInfoS0 == null) {
            SnsMethodCalculate.markEndTimeMs("postADInfoUpdateEventByLocalID", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
            return false;
        }
        p pVar = new p();
        pVar.convertFrom(adSnsInfoS0.convertTo(), true);
        U3(pVar, eventID);
        SnsMethodCalculate.markEndTimeMs("postADInfoUpdateEventByLocalID", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        return true;
    }

    public final boolean S3(long j16, kt4.b eventID) {
        SnsMethodCalculate.markStartTimeMs("postADInfoUpdateEventBySnsID", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        o.g(eventID, "eventID");
        AdSnsInfo adSnsInfoX0 = l4.Ba().x0(j16);
        if (adSnsInfoX0 == null) {
            SnsMethodCalculate.markEndTimeMs("postADInfoUpdateEventBySnsID", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
            return false;
        }
        p pVar = new p();
        pVar.convertFrom(adSnsInfoX0.convertTo(), true);
        U3(pVar, eventID);
        SnsMethodCalculate.markEndTimeMs("postADInfoUpdateEventBySnsID", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        return true;
    }

    public final void T3(SnsInfo info, kt4.b eventID) {
        SnsMethodCalculate.markStartTimeMs("postEvent", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        o.g(info, "info");
        o.g(eventID, "eventID");
        p pVar = new p();
        pVar.convertFrom(info.convertTo(), true);
        String strValueOf = String.valueOf(info.getPrimaryKeyValue());
        getF366429h();
        kt4.c cVar = new kt4.c(eventID, strValueOf, "MicroMsg.Improve.DataFlow");
        cVar.f294028d = pVar;
        m6.f250924x0.notify(cVar);
        SnsMethodCalculate.markEndTimeMs("postEvent", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
    }

    public final void U3(p pVar, kt4.b bVar) {
        SnsMethodCalculate.markStartTimeMs("postEvent", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        String strValueOf = String.valueOf(pVar.getPrimaryKeyValue());
        getF366429h();
        kt4.c cVar = new kt4.c(bVar, strValueOf, "MicroMsg.Improve.DataFlow");
        cVar.f294028d = pVar;
        m6.f250924x0.notify(cVar);
        SnsMethodCalculate.markEndTimeMs("postEvent", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
    }

    public final boolean V3(long j16, kt4.b eventID) {
        SnsMethodCalculate.markStartTimeMs("postUpdateEventByLocalID", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        o.g(eventID, "eventID");
        p pVarN3 = N3(j16);
        if (pVarN3 == null) {
            SnsMethodCalculate.markEndTimeMs("postUpdateEventByLocalID", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
            return false;
        }
        U3(pVarN3, eventID);
        SnsMethodCalculate.markEndTimeMs("postUpdateEventByLocalID", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        return true;
    }

    public final boolean W3(long j16, kt4.b eventID) {
        SnsMethodCalculate.markStartTimeMs("postUpdateEventBySnsID", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        o.g(eventID, "eventID");
        p pVarM3 = M3(j16);
        if (pVarM3 == null) {
            SnsMethodCalculate.markEndTimeMs("postUpdateEventBySnsID", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
            return false;
        }
        U3(pVarM3, eventID);
        SnsMethodCalculate.markEndTimeMs("postUpdateEventBySnsID", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        return true;
    }

    public final boolean X3(long j16, mv5 mv5Var) {
        SnsMethodCalculate.markStartTimeMs("postUpdateEventBySnsIDWithComment", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        if (mv5Var == null) {
            SnsMethodCalculate.markEndTimeMs("postUpdateEventBySnsIDWithComment", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
            return false;
        }
        p pVarM3 = M3(j16);
        if (pVarM3 == null) {
            SnsMethodCalculate.markEndTimeMs("postUpdateEventBySnsIDWithComment", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
            return false;
        }
        pVarM3.K0(String.valueOf(System.currentTimeMillis()));
        kt4.b bVar = kt4.b.f294019b;
        U3(pVarM3, kt4.b.f294021d);
        SnsMethodCalculate.markEndTimeMs("postUpdateEventBySnsIDWithComment", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
        return true;
    }
}
