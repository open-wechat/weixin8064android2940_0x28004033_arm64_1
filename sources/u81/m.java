package u81;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f371384d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f371385e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f371386f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f371387g;

    public m(w wVar, int i16, p pVar, int i17) {
        this.f371384d = wVar;
        this.f371385e = i16;
        this.f371386f = pVar;
        this.f371387g = i17;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/xwebplugin/video/cast/SelectDevicesBottomSheet$RecycleViewAdapter$bindDeviceViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f371384d;
        if (wVar.f371430v != null) {
            boolean z16 = !wVar.f371416e.f371373e.isEmpty();
            int i16 = this.f371387g;
            p pVar = this.f371386f;
            int i17 = this.f371385e;
            if (!z16 || i17 > wVar.f371416e.f371373e.size()) {
                di5.p pVar2 = wVar.f371430v;
                kotlin.jvm.internal.o.d(pVar2);
                pVar2.invoke(pVar.v(i17).f371349a, Integer.valueOf(i16));
            } else {
                di5.p pVar3 = wVar.f371430v;
                kotlin.jvm.internal.o.d(pVar3);
                pVar3.invoke(pVar.v(i17).f371349a, Integer.valueOf(i16));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/xwebplugin/video/cast/SelectDevicesBottomSheet$RecycleViewAdapter$bindDeviceViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
