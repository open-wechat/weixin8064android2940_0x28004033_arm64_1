package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.autogen.events.FinderEnhanceActionEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class zf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.j8 f99398d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ag f99399e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zf(com.tencent.mm.plugin.finder.feed.j8 j8Var, ag agVar) {
        super(0);
        this.f99398d = j8Var;
        this.f99399e = agVar;
    }

    @Override // di5.a
    public Object invoke() {
        final MMActivity f115726d = this.f99398d.getF115726d();
        final ag agVar = this.f99399e;
        return new IListener<FinderEnhanceActionEvent>(f115726d) { // from class: com.tencent.mm.plugin.finder.convert.FinderFeedFullVideoConvert$listener$2$1
            {
                this.__eventId = -1276602516;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderEnhanceActionEvent event = (FinderEnhanceActionEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new yf(agVar, event));
                return false;
            }
        };
    }
}
