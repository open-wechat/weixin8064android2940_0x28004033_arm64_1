package com.tencent.mm.plugin.fts.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class f3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSWXPayNotifyUI f129754d;

    public f3(FTSWXPayNotifyUI fTSWXPayNotifyUI) {
        this.f129754d = fTSWXPayNotifyUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/FTSWXPayNotifyUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FTSWXPayNotifyUI.f129680v;
        FTSWXPayNotifyUI fTSWXPayNotifyUI = this.f129754d;
        fTSWXPayNotifyUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSServiceNotifyUI", "onSearchDateDetail", null);
        Intent intent = new Intent();
        intent.putExtra("detail_username", "gh_3dfda90e39d6");
        oq4.l.u(fTSWXPayNotifyUI, "com.tencent.mm.chatroom.ui.SelectDateUI", intent, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27229, 1, 3, "", 0, 0, 0);
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/FTSWXPayNotifyUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
