package bz1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.n8;

/* loaded from: classes7.dex */
public class d implements u0 {

    /* renamed from: d */
    public final /* synthetic */ String f18701d;

    /* renamed from: e */
    public final /* synthetic */ e f18702e;

    public d(e eVar, String str) {
        this.f18702e = eVar;
        this.f18701d = str;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        e eVar = this.f18702e;
        if (n1Var == null) {
            m2.e("MicroMsg.ExtControlProviderMsg", "scene == null", null);
            n8.e().s(522, this);
            eVar.f18706g.k(4);
            eVar.f18705f.a();
            return;
        }
        if (n1Var.getType() != 522) {
            eVar.f18706g.k(0);
        } else {
            String str2 = this.f18701d;
            if (i16 == 0 && i17 == 0) {
                eVar.f18706g.f94353o.addRow(new Object[]{str2, 1});
                eVar.f18706g.k(0);
            } else {
                m2.e("MicroMsg.ExtControlProviderMsg", "rtSENDMSG onSceneEnd err, errType = " + i16 + ", errCode = " + i17, null);
                eVar.f18706g.f94353o.addRow(new Object[]{str2, 2});
                eVar.f18706g.k(4);
            }
        }
        eVar.f18705f.a();
        n8.e().s(522, this);
    }
}
