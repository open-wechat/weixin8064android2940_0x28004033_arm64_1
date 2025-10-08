package com.tencent.mm.plugin.scanner.model;

import android.os.Bundle;
import com.tencent.mm.autogen.events.NotifyDealQBarStrResultEvent;
import dl.kl;

/* loaded from: classes3.dex */
public class v implements wn3.h {
    public v(w wVar) {
    }

    @Override // wn3.h
    public void a(int i16, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExternRequestDealQBarStrHandler", "Deal QBar String notify, id:%d", Integer.valueOf(i16));
        NotifyDealQBarStrResultEvent notifyDealQBarStrResultEvent = new NotifyDealQBarStrResultEvent();
        kl klVar = notifyDealQBarStrResultEvent.f51885g;
        klVar.f213423c = i16;
        klVar.f213422b = w.f149733m;
        klVar.f213421a = w.f149732i;
        klVar.f213424d = bundle;
        notifyDealQBarStrResultEvent.e();
    }
}
