package com.tencent.mm.ui.chatting.view;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.l3;

/* loaded from: classes7.dex */
public class s implements l3 {

    /* renamed from: a */
    public final /* synthetic */ u f190392a;

    public s(u uVar) {
        this.f190392a = uVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        k kVar = this.f190392a.f190398e;
        if (kVar != null) {
            kVar.onCancel();
            m2.j("MicroMsg.MMRemindDatePicker", "onClick cancel", null);
        }
    }
}
