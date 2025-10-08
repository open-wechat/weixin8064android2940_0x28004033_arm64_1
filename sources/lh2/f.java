package lh2;

import android.view.View;
import com.tencent.mm.plugin.finder.nearby.person.NearbyPersonV1UIC;
import java.util.ArrayList;
import java.util.HashMap;
import wq4.pv3;

/* loaded from: classes9.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyPersonV1UIC f298133d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pv3 f298134e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f298135f;

    public f(NearbyPersonV1UIC nearbyPersonV1UIC, pv3 pv3Var, h hVar) {
        this.f298133d = nearbyPersonV1UIC;
        this.f298134e = pv3Var;
        this.f298135f = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC$NearbyFriendAdapter$getView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        NearbyPersonV1UIC nearbyPersonV1UIC = this.f298133d;
        a aVar = (a) ((HashMap) nearbyPersonV1UIC.f298127f).get(this.f298134e.f407688d);
        if (aVar != null) {
            aVar.f298116j++;
            aVar.f298119m = true;
            aVar.f298118l |= 2;
        }
        nearbyPersonV1UIC.G3();
        this.f298135f.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC$NearbyFriendAdapter$getView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
