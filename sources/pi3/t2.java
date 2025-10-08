package pi3;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class t2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e3 f327689d;

    public t2(e3 e3Var) {
        this.f327689d = e3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        oh5.l lVar;
        oh5.f0 f0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoUndoPlugin$initLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoUndoPlugin", "undo click", null);
        qe0.u0 u0VarC = this.f327689d.C();
        qe0.z zVar = u0VarC.f335957i;
        LinkedList linkedList = zVar.f335988a;
        if (linkedList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImproveEditPhotoDataModel", "when undo editState data is empty", null);
            Boolean bool = Boolean.FALSE;
            lVar = new oh5.l(new oh5.l(bool, bool), null);
        } else {
            qe0.k kVar = (qe0.k) linkedList.getLast();
            StringBuilder sb6 = new StringBuilder("undo lastEdit >> ");
            sb6.append(kVar.f335897b);
            sb6.append(' ');
            qe0.l lVar2 = kVar.f335896a;
            sb6.append(lVar2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoDataModel", sb6.toString(), null);
            if (lVar2 == qe0.l.f335904f) {
                LinkedList linkedList2 = zVar.f335995h;
                if (linkedList2.isEmpty()) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImproveEditPhotoDataModel", "undo currentCropEditDataList >> error restore crop", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoDataModel", "undo >> remove crop " + kVar.f335897b + ", " + ((String) linkedList2.removeLast()), null);
                    if (linkedList2.isEmpty()) {
                        zVar.f335997j = zVar.f335996i;
                        zVar.f335996i = 0;
                        zVar.f335998k = false;
                    } else {
                        qe0.d dVar = (qe0.d) zVar.f335990c.get(linkedList2.getLast());
                        if (dVar != null) {
                            zVar.f335997j = zVar.f335996i;
                            zVar.f335996i = dVar.f335854d;
                            f0Var = oh5.f0.f319900a;
                        } else {
                            f0Var = null;
                        }
                        if (f0Var == null) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImproveEditPhotoDataModel", "undo >> error restore crop", null);
                        }
                    }
                }
            }
            zVar.f335989b.add(kVar);
            linkedList.removeLast();
            lVar = new oh5.l(new oh5.l(Boolean.valueOf(!linkedList.isEmpty()), Boolean.valueOf(!r0.isEmpty())), kVar);
        }
        oh5.l lVar3 = (oh5.l) lVar.f319907d;
        qe0.k kVar2 = (qe0.k) lVar.f319908e;
        StringBuilder sb7 = new StringBuilder("undoEdit >> ");
        sb7.append(((Boolean) lVar3.f319907d).booleanValue());
        sb7.append(", ");
        Boolean bool2 = (Boolean) lVar3.f319908e;
        sb7.append(bool2.booleanValue());
        sb7.append(", ");
        sb7.append(kVar2 != null ? kVar2.f335897b : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoStateModel", sb7.toString(), null);
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = new Bundle();
        bundle.putBoolean("BUNDLE_KEY_BOOLEAN_1", ((Boolean) lVar3.f319907d).booleanValue());
        arrayList2.add(new qe0.j(1, bundle));
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("BUNDLE_KEY_BOOLEAN_1", bool2.booleanValue());
        arrayList2.add(new qe0.j(2, bundle2));
        arrayList2.add(u0VarC.I3());
        kotlinx.coroutines.l.d(u0VarC.f335961p, null, null, new qe0.q0(u0VarC, arrayList2, kVar2, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoUndoPlugin$initLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
