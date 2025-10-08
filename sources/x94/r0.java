package x94;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes13.dex */
public class r0 {

    /* renamed from: a */
    public b f421739a;

    /* renamed from: b */
    public String f421740b;

    /* renamed from: e */
    public int f421743e = 0;

    /* renamed from: c */
    public final Map f421741c = Collections.synchronizedMap(new HashMap());

    /* renamed from: d */
    public final Set f421742d = Collections.synchronizedSet(new HashSet());

    public final long a(long j16, long j17) {
        if (j17 != 0) {
            return (j16 * 100) / j17;
        }
        return 0L;
    }

    public void b() {
        Iterator it = this.f421742d.iterator();
        while (it.hasNext()) {
            ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).ga((String) it.next());
        }
    }

    public void c(b bVar) {
        int i16 = this.f421743e + 1;
        this.f421743e = i16;
        m2.j("MicroMsg.TopStory.TopStoryPreloadMgr", "onUICreate %d", Integer.valueOf(i16));
        this.f421739a = bVar;
        this.f421740b = h94.b0.j(bVar.v0().f402230r);
    }

    public void d() {
        int i16 = this.f421743e - 1;
        this.f421743e = i16;
        m2.j("MicroMsg.TopStory.TopStoryPreloadMgr", "onUIDestroy %d", Integer.valueOf(i16));
        if (this.f421743e <= 0) {
            b();
            this.f421742d.clear();
            ot4.d.b(new o0(this, this.f421740b), "TopStory.DeleteVideoFolderTask");
            this.f421739a = null;
        }
    }
}
