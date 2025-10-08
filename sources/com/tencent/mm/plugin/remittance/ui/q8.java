package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.LaunchAAEvent;
import dl.ni;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class q8 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f148605d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f148606e;

    /* renamed from: f */
    public final /* synthetic */ SelectRemittanceContactUI f148607f;

    public q8(SelectRemittanceContactUI selectRemittanceContactUI, String str, ArrayList arrayList) {
        this.f148607f = selectRemittanceContactUI;
        this.f148605d = str;
        this.f148606e = arrayList;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectRemittanceContactUI", "onDialogClick() ok", null);
        int i17 = SelectRemittanceContactUI.f148282J;
        SelectRemittanceContactUI selectRemittanceContactUI = this.f148607f;
        selectRemittanceContactUI.getClass();
        LaunchAAEvent launchAAEvent = new LaunchAAEvent();
        ni niVar = launchAAEvent.f51810g;
        niVar.f213670a = selectRemittanceContactUI;
        niVar.f213671b = this.f148606e;
        niVar.f213672c = this.f148605d;
        launchAAEvent.e();
    }
}
