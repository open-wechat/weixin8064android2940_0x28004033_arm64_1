package xy2;

import com.tencent.mm.sdk.event.IEvent;
import java.io.IOException;

/* loaded from: classes.dex */
public class q extends com.tencent.mm.sdk.event.n {
    public q() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws IOException {
        cz2.c.k();
        return false;
    }
}
