package j43;

import android.content.res.Resources;
import android.view.View;
import android.widget.HeaderViewListAdapter;
import com.tencent.mm.R;
import com.tencent.mm.plugin.masssend.ui.MassSendSelectContactUI;
import com.tencent.mm.ui.contact.o4;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class h2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MassSendSelectContactUI f276688d;

    public h2(MassSendSelectContactUI massSendSelectContactUI) {
        this.f276688d = massSendSelectContactUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/masssend/ui/MassSendSelectContactUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendSelectContactUI", "Click SelectAll", null);
        MassSendSelectContactUI massSendSelectContactUI = this.f276688d;
        o4 o4Var = (o4) ((HeaderViewListAdapter) massSendSelectContactUI.f193522e.getAdapter()).getWrappedAdapter();
        if (massSendSelectContactUI.G) {
            massSendSelectContactUI.D.setText(R.string.gte);
            massSendSelectContactUI.H.e(new LinkedList());
            ((LinkedList) massSendSelectContactUI.F).clear();
        } else {
            massSendSelectContactUI.D.setText(R.string.gt3);
            ((LinkedList) massSendSelectContactUI.F).clear();
            int count = o4Var.getCount();
            for (int i16 = 0; i16 < count; i16++) {
                com.tencent.mm.ui.contact.item.d item = o4Var.getItem(i16);
                if (item != null && (str = item.f193927r) != null && !((LinkedList) massSendSelectContactUI.F).contains(str)) {
                    ((LinkedList) massSendSelectContactUI.F).add(item.f193927r);
                }
            }
            massSendSelectContactUI.H.e(massSendSelectContactUI.F);
        }
        massSendSelectContactUI.G = !massSendSelectContactUI.G;
        massSendSelectContactUI.n7(((LinkedList) massSendSelectContactUI.F).size());
        o4Var.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/masssend/ui/MassSendSelectContactUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
