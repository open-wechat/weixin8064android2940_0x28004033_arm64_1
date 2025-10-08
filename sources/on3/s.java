package on3;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import rd5.t0;
import rg0.j1;

/* loaded from: classes10.dex */
public final class s implements u0 {

    /* renamed from: d */
    public final HashMap f321144d = new HashMap();

    /* renamed from: e */
    public final HashMap f321145e = new HashMap();

    public s() {
        j1.d().a(1100, this);
        j1.d().a(5079, this);
        j1.d().a(5131, this);
    }

    public final void a(long j16) {
        k kVarB;
        m2.j("MicroMsg.AiScanImageSceneUploader", "cancel", null);
        this.f321145e.remove(Long.valueOf(j16));
        j jVar = (j) this.f321144d.remove(Long.valueOf(j16));
        if (jVar != null) {
            j1.d().c(jVar.f321131b);
            xm3.o oVar = jVar.f321130a;
            if (oVar == null || (kVarB = b(oVar)) == null) {
                return;
            }
            kVarB.a(j16);
        }
    }

    public final k b(xm3.o oVar) {
        int i16 = oVar.f425341b;
        if (i16 == 1 || i16 == 3) {
            return f.f321121a;
        }
        if (i16 == 2) {
            return i.f321129a;
        }
        m2.e("MicroMsg.AiScanImageSceneUploader", "uploadImage unknown opImageType: %d", Integer.valueOf(i16));
        return null;
    }

    public final void c(long j16, int i16, int i17, int i18, String str) {
        m2.e("MicroMsg.AiScanImageSceneUploader", "onScanFailed session: %d, opImageType: %s, errType: %s, errCode: %d, errMsg: %s", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        xm3.p pVar = new xm3.p();
        pVar.f425356a = i16;
        pVar.f425357b = j16;
        pVar.f425358c = false;
        pVar.f425359d = i17;
        pVar.f425360e = i18;
        pVar.f425361f = str;
        ((t0) t0.f344539d).B(new n(this, j16, pVar));
    }

    public final void d(long j16, xm3.p pVar, di5.l lVar) {
        ((t0) t0.f344539d).B(new r(this, j16, lVar, pVar));
    }

    public final void e(long j16, xm3.o oVar, xm3.q callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        if (oVar == null) {
            return;
        }
        j jVar = new j();
        jVar.f321130a = oVar;
        this.f321145e.put(Long.valueOf(j16), callback);
        this.f321144d.put(Long.valueOf(j16), jVar);
        k kVarB = b(oVar);
        if (kVarB != null) {
            m2.j("MicroMsg.AiScanImageSceneUploader", "uploadImage session: %s, opImageType: %s, useCdnOpt: %s, useCache: %s, uploader: %s", Long.valueOf(j16), Integer.valueOf(oVar.f425341b), Boolean.valueOf(oVar.f425352m), Boolean.TRUE, kVarB);
            kVarB.b(jVar, callback);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:277:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0226  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r19, int r20, java.lang.String r21, com.tencent.mm.modelbase.n1 r22) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: on3.s.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
