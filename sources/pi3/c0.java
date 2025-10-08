package pi3;

import android.os.Bundle;
import android.view.View;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n0 f327541d;

    public c0(n0 n0Var) {
        this.f327541d = n0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoCropPlugin$initLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoCropPlugin", "update rotate", null);
        qe0.u0 u0VarB = this.f327541d.B();
        int i16 = (u0VarB.f335957i.f335996i + 90) % v2helper.VOIP_ENC_HEIGHT_LV1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoStateModel", "updateRotate >> " + i16 + ' ' + u0VarB.f335957i.f335996i, null);
        qe0.z zVar = u0VarB.f335957i;
        zVar.f335996i = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoDataModel", "updateRotate >> " + zVar.f335996i, null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        qe0.j jVarI3 = u0VarB.I3();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(jVarI3);
        arrayList2.add(new qe0.j(5, new Bundle()));
        kotlinx.coroutines.l.d(u0VarB.f335961p, null, null, new qe0.s0(u0VarB, arrayList2, null), 3, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoStateModel", "updateRotate >> " + f0Var, null);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoCropPlugin$initLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
