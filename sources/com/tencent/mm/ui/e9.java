package com.tencent.mm.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class e9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveTalkRoomTipsBar f195430d;

    public e9(LiveTalkRoomTipsBar liveTalkRoomTipsBar) {
        this.f195430d = liveTalkRoomTipsBar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/LiveTalkRoomTipsBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = LiveTalkRoomTipsBar.f185297v;
        this.f195430d.getClass();
        ie0.a.h(this, "com/tencent/mm/ui/LiveTalkRoomTipsBar$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
