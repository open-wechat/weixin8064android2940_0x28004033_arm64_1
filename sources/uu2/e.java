package uu2;

import com.tencent.mm.plugin.game.commlib.j;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        m2.j("ManualLoginListener", "manual force login", null);
        j.a().b(true, 4);
        return false;
    }
}
