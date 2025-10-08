package sl3;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ui;

/* loaded from: classes.dex */
public final class q implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.q f357266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f357267e;

    public q(di5.q qVar, di5.l lVar) {
        this.f357266d = qVar;
        this.f357267e = lVar;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        m2.j("MicroMsg.SvrReporter", "report, errType = " + i16 + ", errCode = " + i17 + ", errMsg = " + str, null);
        if (i16 != 0 || i17 != 0) {
            this.f357266d.invoke(Integer.valueOf(i16), Integer.valueOf(i17), str);
            return 0;
        }
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        ui uiVar = fVar instanceof ui ? (ui) fVar : null;
        if (uiVar == null) {
            return 0;
        }
        this.f357267e.invoke(uiVar);
        return 0;
    }
}
