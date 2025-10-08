package pi3;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n0 f327546d;

    public d0(n0 n0Var) {
        this.f327546d = n0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoCropPlugin$initLogic$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoCropPlugin", "onClick rotate", null);
        qe0.u0 u0VarB = this.f327546d.B();
        u0VarB.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoStateModel", "rotateAndEditRestore", null);
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = new Bundle();
        bundle.putBoolean("BUNDLE_KEY_BOOLEAN_1", false);
        arrayList2.add(new qe0.j(3, bundle));
        arrayList2.add(new qe0.j(6, new Bundle()));
        qe0.z zVar = u0VarB.f335957i;
        zVar.f335998k = false;
        zVar.f335996i = 0;
        zVar.f335999l = true;
        kotlinx.coroutines.l.d(u0VarB.f335961p, null, null, new qe0.p0(u0VarB, arrayList2, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoCropPlugin$initLogic$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
