package com.tencent.mm.ui.chatting.view;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.wepicker.RemindTimePickerRemake;
import java.util.Calendar;

/* loaded from: classes7.dex */
public final class y implements l3 {

    /* renamed from: a */
    public final /* synthetic */ h0 f190402a;

    public y(h0 h0Var) {
        this.f190402a = h0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        Calendar selectCalendar;
        h0 h0Var = this.f190402a;
        RemindTimePickerRemake remindTimePickerRemake = h0Var.f190354h;
        long timeInMillis = (remindTimePickerRemake == null || (selectCalendar = remindTimePickerRemake.getSelectCalendar()) == null) ? 0L : selectCalendar.getTimeInMillis();
        h0Var.f190360n.f56295j = timeInMillis / 1000;
        k kVar = h0Var.f190358l;
        if (kVar != null) {
            kVar.a(timeInMillis);
        }
        m2.j("MicroMsg.Remind.MMRemindDatePickerRemake", "ok", null);
    }
}
