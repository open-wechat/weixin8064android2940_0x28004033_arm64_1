package xm2;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import wq4.y62;
import wq4.z62;

/* loaded from: classes14.dex */
public final class t {

    /* renamed from: n, reason: collision with root package name */
    public static final AtomicInteger f425178n = new AtomicInteger();

    /* renamed from: a, reason: collision with root package name */
    public final y64.c f425179a;

    /* renamed from: b, reason: collision with root package name */
    public final FinderThumbPlayerProxy f425180b;

    /* renamed from: c, reason: collision with root package name */
    public int f425181c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicInteger f425182d;

    /* renamed from: e, reason: collision with root package name */
    public final int f425183e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f425184f;

    /* renamed from: g, reason: collision with root package name */
    public long f425185g;

    /* renamed from: h, reason: collision with root package name */
    public long f425186h;

    /* renamed from: i, reason: collision with root package name */
    public long f425187i;

    /* renamed from: j, reason: collision with root package name */
    public float f425188j;

    /* renamed from: k, reason: collision with root package name */
    public dj2.h f425189k;

    /* renamed from: l, reason: collision with root package name */
    public final Map f425190l;

    /* renamed from: m, reason: collision with root package name */
    public final Map f425191m;

    public t(y64.c player, FinderThumbPlayerProxy proxy) {
        Map mapK;
        kotlin.jvm.internal.o.g(player, "player");
        kotlin.jvm.internal.o.g(proxy, "proxy");
        this.f425179a = player;
        this.f425180b = proxy;
        this.f425182d = new AtomicInteger();
        this.f425183e = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Qd().f445052y * 1000;
        this.f425185g = 40000L;
        this.f425188j = 1.0f;
        CopyOnWriteArrayList<y62> copyOnWriteArrayList = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Qd().U;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (y62 y62Var : copyOnWriteArrayList) {
            linkedHashMap.put(Integer.valueOf(y62Var.getInteger(0)), Integer.valueOf(y62Var.getInteger(1) * 1000));
        }
        this.f425190l = linkedHashMap;
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) a20.Qb).getValue()).p()).booleanValue()) {
            mapK = ph5.c1.k(new oh5.l(30000, 25000), new oh5.l(Integer.valueOf(CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL), Integer.valueOf(CodecError.DEQUEUEINPUTBUFFER_ILLEGAL)), new oh5.l(120000, Integer.valueOf(CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL)));
        } else {
            CopyOnWriteArrayList<z62> copyOnWriteArrayList2 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Qd().T;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (z62 z62Var : copyOnWriteArrayList2) {
                linkedHashMap2.put(Integer.valueOf(z62Var.getInteger(0) * 1000), Integer.valueOf(z62Var.getInteger(1) * 1000));
            }
            mapK = linkedHashMap2;
        }
        this.f425191m = mapK;
    }

    public final void a(long j16, String str) {
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) a20.f119146nc).getValue()).p()).booleanValue() && this.f425180b.isViewFocused && j16 >= this.f425183e) {
            long jB = (long) ((j16 * this.f425188j) + b() + c());
            if (jB == this.f425187i) {
                return;
            }
            if (jB > this.f425185g) {
                this.f425185g = jB;
            }
            long j17 = 1000;
            ((y64.f0) this.f425179a).configBufferDurationAsync(this.f425182d.getAndIncrement(), jB * j17, 0L, this.f425185g * j17);
            com.tencent.mm.sdk.platformtools.m2.j(d(), "configBufferMs#" + str + " playSpeed:" + this.f425188j + ' ' + this.f425186h + " -> " + jB + '(' + j16 + " + " + b() + " +" + c() + ") maxLimit:" + this.f425185g + ' ', null);
            this.f425186h = j16;
            this.f425187i = jB;
        }
    }

    public final int b() {
        dj2.g gVar;
        a20 a20Var = a20.f118939a;
        if (!((Boolean) ((o32.g) ((oh5.n) a20.f119131mc).getValue()).p()).booleanValue() || this.f425190l.size() == 0) {
            return 0;
        }
        AtomicInteger atomicInteger = f425178n;
        if (atomicInteger.get() == 0 || !this.f425180b.f122880q) {
            return 0;
        }
        dj2.h hVar = this.f425189k;
        int i16 = (hVar == null || (gVar = hVar.f211922d) == null) ? 0 : gVar.i();
        if (i16 > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderBufCtr", "getAppendBufferMs return for " + i16, null);
            return 0;
        }
        Integer num = (Integer) ((LinkedHashMap) this.f425190l).get(Integer.valueOf(atomicInteger.get()));
        int iIntValue = num != null ? num.intValue() : 50000;
        this.f425180b.getS().M = iIntValue;
        return iIntValue;
    }

    public final int c() {
        dj2.g gVar;
        if (!this.f425180b.f122880q) {
            return 0;
        }
        dj2.h hVar = this.f425189k;
        int i16 = (hVar == null || (gVar = hVar.f211922d) == null) ? 0 : gVar.i();
        if (i16 <= 0) {
            return 20000;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderBufCtr", "getAppendPart3Ms return for " + i16, null);
        return 0;
    }

    public final String d() {
        return this.f425180b.getFTPPTag() + ".FinderBufCtr";
    }
}
