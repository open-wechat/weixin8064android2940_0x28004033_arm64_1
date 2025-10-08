package wl1;

import bv4.n0;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.List;
import p53.t0;
import rn0.q;

/* loaded from: classes3.dex */
public class a implements c {
    @Override // wl1.c
    public List b(i8 i8Var) {
        if (i8Var == null) {
            return null;
        }
        String strJ = i8Var.j();
        boolean z16 = x8.f182599a;
        q qVarU = strJ != null ? q.u(strJ) : null;
        if (qVarU == null) {
            m2.e("MicroMsg.AppMsgImgMsgHandler", "content is null", null);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        com.tencent.mm.pluginsdk.model.app.d dVarO0 = l5.aa().O0(qVarU.f347459o);
        if (dVarO0 != null) {
            c.a(arrayList, i8Var, dVarO0.field_fileFullPath, 30);
        }
        c.a(arrayList, i8Var, ((y40.b) ((t0) n0.c(t0.class))).Pa(i8Var, i8Var.I0(), true), 31);
        return arrayList;
    }
}
