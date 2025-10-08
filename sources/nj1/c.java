package nj1;

import com.tencent.mm.autogen.events.LocalCheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import dl.ej;
import java.io.IOException;
import kj1.y;

/* loaded from: classes6.dex */
public class c extends n {
    public c() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws IOException {
        LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent = (LocalCheckResUpdateCacheFileEvent) iEvent;
        if (localCheckResUpdateCacheFileEvent == null) {
            return false;
        }
        ej ejVar = localCheckResUpdateCacheFileEvent.f51827g;
        if (ejVar.f212721a != 73 || ejVar.f212722b != 1) {
            return false;
        }
        y.Fa(ejVar.f212723c, true);
        return false;
    }
}
