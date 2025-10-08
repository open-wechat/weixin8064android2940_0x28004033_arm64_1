package j63;

import android.text.TextUtils;
import android.view.Surface;
import bv4.n0;
import java.util.concurrent.ConcurrentSkipListSet;
import na0.t;
import na0.z;

/* loaded from: classes14.dex */
public class q implements p {

    /* renamed from: a */
    public i63.a f277646a;

    /* renamed from: b */
    public Surface f277647b;

    /* renamed from: c */
    public int f277648c = 2;

    static {
        new ConcurrentSkipListSet();
    }

    @Override // j63.p
    public q63.b b() {
        return new q63.a();
    }

    @Override // j63.p
    public p63.c c() {
        ((t) ((oa0.r) n0.c(oa0.r.class))).getClass();
        return (p63.h) ((oh5.n) ((z) n0.c(z.class)).f309521g).getValue();
    }

    public final void d(o63.b mediaSource, i63.a videoFileStateCache) {
        kotlin.jvm.internal.o.g(mediaSource, "mediaSource");
        kotlin.jvm.internal.o.g(videoFileStateCache, "videoFileStateCache");
        this.f277646a = videoFileStateCache;
    }

    public i63.a e() {
        i63.a aVar = this.f277646a;
        if (aVar != null) {
            return aVar;
        }
        kotlin.jvm.internal.o.o("videoFileStateCache");
        throw null;
    }

    public String f(String str) {
        if (TextUtils.isEmpty(str)) {
            return "MM-OPC";
        }
        return "MM-OPC-" + str;
    }
}
