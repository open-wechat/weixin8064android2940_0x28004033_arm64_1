package com.tencent.mm.plugin.profile.ui.tab;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.ExDeviceBindHardDeviceEvent;
import dl.a5;
import nt0.n8;

/* loaded from: classes7.dex */
public class w implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f145462d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f145463e;

    public w(v vVar, com.tencent.mm.modelbase.n1 n1Var) {
        this.f145463e = vVar;
        this.f145462d = n1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n8.e().s(536, this.f145463e);
        ExDeviceBindHardDeviceEvent exDeviceBindHardDeviceEvent = new ExDeviceBindHardDeviceEvent();
        a5 a5Var = exDeviceBindHardDeviceEvent.f51460g;
        a5Var.f212280c = 2;
        a5Var.f212281d = this.f145462d;
        exDeviceBindHardDeviceEvent.e();
    }
}
