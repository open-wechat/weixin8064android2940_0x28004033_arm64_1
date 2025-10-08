package qx;

import com.tencent.mm.sdk.platformtools.m2;
import gf5.w40;
import gf5.x5;

/* loaded from: classes4.dex */
public final class m implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ o f340804a;

    public m(o oVar) {
        this.f340804a = oVar;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        x5 x5Var = null;
        m2.j("RequestBulkBuyCardTask", "get jumpInfo:  errType = " + i16 + ", errCode = " + i17 + ", errMsg = " + str, null);
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        w40 w40Var = fVar instanceof w40 ? (w40) fVar : null;
        di5.l lVar = this.f340804a.f340807b;
        if (lVar != null) {
            if (w40Var != null) {
                x5Var = w40Var.f245727e[2] ? w40Var.f245726d : new x5();
            }
            lVar.invoke(x5Var);
        }
    }
}
