package un2;

import android.view.View;
import com.tencent.mm.plugin.finder.view.card.FinderProfileCardView;
import di5.l;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileCardView f374412d;

    public a(FinderProfileCardView finderProfileCardView) {
        this.f374412d = finderProfileCardView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/card/FinderProfileCardView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l onClick = this.f374412d.getOnClick();
        if (onClick != null) {
            o.d(view);
            onClick.invoke(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/card/FinderProfileCardView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
