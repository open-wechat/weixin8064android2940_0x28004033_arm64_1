package ay0;

import com.tencent.mm.sdk.platformtools.m2;
import eo4.e;
import rg0.j1;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final long f10290a;

    static {
        int iB = ((com.tencent.mm.plugin.zero.a) ((e) j1.s(e.class))).b().b("OpenImKefuContactUpdateInterval_Second", 86400);
        if (iB > 0) {
            f10290a = iB;
        }
        m2.j("MicroMsg.OpenImKefuConfigManager", "initOpenImKefuConfig configUpdateInterval: " + iB + ", finalUpdateInterval: " + f10290a, null);
    }
}
