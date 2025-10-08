package com.tencent.mm.plugin.remittance.ui;

import com.tencent.mm.autogen.events.LaunchAAEvent;
import dl.ni;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class t8 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ String f148654a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f148655b;

    /* renamed from: c */
    public final /* synthetic */ SelectRemittanceContactUI f148656c;

    public t8(SelectRemittanceContactUI selectRemittanceContactUI, String str, ArrayList arrayList) {
        this.f148656c = selectRemittanceContactUI;
        this.f148654a = str;
        this.f148655b = arrayList;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        if (!z16) {
            SelectRemittanceContactUI.n7(13);
            return;
        }
        int i17 = SelectRemittanceContactUI.f148282J;
        SelectRemittanceContactUI selectRemittanceContactUI = this.f148656c;
        selectRemittanceContactUI.getClass();
        LaunchAAEvent launchAAEvent = new LaunchAAEvent();
        ni niVar = launchAAEvent.f51810g;
        niVar.f213670a = selectRemittanceContactUI;
        niVar.f213671b = this.f148655b;
        niVar.f213672c = this.f148654a;
        launchAAEvent.e();
        SelectRemittanceContactUI.n7(12);
    }
}
