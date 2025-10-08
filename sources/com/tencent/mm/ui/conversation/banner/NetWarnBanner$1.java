package com.tencent.mm.ui.conversation.banner;

import com.tencent.mm.autogen.events.NetworkDiagnoseResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x3;
import dl.yk;

/* loaded from: classes10.dex */
class NetWarnBanner$1 extends IListener<NetworkDiagnoseResultEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f194589d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetWarnBanner$1(k0 k0Var, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f194589d = k0Var;
        this.__eventId = 829538561;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        yk ykVar = ((NetworkDiagnoseResultEvent) iEvent).f51873g;
        int i16 = ykVar.f214654b;
        int i17 = ykVar.f214653a;
        k0 k0Var = this.f194589d;
        if (i16 == 0) {
            k0Var.f194638y = 33;
            k0Var.f194639z = i17 == 0;
        } else if (i16 == 1) {
            k0Var.f194638y = 66;
            k0Var.A = i17 == 0;
        } else if (i16 == 2) {
            k0Var.B = i17 == 0;
        }
        if (ykVar.f214655c) {
            k0Var.f194638y = 0;
            k0Var.f194637x = 0;
            k0Var.C = ykVar.f214656d;
            e4 e4Var = k0Var.D;
            if (e4Var != null) {
                e4Var.d();
                k0Var.D = null;
            }
            x3.h(new e0(this));
        }
        x3.h(new f0(this));
        return false;
    }
}
