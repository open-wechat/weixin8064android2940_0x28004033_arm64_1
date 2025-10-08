package com.tencent.mm.ui.chatting.view;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.l3;

/* loaded from: classes7.dex */
public class t implements l3 {

    /* renamed from: a */
    public final /* synthetic */ u f190393a;

    public t(u uVar) {
        this.f190393a = uVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        u uVar = this.f190393a;
        k kVar = uVar.f190398e;
        if (kVar != null) {
            kVar.a(uVar.f190394a.getSelectCalendar().getTimeInMillis());
            m2.j("MicroMsg.MMRemindDatePicker", "onClick ok", null);
        }
    }
}
