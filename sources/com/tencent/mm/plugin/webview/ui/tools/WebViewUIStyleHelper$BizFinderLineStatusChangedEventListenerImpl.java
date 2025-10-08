package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.autogen.events.BizFinderLineStatusChangedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
class WebViewUIStyleHelper$BizFinderLineStatusChangedEventListenerImpl extends IListener<BizFinderLineStatusChangedEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f173823d;

    public WebViewUIStyleHelper$BizFinderLineStatusChangedEventListenerImpl(ed edVar) {
        super(com.tencent.mm.app.b0.f50648d);
        this.f173823d = new WeakReference(edVar);
        this.__eventId = -1230141771;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        WeakReference weakReference = this.f173823d;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIStyleHelper", "callback", null);
        ((ed) weakReference.get()).n();
        return false;
    }
}
