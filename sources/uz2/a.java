package uz2;

import com.tencent.mm.autogen.events.AggressiveCleanCacheEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes5.dex */
public final class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        AggressiveCleanCacheEvent event = (AggressiveCleanCacheEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        m2.j("MicroMsg.AggressiveCleanEventListener", "aggressiveCleanEventListener: has trigger aggressive clean", null);
        j1.u().d().x(y2.USERINFO_FINDER_SYNC_KEYBUF2_STRING_SYNC, "");
        j1.u().d().x(y2.USERINFO_FINDER_SYNC_LAST_BUFF_STRING_SYNC, "");
        return true;
    }
}
