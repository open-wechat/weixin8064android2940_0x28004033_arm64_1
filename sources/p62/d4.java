package p62;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import wq4.ey1;

/* loaded from: classes2.dex */
public final class d4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l8 f324693d;

    /* renamed from: e */
    public final /* synthetic */ ey1 f324694e;

    public d4(l8 l8Var, ey1 ey1Var) {
        this.f324693d = l8Var;
        this.f324694e = ey1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$RecyclerAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f324693d.j4(this.f324694e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveNoticeQRCodeUIC$RecyclerAdapter$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
