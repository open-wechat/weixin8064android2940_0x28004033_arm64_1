package qc2;

import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.view.gift.FinderLiveGiftTagView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class h0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveGiftTagView f335481d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f335482e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i0 f335483f;

    public h0(FinderLiveGiftTagView finderLiveGiftTagView, int i16, i0 i0Var) {
        this.f335481d = finderLiveGiftTagView;
        this.f335482e = i16;
        this.f335483f = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveGiftTagView$adapter$2$1$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveGiftTagView finderLiveGiftTagView = this.f335481d;
        int i16 = this.f335482e;
        finderLiveGiftTagView.setSelectedTabIndex(i16);
        this.f335483f.notifyDataSetChanged();
        if (i16 == 0) {
            di5.l lVar = finderLiveGiftTagView.f108733n;
            if (lVar != null) {
                lVar.invoke(0);
            }
        } else if (i16 > 0) {
            List list = finderLiveGiftTagView.f108730h;
            int iIntValue = list != null ? ((Number) list.get(i16 - 1)).intValue() : 0;
            di5.l lVar2 = finderLiveGiftTagView.f108733n;
            if (lVar2 != null) {
                lVar2.invoke(Integer.valueOf(iIntValue));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/view/gift/FinderLiveGiftTagView$adapter$2$1$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
