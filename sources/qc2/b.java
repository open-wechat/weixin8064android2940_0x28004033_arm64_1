package qc2;

import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.view.gift.FinderLiveCustomGiftTagView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCustomGiftTagView f335443d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f335444e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f335445f;

    public b(FinderLiveCustomGiftTagView finderLiveCustomGiftTagView, int i16, c cVar) {
        this.f335443d = finderLiveCustomGiftTagView;
        this.f335444e = i16;
        this.f335445f = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveCustomGiftTagView$adapter$2$1$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = this.f335444e;
        FinderLiveCustomGiftTagView finderLiveCustomGiftTagView = this.f335443d;
        finderLiveCustomGiftTagView.setSelectedTabIndex(i16);
        this.f335445f.notifyDataSetChanged();
        di5.l lVar = finderLiveCustomGiftTagView.f108724m;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(finderLiveCustomGiftTagView.selectedTabIndex));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveCustomGiftTagView$adapter$2$1$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
