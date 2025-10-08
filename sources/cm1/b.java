package cm1;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.card.base.CardBaseUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class b implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardBaseUI f25111d;

    public b(CardBaseUI cardBaseUI) {
        this.f25111d = cardBaseUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/base/CardBaseUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        CardBaseUI cardBaseUI = this.f25111d;
        if (i16 == 0) {
            m2.j("MicroMsg.CardBaseUI", "onItemClick pos is 0, onListHeaderItemClick()", null);
            cardBaseUI.T6();
            ie0.a.h(this, "com/tencent/mm/plugin/card/base/CardBaseUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (i16 > 0) {
            i16--;
        }
        if (i16 >= cardBaseUI.f89262f.getCount()) {
            ie0.a.h(this, "com/tencent/mm/plugin/card/base/CardBaseUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        } else {
            cardBaseUI.U6(cardBaseUI.f89269p.getItem(i16), i16);
            ie0.a.h(this, "com/tencent/mm/plugin/card/base/CardBaseUI$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        }
    }
}
