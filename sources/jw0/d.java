package jw0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.la;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes3.dex */
public class d implements u0 {
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        j1.d().s(la.CTRL_INDEX, this);
        if (n1Var instanceof a) {
            m2.j("MicroMsg.NewVoiceInputReportManager", "onSceneEnd errType = %s, errCode = %s, errMsg = %s ", Integer.valueOf(i16), Integer.valueOf(i17), str);
        }
    }
}
