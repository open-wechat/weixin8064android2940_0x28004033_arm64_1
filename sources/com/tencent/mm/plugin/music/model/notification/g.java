package com.tencent.mm.plugin.music.model.notification;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public MMMusicPlayerService f141830a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f141831b = false;

    /* renamed from: c, reason: collision with root package name */
    public IListener f141832c;

    public void a() {
        m2.j("MicroMsg.Music.MMMusicNotificationHelper", "initMusicPlayerService", null);
        final b0 b0Var = b0.f50648d;
        IListener<MusicPlayerEvent> iListener = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.music.model.notification.MMMusicNotificationHelper$1
            {
                this.__eventId = -1155728636;
            }

            /* JADX WARN: Removed duplicated region for block: B:66:0x0133  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r7) {
                /*
                    Method dump skipped, instructions count: 346
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.music.model.notification.MMMusicNotificationHelper$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f141832c = iListener;
        iListener.alive();
    }
}
