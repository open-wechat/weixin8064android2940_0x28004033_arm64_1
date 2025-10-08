package vi3;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f382728d;

    public u(i0 i0Var) {
        this.f382728d = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        androidx.recyclerview.widget.c2 adapter;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitMenuPlugin$initLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i0 i0Var = this.f382728d;
        if (i0Var.f382559d.A3(10) == 0) {
            li3.a.I3(i0Var.f382559d, 10, 4, null, 4, null);
        } else {
            li3.a aVar = i0Var.f382559d;
            if (aVar.f298289n) {
                z16 = false;
            } else {
                HashMap map = aVar.f298284f;
                z16 = true;
                map.put(Integer.valueOf(map.size()), 1);
                HashMap map2 = aVar.f298285g;
                map2.put(1, new androidx.lifecycle.j0());
                em0.j jVar = aVar.f298283e;
                if (jVar.c(1) == 1) {
                    map.put(Integer.valueOf(map.size()), 2);
                    map2.put(2, new androidx.lifecycle.j0());
                }
                if (jVar.c(2) == 1) {
                    map.put(Integer.valueOf(map.size()), 3);
                    map2.put(3, new androidx.lifecycle.j0());
                }
                if (jVar.c(3) == 1) {
                    map.put(Integer.valueOf(map.size()), 4);
                    map2.put(4, new androidx.lifecycle.j0());
                }
                StringBuilder sb6 = new StringBuilder("checkSupportFilter >> ");
                boolean z17 = aVar.f298290o;
                sb6.append(z17);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CameraKit.Context", sb6.toString(), null);
                if (z17) {
                    map.put(Integer.valueOf(map.size()), 5);
                    map2.put(5, new androidx.lifecycle.j0());
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CameraKit.Context", "checkSupportBeauty >> " + z17, null);
                if (z17) {
                    map.put(Integer.valueOf(map.size()), 6);
                    map2.put(6, new androidx.lifecycle.j0());
                }
                map.put(Integer.valueOf(map.size()), 7);
                map2.put(7, new androidx.lifecycle.j0());
                map.put(Integer.valueOf(map.size()), 8);
                map2.put(8, new androidx.lifecycle.j0());
                map.put(Integer.valueOf(map.size()), 9);
                map2.put(9, new androidx.lifecycle.j0());
                aVar.f298289n = true;
                aVar.f298288m.postValue(new li3.b(1, null));
            }
            if (z16 && (adapter = i0Var.a().getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
            li3.a.I3(i0Var.f382559d, 10, 0, null, 4, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitMenuPlugin$initLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
