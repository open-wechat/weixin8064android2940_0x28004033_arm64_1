package oe4;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.autogen.events.WCPayStartBalanceFetchEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import he4.h;

/* loaded from: classes10.dex */
public class f extends n {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.wallet_core.g f319199d;

    public f() {
        super(0);
        this.f319199d = new e(this);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        Bundle bundle = new Bundle();
        bundle.putInt("key_balance_fetch_scene", 1);
        com.tencent.mm.wallet_core.a.j((Activity) ((WCPayStartBalanceFetchEvent) iEvent).f52290g.f212360a, h.class, bundle, this.f319199d);
        return false;
    }
}
