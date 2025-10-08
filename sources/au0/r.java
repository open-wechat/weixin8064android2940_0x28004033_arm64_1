package au0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;

/* loaded from: classes10.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final r f9243d = new r();

    @Override // java.lang.Runnable
    public final void run() {
        m2.s("MicroMsg.NetSceneQueueTracker", "NetSceneInspect jam restore checking task - run", null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ((kl0.k0) ((j0) bv4.n0.c(j0.class))).aa(linkedHashMap);
        zn.a.a(10001, "errNetScene", null, linkedHashMap, "jam", "2");
    }
}
