package pi3;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n0 f327552d;

    public e0(n0 n0Var) {
        this.f327552d = n0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoCropPlugin$initLogic$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoCropPlugin", "onClick crop cancel", null);
        qe0.u0 u0VarB = this.f327552d.B();
        u0VarB.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoStateModel", "doCropCancel", null);
        qe0.z zVar = u0VarB.f335957i;
        zVar.f335998k = false;
        zVar.f335996i = zVar.f335997j;
        zVar.f335999l = false;
        qe0.j jVarI3 = u0VarB.I3();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(jVarI3);
        arrayList2.add(new qe0.j(8, new Bundle()));
        kotlinx.coroutines.l.d(u0VarB.f335961p, null, null, new qe0.i0(u0VarB, arrayList2, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoCropPlugin$initLogic$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
