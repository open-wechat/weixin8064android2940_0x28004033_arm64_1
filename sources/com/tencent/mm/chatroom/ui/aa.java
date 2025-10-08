package com.tencent.mm.chatroom.ui;

import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* loaded from: classes12.dex */
public class aa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ba f61096d;

    public aa(ba baVar) {
        this.f61096d = baVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ba baVar = this.f61096d;
        baVar.f61122d.f61025n.setVisibility(8);
        SelectDateUI selectDateUI = baVar.f61122d;
        DayPickerView dayPickerView = selectDateUI.f61019e;
        long jCurrentTimeMillis = selectDateUI.f61022h;
        if (jCurrentTimeMillis == -1) {
            jCurrentTimeMillis = System.currentTimeMillis() * 1000;
        }
        dayPickerView.setBeginDate(jCurrentTimeMillis);
        SelectDateUI selectDateUI2 = baVar.f61122d;
        DayPickerView dayPickerView2 = selectDateUI2.f61019e;
        Collection<km.a> collectionValues = selectDateUI2.f61021g.values();
        dayPickerView2.W1 = selectDateUI2;
        dayPickerView2.setUpAdapter(collectionValues);
        dayPickerView2.setAdapter(dayPickerView2.V1);
        int itemCount = dayPickerView2.V1.getItemCount() - 1;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(itemCount));
        Collections.reverse(arrayList);
        ie0.a.d(dayPickerView2, arrayList.toArray(), "com/tencent/mm/chatroom/ui/DayPickerView", "setController", "(Lcom/tencent/mm/chatroom/adapter/DatePickerController;Ljava/util/Collection;)V", "Undefined", "scrollToPosition", "(I)V");
        dayPickerView2.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(dayPickerView2, "com/tencent/mm/chatroom/ui/DayPickerView", "setController", "(Lcom/tencent/mm/chatroom/adapter/DatePickerController;Ljava/util/Collection;)V", "Undefined", "scrollToPosition", "(I)V");
        dayPickerView2.V1.notifyDataSetChanged();
        if (baVar.f61122d.f61021g.size() == 0) {
            baVar.f61122d.f61024m.setVisibility(0);
            baVar.f61122d.f61019e.setVisibility(8);
            baVar.f61122d.f61025n.setVisibility(8);
            SelectDateUI selectDateUI3 = baVar.f61122d;
            selectDateUI3.f61024m.setText(selectDateUI3.getString(R.string.b5e));
            return;
        }
        baVar.f61122d.f61024m.setVisibility(8);
        baVar.f61122d.f61019e.setVisibility(0);
        int[] iArrK6 = baVar.f61122d.K6();
        if (iArrK6 == null) {
            int[] nowDate = baVar.f61122d.f61019e.getNowDate();
            baVar.f61122d.M6(nowDate[0], nowDate[1] + 1);
            baVar.f61122d.f61025n.setVisibility(0);
        } else if (iArrK6.length == 2) {
            baVar.f61122d.M6(iArrK6[0], iArrK6[1]);
            baVar.f61122d.f61025n.setVisibility(0);
        }
    }
}
