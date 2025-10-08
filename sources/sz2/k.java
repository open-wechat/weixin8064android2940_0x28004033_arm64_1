package sz2;

import android.view.View;
import com.tencent.mm.ui.base.FlowLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f359894d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f359895e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FlowLayout f359896f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f359897g;

    public k(m mVar, String str, FlowLayout flowLayout, View view) {
        this.f359894d = mVar;
        this.f359895e = str;
        this.f359896f = flowLayout;
        this.f359897g = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/uic/ContactLabelRecommendUIC$showRecommendByChatroom$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FlowLayout flowLayout = this.f359896f;
        View view2 = this.f359897g;
        int iIndexOfChild = flowLayout.indexOfChild(view2);
        m mVar = this.f359894d;
        mVar.f359920t = true;
        mVar.f359913m++;
        StringBuilder sb6 = new StringBuilder("recommendLabel onTagSelected: ");
        String str = this.f359895e;
        sb6.append(str);
        sb6.append(", idx=");
        sb6.append(iIndexOfChild);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelRecommendUIC", sb6.toString(), null);
        mVar.f359919s.add(str);
        di5.a aVar = mVar.f359909f;
        if (aVar != null) {
            aVar.invoke();
        }
        ah0.v.J(null, new h(mVar, iIndexOfChild));
        View view3 = this.f359897g;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/label/ui/uic/ContactLabelRecommendUIC$showRecommendByChatroom$1$1$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/label/ui/uic/ContactLabelRecommendUIC$showRecommendByChatroom$1$1$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        flowLayout.removeView(view2);
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/uic/ContactLabelRecommendUIC$showRecommendByChatroom$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
