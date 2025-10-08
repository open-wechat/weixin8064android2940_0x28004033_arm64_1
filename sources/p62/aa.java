package p62;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class aa implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ gb f324623d;

    public aa(gb gbVar) {
        this.f324623d = gbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorNoticeQRCodeUIC$initView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f324623d.getActivity().finish();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorNoticeQRCodeUIC$initView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
