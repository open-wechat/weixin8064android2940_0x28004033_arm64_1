package b94;

import gf5.jx;
import gf5.kb0;
import gf5.tc0;
import gf5.vc0;
import urgen.ur_0025.UR_5769;

/* loaded from: classes9.dex */
public class n3 extends do5.u implements l3 {

    /* renamed from: d */
    public static final m3 f13480d = new m3(null);

    public void j0(tc0 action, vc0 scene, kb0 kb0Var, jx jxVar, di5.l lVar) {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(scene, "scene");
        int i16 = action.f244632d;
        int i17 = scene.f245476d;
        v0 v0Var = null;
        byte[] byteArray = kb0Var != null ? kb0Var.toByteArray() : null;
        byte[] byteArray2 = jxVar != null ? jxVar.toByteArray() : null;
        if (lVar != null) {
            v0Var = new v0();
            v0Var.f13517d = lVar;
        }
        UR_5769.UR_6EC5(getCppPointer(), i16, i17, byteArray, byteArray2, v0Var);
    }

    public void o0(kb0 tingItem, vc0 scene, int i16, di5.l lVar) {
        v0 v0Var;
        kotlin.jvm.internal.o.g(tingItem, "tingItem");
        kotlin.jvm.internal.o.g(scene, "scene");
        byte[] byteArray = tingItem.toByteArray();
        int i17 = scene.f245476d;
        if (lVar == null) {
            v0Var = null;
        } else {
            v0Var = new v0();
            v0Var.f13517d = lVar;
        }
        long cppPointer = getCppPointer();
        kotlin.jvm.internal.o.d(byteArray);
        UR_5769.UR_01BD(cppPointer, byteArray, i17, i16, v0Var);
    }
}
