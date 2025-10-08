package wh4;

import bv4.n0;
import com.tencent.mm.plugin.websearch.r1;
import com.tencent.mm.sdk.event.IEvent;
import mh4.b1;
import mh4.i2;

/* loaded from: classes.dex */
public class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        i2.f(null, 3, 0L, null, false);
        ((r1) ((b1) n0.c(b1.class))).da();
        return false;
    }
}
