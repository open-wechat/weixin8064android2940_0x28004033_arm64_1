package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes9.dex */
class FTS5SearchFeatureLogic$2 extends IListener<CheckResUpdateCacheFileEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f129240d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FTS5SearchFeatureLogic$2(z0 z0Var, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f129240d = z0Var;
        this.__eventId = 905296653;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = (CheckResUpdateCacheFileEvent) iEvent;
        dl.s2 s2Var = checkResUpdateCacheFileEvent.f51400g;
        if (s2Var.f214046a == 35 && s2Var.f214047b == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchFeatureLogic", "CheckResUpdateCacheFileEvent: %s", s2Var.f214048c);
            ((rd5.t0) rd5.t0.f344539d).h(new w0(this, checkResUpdateCacheFileEvent), "FTS.updateFeatureList");
        }
        return true;
    }
}
