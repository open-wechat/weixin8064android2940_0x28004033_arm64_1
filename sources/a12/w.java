package a12;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.fav.ui.widget.FavTagPanel;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavTagPanel f542d;

    public w(FavTagPanel favTagPanel) {
        this.f542d = favTagPanel;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/widget/FavTagPanel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.FavTagPanel", "fav tag panel, on click call", null);
        int iIntValue = ((Integer) view.getTag()).intValue();
        FavTagPanel favTagPanel = this.f542d;
        if (iIntValue == 0) {
            int i16 = FavTagPanel.Q;
            favTagPanel.u((TextView) view, true, false);
            if (favTagPanel.N != null) {
                view.post(new u(this, view));
            }
        } else {
            int i17 = FavTagPanel.Q;
            favTagPanel.u((TextView) view, false, false);
            if (favTagPanel.N != null) {
                view.post(new v(this, view));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/widget/FavTagPanel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
