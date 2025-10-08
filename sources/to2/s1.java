package to2;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class s1 extends d05.o0 {

    /* renamed from: i, reason: collision with root package name */
    public static final r1 f366372i = new r1(null);

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f366373e = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f366374f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f366375g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final HashSet f366376h = new HashSet();

    public final void A3(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.StreamCardVM", "clearAlbumReadFeeds... size=" + this.f366375g.size(), null);
        synchronized (this.f366375g) {
            this.f366375g.clear();
            if (z16) {
                this.f366376h.clear();
            }
        }
    }
}
