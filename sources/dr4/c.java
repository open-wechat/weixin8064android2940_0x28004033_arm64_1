package dr4;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class c extends e {
    @Override // hr4.s
    public void a() {
        List list = this.f264616a;
        ((ArrayList) list).add(new hr4.p(".cmd.diagnostic.MemoryHook.$enable", false));
        ((ArrayList) list).add(new hr4.p(".cmd.diagnostic.PthreadHook.$enable", false));
        ((ArrayList) list).add(new hr4.q(".cmd.diagnostic.MemoryHook.crash", Integer.MAX_VALUE));
        ((ArrayList) list).add(new hr4.q(".cmd.diagnostic.PthreadHook.crash", Integer.MAX_VALUE));
    }
}
