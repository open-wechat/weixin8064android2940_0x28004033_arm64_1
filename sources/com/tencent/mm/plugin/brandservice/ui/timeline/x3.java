package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes12.dex */
public class x3 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ BizTimeLineNewMsgUI f89172d;

    public x3(BizTimeLineNewMsgUI bizTimeLineNewMsgUI) {
        this.f89172d = bizTimeLineNewMsgUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() != 1) {
            return;
        }
        BizTimeLineNewMsgUI bizTimeLineNewMsgUI = this.f89172d;
        if (bizTimeLineNewMsgUI.f88660u != null) {
            bu0.x2.Sa().G0(bizTimeLineNewMsgUI.f88660u.field_msgId, false, true);
        }
    }
}
