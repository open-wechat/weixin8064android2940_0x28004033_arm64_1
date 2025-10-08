package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.autogen.events.FinderShareCloseEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class ChattingItemAppMsgMegaVideo$ShareCloseListener extends IListener<FinderShareCloseEvent> {

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f190404d;

    /* renamed from: e, reason: collision with root package name */
    public long f190405e;

    public ChattingItemAppMsgMegaVideo$ShareCloseListener() {
        super(com.tencent.mm.app.b0.f50648d);
        this.__eventId = -493502581;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        View view;
        dead();
        ((FinderShareCloseEvent) iEvent).f51668g.getClass();
        if (0 == this.f190405e && (view = (View) this.f190404d.get()) != null) {
            view.animate().cancel();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMegaVideo$ShareCloseListener", "callback", "(Lcom/tencent/mm/autogen/events/FinderShareCloseEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgMegaVideo$ShareCloseListener", "callback", "(Lcom/tencent/mm/autogen/events/FinderShareCloseEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.animate().alpha(1.0f).setStartDelay(240L).setDuration(400L).start();
        }
        return false;
    }
}
