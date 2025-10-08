package ba1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f13720d;

    /* renamed from: e */
    public final /* synthetic */ i f13721e;

    public g(i iVar, int i16) {
        this.f13721e = iVar;
        this.f13720d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/menu/base/SecondaryMenuSheet$SecondaryMenuAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f fVar = this.f13721e.f13724e;
        if (fVar != null) {
            fVar.a(view, this.f13720d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/menu/base/SecondaryMenuSheet$SecondaryMenuAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
