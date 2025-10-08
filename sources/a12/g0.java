package a12;

import android.view.View;
import com.tencent.mm.plugin.fav.ui.widget.FavTopTagPanel;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavTopTagPanel f452d;

    /* renamed from: e */
    public final /* synthetic */ e0 f453e;

    public g0(FavTopTagPanel favTopTagPanel, e0 e0Var) {
        this.f452d = favTopTagPanel;
        this.f453e = e0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/widget/FavTopTagPanel$addPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f452d.y(this.f453e, true, 18);
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/widget/FavTopTagPanel$addPanel$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
