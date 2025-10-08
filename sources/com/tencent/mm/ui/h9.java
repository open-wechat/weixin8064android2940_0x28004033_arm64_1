package com.tencent.mm.ui;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class h9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LiveTalkRoomTipsBar f195630d;

    public h9(LiveTalkRoomTipsBar liveTalkRoomTipsBar) {
        this.f195630d = liveTalkRoomTipsBar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/LiveTalkRoomTipsBar$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = LiveTalkRoomTipsBar.f185297v;
        LiveTalkRoomTipsBar liveTalkRoomTipsBar = this.f195630d;
        liveTalkRoomTipsBar.c(true, true);
        com.tencent.mm.ui.report.g0 g0Var = com.tencent.mm.ui.report.g0.f196499a;
        String str = liveTalkRoomTipsBar.f185311t;
        liveTalkRoomTipsBar.getClass();
        throw null;
    }
}
