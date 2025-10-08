package u75;

import java.util.concurrent.CancellationException;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f370862a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f370863b;

    /* renamed from: c, reason: collision with root package name */
    public final a85.r f370864c;

    /* renamed from: d, reason: collision with root package name */
    public final zk5.w f370865d;

    /* renamed from: e, reason: collision with root package name */
    public final b85.c f370866e;

    /* renamed from: f, reason: collision with root package name */
    public final int f370867f;

    /* renamed from: g, reason: collision with root package name */
    public final String f370868g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f370869h;

    public c(int i16, boolean z16, a85.r codec, zk5.w dataChannel, b85.c dataCallbackProxy, int i17) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(dataChannel, "dataChannel");
        kotlin.jvm.internal.o.g(dataCallbackProxy, "dataCallbackProxy");
        this.f370862a = i16;
        this.f370863b = z16;
        this.f370864c = codec;
        this.f370865d = dataChannel;
        this.f370866e = dataCallbackProxy;
        this.f370867f = i17;
        this.f370868g = "MicroMsg.DecoderInfo(" + i16 + ',' + z16 + ')';
    }

    public final void a() {
        String tag = this.f370868g;
        String str = "closed " + this.f370869h;
        kotlin.jvm.internal.o.g(tag, "tag");
        n85.c.f309425a.i(tag, str, new Object[0]);
        if (this.f370869h) {
            String tag2 = this.f370868g;
            kotlin.jvm.internal.o.g(tag2, "tag");
            n85.c.f309425a.w(tag2, "already closed", new Object[0]);
            return;
        }
        this.f370869h = true;
        this.f370865d.b(new CancellationException("codec for (" + this.f370862a + ",hevc:" + this.f370863b + ") is closed"));
        b85.c cVar = this.f370866e;
        StringBuilder sb6 = new StringBuilder("close ");
        sb6.append(cVar.f13079a);
        n85.c.f309425a.i("MicroMsg.HW.ILinkVoIPDecodeDataCallbackProxy", sb6.toString(), new Object[0]);
        cVar.f13083e = true;
        if (this.f370867f != 1) {
            ((a85.m) this.f370864c).h();
            return;
        }
        synchronized (this.f370866e) {
            ((a85.m) this.f370864c).h();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f370862a == cVar.f370862a && this.f370863b == cVar.f370863b && kotlin.jvm.internal.o.b(this.f370864c, cVar.f370864c) && kotlin.jvm.internal.o.b(this.f370865d, cVar.f370865d) && kotlin.jvm.internal.o.b(this.f370866e, cVar.f370866e) && this.f370867f == cVar.f370867f;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f370862a) * 31) + Boolean.hashCode(this.f370863b)) * 31) + this.f370864c.hashCode()) * 31) + this.f370865d.hashCode()) * 31) + this.f370866e.hashCode()) * 31) + Integer.hashCode(this.f370867f);
    }

    public String toString() {
        return "DecoderInfo(mid=" + this.f370862a + ", hevc=" + this.f370863b + ", codec=" + this.f370864c + ", dataChannel=" + this.f370865d + ", dataCallbackProxy=" + this.f370866e + ", useLock=" + this.f370867f + ')';
    }
}
