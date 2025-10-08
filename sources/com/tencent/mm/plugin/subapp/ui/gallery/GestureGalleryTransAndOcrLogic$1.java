package com.tencent.mm.plugin.subapp.ui.gallery;

import androidx.lifecycle.y;
import com.tencent.mm.autogen.events.ScanTranslationResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes3.dex */
class GestureGalleryTransAndOcrLogic$1 extends IListener<ScanTranslationResultEvent> {

    /* renamed from: d */
    public final /* synthetic */ j f162278d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureGalleryTransAndOcrLogic$1(j jVar, y yVar) {
        super(yVar);
        this.f162278d = jVar;
        this.__eventId = -1699517927;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        ScanTranslationResultEvent scanTranslationResultEvent = (ScanTranslationResultEvent) iEvent;
        m2.j("MicroMsg.GestureGalleryTransLogic", "scanTranslationResult %d, %s", Integer.valueOf(scanTranslationResultEvent.f52085g.f212513a), Boolean.valueOf(scanTranslationResultEvent.f52085g.f212515c));
        x3.h(new a(this, scanTranslationResultEvent));
        return true;
    }
}
