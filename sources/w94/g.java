package w94;

import android.view.View;
import com.tencent.mm.plugin.topstory.ui.uic.TopStorySearchUIC;
import java.util.ArrayList;
import oh5.n;

/* loaded from: classes9.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStorySearchUIC f389984d;

    public g(TopStorySearchUIC topStorySearchUIC) {
        this.f389984d = topStorySearchUIC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/topstory/ui/uic/TopStorySearchUIC$handleSearchButtonVisibility$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TopStorySearchUIC topStorySearchUIC = this.f389984d;
        com.tencent.mm.plugin.topstory.ui.home.j jVar = (com.tencent.mm.plugin.topstory.ui.home.j) ((n) topStorySearchUIC.f165141d).getValue();
        n94.b bVar = new n94.b(((com.tencent.mm.plugin.topstory.ui.home.j) ((n) topStorySearchUIC.f165141d).getValue()).h());
        ft4.f stateCenter = jVar.f165004d.getStateCenter();
        if (stateCenter != null) {
            stateCenter.v(bVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/topstory/ui/uic/TopStorySearchUIC$handleSearchButtonVisibility$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
