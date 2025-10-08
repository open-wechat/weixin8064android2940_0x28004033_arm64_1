package com.tencent.mm.plugin.setting.ui.setting;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class to implements tw4.o9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UnfamiliarContactDetailUI f152051d;

    public to(UnfamiliarContactDetailUI unfamiliarContactDetailUI) {
        this.f152051d = unfamiliarContactDetailUI;
    }

    @Override // tw4.o9
    public void Q0(String str) {
        UnfamiliarContactDetailUI unfamiliarContactDetailUI = this.f152051d;
        HashMap map = unfamiliarContactDetailUI.f151359s;
        int iIntValue = (map == null || !map.containsKey(str)) ? -1 : ((Integer) map.get(str)).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UnfamiliarContactUI", "[onScollBarTouch] showHead:%s pos:%s", str, Integer.valueOf(iIntValue));
        if (iIntValue != -1) {
            RecyclerView recyclerView = unfamiliarContactDetailUI.f151351h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$7", "onScollBarTouch", "(Ljava/lang/String;)V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI$7", "onScollBarTouch", "(Ljava/lang/String;)V", "Undefined", "scrollToPosition", "(I)V");
        }
    }
}
