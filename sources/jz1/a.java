package jz1;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.e0;
import vn.w0;

/* loaded from: classes4.dex */
public abstract class a extends n1 {
    @Override // com.tencent.mm.modelbase.n1
    public int dispatch(com.tencent.mm.network.s sVar, v0 v0Var, l0 l0Var) {
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(iw1.d0.clicfg_face_fix_device_type, true);
        if ((v0Var instanceof com.tencent.mm.modelbase.o) && zNa) {
            com.tencent.mm.modelbase.o oVar = (com.tencent.mm.modelbase.o) v0Var;
            if (oVar.getReqObj() != null) {
                m2.j("MicroMsg.FaceNetSceneBase", "Build.MODEL:%s", w0.m());
                oVar.getReqObj().setDeviceType(w0.m());
            }
        }
        return super.dispatch(sVar, v0Var, l0Var);
    }
}
