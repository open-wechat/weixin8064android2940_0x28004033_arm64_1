package com.tencent.mm.plugin.fav.ui;

import com.tencent.mm.autogen.events.ScanTranslationResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes3.dex */
class PhotoTransControl$1 extends IListener<ScanTranslationResultEvent> {

    /* renamed from: d */
    public final /* synthetic */ xb f94891d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoTransControl$1(xb xbVar, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f94891d = xbVar;
        this.__eventId = -1699517927;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        ScanTranslationResultEvent scanTranslationResultEvent = (ScanTranslationResultEvent) iEvent;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PhotoTransControl", "scanTranslationResult %d, %s", Integer.valueOf(scanTranslationResultEvent.f52085g.f212513a), Boolean.valueOf(scanTranslationResultEvent.f52085g.f212515c));
        com.tencent.mm.sdk.platformtools.x3.h(new rb(this, scanTranslationResultEvent));
        return true;
    }
}
