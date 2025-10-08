package hl2;

import android.view.View;
import com.tencent.mm.plugin.finder.thanksbutton.FinderThanksButton;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderThanksButton f263169d;

    public j(FinderThanksButton finderThanksButton) {
        this.f263169d = finderThanksButton;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/thanksbutton/FinderThanksButton$setupViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderThanksButton.E(this.f263169d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/thanksbutton/FinderThanksButton$setupViews$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
