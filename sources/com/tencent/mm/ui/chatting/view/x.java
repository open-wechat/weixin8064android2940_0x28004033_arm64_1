package com.tencent.mm.ui.chatting.view;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.l3;

/* loaded from: classes7.dex */
public final class x implements l3 {

    /* renamed from: a */
    public final /* synthetic */ h0 f190401a;

    public x(h0 h0Var) {
        this.f190401a = h0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        k kVar = this.f190401a.f190358l;
        if (kVar != null) {
            kVar.onCancel();
        }
        m2.j("MicroMsg.Remind.MMRemindDatePickerRemake", "cancel", null);
    }
}
