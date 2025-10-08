package com.tencent.mm.smiley;

import com.tencent.mm.autogen.events.MMTrimMemoryEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public final class e {

    /* renamed from: b */
    public static final /* synthetic */ int f182757b = 0;

    /* renamed from: a */
    public EmojiDrawableBitmapRepo$MMTrimMemoryEventListener f182758a;

    static {
        vj0.b.s();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.tencent.mm.sdk.event.IListener, com.tencent.mm.smiley.EmojiDrawableBitmapRepo$MMTrimMemoryEventListener] */
    public e(kotlin.jvm.internal.i iVar) {
        EmojiDrawableBitmapRepo$MMTrimMemoryEventListener emojiDrawableBitmapRepo$MMTrimMemoryEventListener = this.f182758a;
        if (emojiDrawableBitmapRepo$MMTrimMemoryEventListener != null) {
            emojiDrawableBitmapRepo$MMTrimMemoryEventListener.dead();
        }
        ?? r16 = new IListener<MMTrimMemoryEvent>(this) { // from class: com.tencent.mm.smiley.EmojiDrawableBitmapRepo$MMTrimMemoryEventListener

            /* renamed from: d, reason: collision with root package name */
            public final WeakReference f182726d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(com.tencent.mm.app.b0.f50648d);
                kotlin.jvm.internal.o.g(this, "target");
                this.f182726d = new WeakReference(this);
                this.__eventId = 708811463;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MMTrimMemoryEvent event = (MMTrimMemoryEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                if (((e) this.f182726d.get()) != null) {
                    m2.e("MicroMsg.EmojiDrawableBitmapRepo", "received MMTrimMemoryEvent: EmojiDrawableBitmapRepo", null);
                    StringBuilder sb6 = new StringBuilder("received MMTrimMemoryEvent: clear cache size:");
                    bq.q qVar = bq.q.f17332a;
                    bq.r rVar = bq.q.f17333b;
                    sb6.append(rVar.b(false));
                    m2.e("MicroMsg.EmojiDrawableBitmapRepo", sb6.toString(), null);
                    rVar.a(false);
                } else {
                    m2.j("MicroMsg.EmojiDrawableBitmapRepo", "received MMTrimMemoryEvent: EmojiDrawableBitmapRepo was gone", null);
                    dead();
                    int i16 = e.f182757b;
                    d.f182746a.f182758a = null;
                }
                return false;
            }
        };
        this.f182758a = r16;
        r16.alive();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.drawable.Drawable a(com.tencent.mm.smiley.z0 r12, boolean r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.smiley.e.a(com.tencent.mm.smiley.z0, boolean):android.graphics.drawable.Drawable");
    }
}
