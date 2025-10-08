package com.tencent.mm.chatroom.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class da implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SelectDateUI f61205d;

    public da(SelectDateUI selectDateUI) {
        this.f61205d = selectDateUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/SelectDateUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SelectDateUI selectDateUI = this.f61205d;
        int[] beginDate = selectDateUI.f61019e.getBeginDate();
        if (beginDate != null) {
            int[] nowDate = selectDateUI.f61019e.getNowDate();
            int[] iArrK6 = selectDateUI.K6();
            int i16 = beginDate[0];
            int i17 = nowDate[0];
            if (i16 <= i17 && (i16 != i17 || beginDate[1] <= nowDate[1])) {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int i18 = nowDate[0];
                while (i18 >= beginDate[0]) {
                    arrayList2.add(String.valueOf(i18));
                    ArrayList arrayList4 = new ArrayList();
                    int i19 = i18 == beginDate[0] ? beginDate[1] + 1 : 1;
                    for (int i26 = i18 == nowDate[0] ? nowDate[1] + 1 : 12; i26 >= i19; i26--) {
                        arrayList4.add(String.valueOf(i26));
                    }
                    arrayList3.add(arrayList4);
                    i18--;
                }
                com.tencent.mm.ui.widget.picker.b0 b0Var = new com.tencent.mm.ui.widget.picker.b0(selectDateUI, arrayList2, arrayList3);
                b0Var.g(View.inflate(selectDateUI, R.layout.e1j, null));
                int iIndexOf = arrayList2.indexOf(String.valueOf(iArrK6[0]));
                int iIndexOf2 = (iIndexOf < 0 || iIndexOf >= arrayList3.size() || arrayList3.get(iIndexOf) == null) ? -1 : ((List) arrayList3.get(iIndexOf)).indexOf(String.valueOf(iArrK6[1]));
                if (iIndexOf != -1 && iIndexOf2 != -1) {
                    b0Var.j(iIndexOf, iIndexOf2);
                } else if (iIndexOf != -1) {
                    b0Var.i(iIndexOf);
                }
                b0Var.f198850t = new ea(selectDateUI, b0Var);
                b0Var.l();
            }
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/SelectDateUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
