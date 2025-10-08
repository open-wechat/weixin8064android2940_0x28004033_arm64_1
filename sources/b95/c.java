package b95;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CancellationException;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f13551a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f13552b;

    /* renamed from: c, reason: collision with root package name */
    public final d95.q f13553c;

    /* renamed from: d, reason: collision with root package name */
    public final zk5.w f13554d;

    /* renamed from: e, reason: collision with root package name */
    public final e95.c f13555e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13556f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f13557g;

    /* renamed from: h, reason: collision with root package name */
    public final int f13558h;

    public c(int i16, boolean z16, d95.q codec, zk5.w dataChannel, e95.c dataCallbackProxy) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(dataChannel, "dataChannel");
        kotlin.jvm.internal.o.g(dataCallbackProxy, "dataCallbackProxy");
        this.f13551a = i16;
        this.f13552b = z16;
        this.f13553c = codec;
        this.f13554d = dataChannel;
        this.f13555e = dataCallbackProxy;
        this.f13556f = "MicroMsg.DecoderInfo(" + i16 + ',' + z16 + ')';
        this.f13558h = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_ilink_voipmp_hwdec_lock, 0);
    }

    public final void a() {
        m2.j(this.f13556f, "closed " + this.f13557g, null);
        if (this.f13557g) {
            m2.s(this.f13556f, "already closed", null);
            return;
        }
        this.f13557g = true;
        this.f13554d.b(new CancellationException("codec for (" + this.f13551a + ",hevc:" + this.f13552b + ") is closed"));
        e95.c cVar = this.f13555e;
        StringBuilder sb6 = new StringBuilder("close ");
        sb6.append(cVar.f219910a);
        m2.j("MicroMsg.HW.ILinkVoIPDecodeDataCallbackProxy", sb6.toString(), null);
        cVar.f219914e = true;
        if (this.f13558h != 1) {
            d95.l lVar = (d95.l) this.f13553c;
            m2.j(lVar.f209330c, "stopWorking", null);
            lVar.a();
        } else {
            synchronized (this.f13555e) {
                d95.l lVar2 = (d95.l) this.f13553c;
                m2.j(lVar2.f209330c, "stopWorking", null);
                lVar2.a();
            }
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
        return this.f13551a == cVar.f13551a && this.f13552b == cVar.f13552b && kotlin.jvm.internal.o.b(this.f13553c, cVar.f13553c) && kotlin.jvm.internal.o.b(this.f13554d, cVar.f13554d) && kotlin.jvm.internal.o.b(this.f13555e, cVar.f13555e);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f13551a) * 31) + Boolean.hashCode(this.f13552b)) * 31) + this.f13553c.hashCode()) * 31) + this.f13554d.hashCode()) * 31) + this.f13555e.hashCode();
    }

    public String toString() {
        return "DecoderInfo(mid=" + this.f13551a + ", hevc=" + this.f13552b + ", codec=" + this.f13553c + ", dataChannel=" + this.f13554d + ", dataCallbackProxy=" + this.f13555e + ')';
    }
}
