package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.autogen.events.UgcEmojiChangedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import dl.kz;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.af0;

/* loaded from: classes9.dex */
public final class i2 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f97980d = kotlinx.coroutines.y0.b();

    /* renamed from: e, reason: collision with root package name */
    public final IListener f97981e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerView f97982f;

    public i2(final sf2.o0 o0Var, final ArrayList arrayList, final WxRecyclerView wxRecyclerView) {
        this.f97982f = wxRecyclerView;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f97981e = new IListener<UgcEmojiChangedEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.convert.FinderEmojiSingleSummaryConvert$onBindViewHolder$2$eventListener$1
            {
                this.__eventId = -664387125;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                kz kzVar;
                Object next;
                UgcEmojiChangedEvent event = (UgcEmojiChangedEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                Iterator it = o0Var.f355497d.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    kzVar = event.f52247g;
                    if (!zHasNext) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    String str = ((af0) next).f394713d;
                    kzVar.getClass();
                    if (kotlin.jvm.internal.o.b(str, null)) {
                        break;
                    }
                }
                if (next == null) {
                    return false;
                }
                kzVar.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderEmojiSingleSummaryConvert", "UgcEmojiChangedEvent: null", null);
                kotlinx.coroutines.l.d(this.f97980d, null, null, new h2(event, arrayList, o0Var, wxRecyclerView, null), 3, null);
                return false;
            }
        };
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        this.f97981e.alive();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlinx.coroutines.y0.e(this.f97980d, null, 1, null);
        this.f97981e.dead();
        this.f97982f.removeOnAttachStateChangeListener(this);
    }
}
