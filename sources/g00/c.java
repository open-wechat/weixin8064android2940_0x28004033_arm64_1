package g00;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import cs.q0;
import hu0.g2;
import hu0.j1;
import xv.x;

/* loaded from: classes7.dex */
public final class c implements g2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f234488a;

    public c(g gVar) {
        this.f234488a = gVar;
    }

    @Override // hu0.g2
    public void b(j1 j1Var) {
        if ((j1Var != null ? j1Var.f264997e : null) == null) {
            m2.e("MicroMsg.FileMsgDownloadHelper", "onProgress: event is null", null);
            return;
        }
        g gVar = this.f234488a;
        i8 i8Var = gVar.f234498e;
        if (i8Var == null) {
            m2.e("MicroMsg.FileMsgDownloadHelper", "onProgress: MsgInfo is null", null);
            return;
        }
        com.tencent.mm.pluginsdk.model.app.d dVarA = oh3.c.a(gVar.f234496c, i8Var.getMsgId(), i8Var.V0());
        if (dVarA == null) {
            gVar.c(null);
            return;
        }
        gVar.f234497d = dVarA;
        dm.f fVar = j1Var.f264997e;
        if (fVar == null) {
            m2.e("MicroMsg.FileMsgDownloadHelper", "onProgress: progressInfo is null", null);
            return;
        }
        dVarA.field_offset = fVar.field_finishedLength;
        dVarA.field_totalLen = fVar.field_toltalLength;
        m2.j("MicroMsg.FileMsgDownloadHelper", "FileMsgDownloadHelper progress " + fVar.field_finishedLength + '/' + fVar.field_toltalLength + " offset:" + dVarA.field_offset, null);
        com.tencent.mm.pluginsdk.model.app.d dVar = gVar.f234497d;
        if (dVar != null) {
            if (dVar.field_offset != dVar.field_totalLen && dVar.field_status == 102) {
                m2.s("MicroMsg.FileMsgDownloadHelper", "cancel download, status:" + dVar.field_status, null);
                ((wv.f) ((x) n0.c(x.class))).da(gVar.f234499f);
            } else if (dVar.field_status == 199) {
                m2.s("MicroMsg.FileMsgDownloadHelper", "cancel download, status:" + dVar.field_status, null);
                dVar.field_offset = dVar.field_totalLen;
                ((wv.f) ((x) n0.c(x.class))).da(gVar.f234499f);
            }
            ((com.tencent.mm.pluginsdk.model.app.e) ((q0) ((ds.q0) n0.c(ds.q0.class))).aa()).update(dVar, new String[0]);
            gVar.h(dVar.field_offset, dVar.field_totalLen);
        }
    }

    @Override // hu0.g2
    public void c(j1 j1Var) {
    }
}
