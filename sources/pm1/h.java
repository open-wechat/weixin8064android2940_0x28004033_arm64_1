package pm1;

import android.content.Intent;
import android.view.View;
import android.widget.CheckBox;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.sharecard.ui.CardConsumeSuccessUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import rg0.j1;
import um1.a0;
import wq4.ds;
import wq4.ir5;
import wq4.wr5;

/* loaded from: classes13.dex */
public class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardConsumeSuccessUI f328751d;

    public h(CardConsumeSuccessUI cardConsumeSuccessUI) {
        this.f328751d = cardConsumeSuccessUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(view);
        Object[] array = arrayList2.toArray();
        arrayList2.clear();
        ie0.a.b("com/tencent/mm/plugin/card/sharecard/ui/CardConsumeSuccessUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int id6 = view.getId();
        CardConsumeSuccessUI cardConsumeSuccessUI = this.f328751d;
        if (id6 == R.id.f39076bp) {
            om1.g gVar = cardConsumeSuccessUI.f89341q;
            if (gVar == null || (arrayList = gVar.f320868a) == null || arrayList.isEmpty()) {
                m2.e("MicroMsg.CardConsumeSuccessUI", "mConsumedInfo.list == null || mConsumedInfo.list.isEmpty()!", null);
            } else {
                cardConsumeSuccessUI.O6(true);
                LinkedList linkedList = new LinkedList();
                for (int i16 = 0; i16 < cardConsumeSuccessUI.f89341q.f320868a.size(); i16++) {
                    ds dsVar = ((om1.o) cardConsumeSuccessUI.f89341q.f320868a.get(i16)).f320892a;
                    ir5 ir5Var = new ir5();
                    if (dsVar != null) {
                        String str = dsVar.f397561d;
                        ir5Var.f401828e = str;
                        cardConsumeSuccessUI.f89344t = str;
                    }
                    ir5Var.f401829f = ((om1.o) cardConsumeSuccessUI.f89341q.f320868a.get(i16)).f320893b;
                    ir5Var.f401831h = "";
                    ir5Var.f401830g = "";
                    ir5Var.f401832i = cardConsumeSuccessUI.f89347w;
                    linkedList.add(ir5Var);
                }
                String str2 = cardConsumeSuccessUI.f89346v == 1 ? cardConsumeSuccessUI.f89341q.f320869b : cardConsumeSuccessUI.f89342r;
                wr5 wr5VarO = a0.o(cardConsumeSuccessUI.f89348x, cardConsumeSuccessUI.A, cardConsumeSuccessUI.B);
                om1.e eVar = cardConsumeSuccessUI.f89340p.isChecked() ? new om1.e(0, linkedList, cardConsumeSuccessUI.f89341q.f320871d, str2, wr5VarO, 20, null) : new om1.e(0, linkedList, "", str2, wr5VarO, 20, null);
                CheckBox checkBox = cardConsumeSuccessUI.f89340p;
                if (checkBox != null && checkBox.getVisibility() == 0) {
                    if (cardConsumeSuccessUI.f89340p.isChecked()) {
                        g0.INSTANCE.c(11324, "CardConsumeSuccessFollowServices", 0, "", "", 0, 0, "", 0, "");
                    } else {
                        g0.INSTANCE.c(11324, "CardConsumeSuccessView", 0, "", "", 0, 0, "", 0, "");
                    }
                }
                j1.n().f345592b.g(eVar);
            }
        } else if (view.getId() == R.id.nrt) {
            Intent intent = new Intent();
            intent.putExtra("KLabel_range_index", cardConsumeSuccessUI.f89348x);
            intent.putExtra("Klabel_name_list", cardConsumeSuccessUI.f89349y);
            intent.putExtra("Kother_user_name_list", cardConsumeSuccessUI.f89350z);
            intent.putExtra("k_sns_label_ui_title", cardConsumeSuccessUI.getString(R.string.av9));
            intent.putExtra("k_sns_label_ui_style", 0);
            intent.putExtra("KLabel_is_filter_private", true);
            oq4.l.n(cardConsumeSuccessUI, "sns", ".ui.SnsLabelUI", intent, 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/sharecard/ui/CardConsumeSuccessUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
