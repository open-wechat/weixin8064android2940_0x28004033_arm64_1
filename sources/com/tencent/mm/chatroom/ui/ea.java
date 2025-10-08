package com.tencent.mm.chatroom.ui;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public class ea implements com.tencent.mm.ui.widget.picker.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.picker.b0 f61220a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SelectDateUI f61221b;

    public ea(SelectDateUI selectDateUI, com.tencent.mm.ui.widget.picker.b0 b0Var) {
        this.f61221b = selectDateUI;
        this.f61220a = b0Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.z
    public void onResult(boolean z16, Object obj, Object obj2) throws NumberFormatException {
        if ((obj instanceof String) && (obj2 instanceof String)) {
            int i16 = Integer.parseInt((String) obj);
            int i17 = Integer.parseInt((String) obj2) - 1;
            SelectDateUI selectDateUI = this.f61221b;
            gm.d dVar = selectDateUI.f61019e.V1;
            int iIntValue = (((i16 - dVar.f254300g.get(1)) * 12) + i17) - dVar.f254303m.intValue();
            if (iIntValue < 0) {
                iIntValue = 0;
            }
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) selectDateUI.f61019e.getLayoutManager();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList);
            ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/chatroom/ui/SelectDateUI", "scrollToYearAndMonth", "(II)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/chatroom/ui/SelectDateUI", "scrollToYearAndMonth", "(II)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
        this.f61220a.d();
    }
}
