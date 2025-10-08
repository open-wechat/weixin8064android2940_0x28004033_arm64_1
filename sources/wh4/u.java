package wh4;

import com.tencent.mm.autogen.events.DestroyPreloadedWebViewEvent;
import com.tencent.mm.autogen.events.LocalCheckResUpdateCacheFileEvent;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.event.IEvent;
import dl.c4;
import dl.ej;

/* loaded from: classes6.dex */
public class u extends com.tencent.mm.sdk.event.n {
    public u() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent = (LocalCheckResUpdateCacheFileEvent) iEvent;
        ej ejVar = localCheckResUpdateCacheFileEvent.f51827g;
        int i16 = ejVar.f212721a;
        int i17 = 1;
        if (i16 != 27 || ejVar.f212722b != 1) {
            if (i16 != 27 || ejVar.f212722b != 2) {
                if (i16 == 62 && ejVar.f212722b == 1) {
                    i17 = 2;
                } else if (i16 == 40 && ejVar.f212722b == 1) {
                    i17 = 3;
                } else if (i16 == 64 && ejVar.f212722b == 1) {
                    i17 = 4;
                } else if (i16 == 66 && ejVar.f212722b == 1) {
                    i17 = 5;
                } else if (i16 == 79 && ejVar.f212722b == 1) {
                    i17 = 6;
                } else if (i16 == 85 && ejVar.f212722b == 1) {
                    i17 = 7;
                } else if (i16 == 84 && ejVar.f212722b == 1) {
                    i17 = 8;
                } else if (i16 == 84 && ejVar.f212722b == 2) {
                    i17 = 11;
                } else if (i16 == 95 && ejVar.f212722b == 1) {
                    i17 = 9;
                } else if (i16 == 79 && ejVar.f212722b == 2) {
                    i17 = 10;
                }
            }
            return false;
        }
        DestroyPreloadedWebViewEvent destroyPreloadedWebViewEvent = new DestroyPreloadedWebViewEvent();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c4 c4Var = destroyPreloadedWebViewEvent.f51436g;
        c4Var.f212463a = jCurrentTimeMillis;
        c4Var.f212464b = true;
        destroyPreloadedWebViewEvent.e();
        i17 = 0;
        o1.f(i17).d(localCheckResUpdateCacheFileEvent.f51827g.f212723c);
        return false;
    }
}
