package a44;

import android.content.Context;
import com.tencent.mm.autogen.events.AggressiveCleanCacheEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class a extends n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws Throwable {
        AggressiveCleanCacheEvent event = (AggressiveCleanCacheEvent) iEvent;
        o.g(event, "event");
        m2.j("MicroMsg.DynamicBackgroundAggressiveCleanEventListener", "aggressiveCleanEventListener: has trigger aggressive clean", null);
        d dVar = d.f981a;
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        dVar.a(context);
        return true;
    }
}
