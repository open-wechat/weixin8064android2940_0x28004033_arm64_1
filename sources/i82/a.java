package i82;

import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.si;
import di5.l;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b f268271d;

    /* renamed from: e */
    public final /* synthetic */ i f268272e;

    public a(b bVar, i iVar) {
        this.f268271d = bVar;
        this.f268272e = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/gift/FinderLiveChooseGiftConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l lVar = this.f268271d.f268274f;
        i iVar = this.f268272e;
        lVar.invoke(new si(iVar.f268291d, iVar.f268292e, iVar.f268293f));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/gift/FinderLiveChooseGiftConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
