package od2;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class j4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z52.h f318289d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s4 f318290e;

    public j4(z52.h hVar, s4 s4Var) {
        this.f318289d = hVar;
        this.f318290e = s4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveGiftGridAdapter$inflateGiftItem$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = this.f318289d.field_rewardProductId;
        com.tencent.mm.sdk.platformtools.m2.j("GiftItemPreview", "start onClick", null);
        i82.h hVar = this.f318290e.f318539h;
        if (hVar != null) {
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
            kotlin.jvm.internal.o.d(str);
            hVar.d((ViewGroup) view, str);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveGiftGridAdapter$inflateGiftItem$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
