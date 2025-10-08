package vi3;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i0 f382735d;

    /* renamed from: e */
    public final /* synthetic */ int f382736e;

    /* renamed from: f */
    public final /* synthetic */ int f382737f;

    /* renamed from: g */
    public final /* synthetic */ li3.c f382738g;

    /* renamed from: h */
    public final /* synthetic */ x f382739h;

    /* renamed from: i */
    public final /* synthetic */ FrameLayout f382740i;

    public v(i0 i0Var, int i16, int i17, li3.c cVar, x xVar, FrameLayout frameLayout) {
        this.f382735d = i0Var;
        this.f382736e = i16;
        this.f382737f = i17;
        this.f382738g = cVar;
        this.f382739h = xVar;
        this.f382740i = frameLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        li3.c cVar;
        li3.c cVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitMenuPlugin$initLogic$2$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i0 i0Var = this.f382735d;
        Integer num = (Integer) i0Var.f382559d.f298284f.get(Integer.valueOf(this.f382736e));
        if (num == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitMenuPlugin$initLogic$2$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int iIntValue = num.intValue();
        li3.a aVar = i0Var.f382559d;
        androidx.lifecycle.j0 j0Var = (androidx.lifecycle.j0) aVar.f298285g.get(Integer.valueOf(iIntValue));
        if (!((j0Var == null || (cVar2 = (li3.c) j0Var.getValue()) == null) ? true : cVar2.f298296d)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CameraKitMenuPlugin", "checkFun is no can select " + iIntValue, null);
            ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitMenuPlugin$initLogic$2$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (iIntValue == 5) {
            Bundle bundle = new Bundle();
            bundle.putFloat("PARAM_1_FLOAT", view.getX());
            aVar.G3(12, 0, bundle);
            li3.a.I3(i0Var.f382559d, 16, 4, null, 4, null);
        } else if (iIntValue == 6) {
            Bundle bundle2 = new Bundle();
            bundle2.putFloat("PARAM_1_FLOAT", view.getX());
            aVar.G3(13, 0, bundle2);
            li3.a.I3(i0Var.f382559d, 16, 4, null, 4, null);
        } else if (iIntValue == 7) {
            Bundle bundle3 = new Bundle();
            bundle3.putFloat("PARAM_1_FLOAT", view.getX());
            aVar.G3(14, 0, bundle3);
            li3.a.I3(i0Var.f382559d, 16, 4, null, 4, null);
        } else if (iIntValue != 9) {
            androidx.lifecycle.j0 j0Var2 = (androidx.lifecycle.j0) aVar.f298285g.get(Integer.valueOf(iIntValue));
            if (j0Var2 == null || (cVar = (li3.c) j0Var2.getValue()) == null) {
                cVar = new li3.c(this.f382737f, false, null, false, false, 30, null);
            }
            boolean z16 = !cVar.f298294b;
            li3.a aVar2 = i0Var.f382559d;
            li3.c cVar3 = this.f382738g;
            li3.a.J3(aVar2, cVar3.f298293a, z16, null, false, false, 28, null);
            this.f382739h.v(new li3.c(cVar3.f298293a, z16, null, false, false, 28, null), this.f382740i);
        } else {
            Bundle bundle4 = new Bundle();
            bundle4.putFloat("PARAM_1_FLOAT", view.getX());
            aVar.G3(15, 0, bundle4);
            li3.a.I3(i0Var.f382559d, 16, 4, null, 4, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitMenuPlugin$initLogic$2$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
