package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.FeedMegaVideoAnimPlayEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes2.dex */
public final class py extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f127452d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qy f127453e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py(AppCompatActivity appCompatActivity, qy qyVar) {
        super(0);
        this.f127452d = appCompatActivity;
        this.f127453e = qyVar;
    }

    @Override // di5.a
    public Object invoke() {
        final AppCompatActivity appCompatActivity = this.f127452d;
        final qy qyVar = this.f127453e;
        return new IListener<FeedMegaVideoAnimPlayEvent>(appCompatActivity) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderProjectionScreenUIC$videoEndListener$2$1
            {
                this.__eventId = -1291074182;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedMegaVideoAnimPlayEvent event = (FeedMegaVideoAnimPlayEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                if (!event.f51596g.f212920d) {
                    return false;
                }
                ah0.v.V(new oy(qyVar, event));
                return false;
            }
        };
    }
}
