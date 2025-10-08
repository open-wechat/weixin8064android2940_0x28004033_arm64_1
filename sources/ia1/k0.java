package ia1;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.URI;
import java.nio.ByteBuffer;
import java.util.Map;

/* loaded from: classes8.dex */
public class k0 extends a81.g {

    /* renamed from: v */
    public nd1.e f268768v;

    /* renamed from: w */
    public final /* synthetic */ String f268769w;

    /* renamed from: x */
    public final /* synthetic */ String f268770x;

    /* renamed from: y */
    public final /* synthetic */ a81.h f268771y;

    /* renamed from: z */
    public final /* synthetic */ q0 f268772z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(q0 q0Var, URI uri, ld1.b bVar, Map map, int i16, String str, String str2, a81.h hVar) {
        super(uri, bVar, map, i16);
        this.f268772z = q0Var;
        this.f268769w = str;
        this.f268770x = str2;
        this.f268771y = hVar;
        this.f268768v = null;
    }

    @Override // jd1.f, jd1.h
    public void g(jd1.e eVar, od1.a aVar) {
        ((u51.o) this.f268771y).g(aVar);
    }

    @Override // kd1.c
    public void k(int i16, String str, boolean z16) {
        m2.j("MicroMsg.AppBrandNetworkWebSocket", "url is %s ,state: closed ,reason: %s, errCode = %d, taskId=%s", this.f268769w, str, Integer.valueOf(i16), this.f268770x);
        q0 q0Var = this.f268772z;
        q0Var.j(this);
        q0Var.i(this);
        a81.h hVar = this.f268771y;
        if (i16 != -1 && i16 != -2 && i16 != -3) {
            ((u51.o) hVar).a(i16, str);
            return;
        }
        if (w4.s(a3.f181960a)) {
            ((u51.o) hVar).c(x8.K0(str) ? "abnormal closure" : str);
        } else {
            ((u51.o) hVar).c("network is down");
        }
        ((u51.o) hVar).a(1006, str);
    }

    @Override // kd1.c
    public void l(Exception exc) {
        m2.n("MicroMsg.AppBrandNetworkWebSocket", exc, "onError Exception: url %s, taskId=%s", this.f268769w, this.f268770x);
        q0 q0Var = this.f268772z;
        q0Var.j(this);
        q0Var.i(this);
        ((u51.o) this.f268771y).c("exception " + exc.getMessage());
    }

    @Override // kd1.c
    public void m(nd1.e eVar) {
        nd1.e eVar2;
        nd1.d dVar = ((nd1.f) eVar).f310106b;
        nd1.d dVar2 = nd1.d.CONTINUOUS;
        if (dVar != dVar2 && !((nd1.f) eVar).f310105a) {
            this.f268768v = eVar;
            return;
        }
        nd1.f fVar = (nd1.f) eVar;
        if (fVar.f310106b != dVar2 || (eVar2 = this.f268768v) == null) {
            return;
        }
        if (eVar2.a().position() > 10485760) {
            m2.e("MicroMsg.AppBrandNetworkWebSocket", "Pending Frame exploded", null);
            this.f268768v = null;
            return;
        }
        try {
            ((nd1.f) this.f268768v).c(eVar);
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrandNetworkWebSocket", e16, "Exception: Framedata append fail", new Object[0]);
        }
        if (fVar.f310105a) {
            nd1.e eVar3 = this.f268768v;
            if (((nd1.f) eVar3).f310106b == nd1.d.BINARY) {
                o(eVar3.a());
            } else if (((nd1.f) eVar3).f310106b == nd1.d.TEXT) {
                try {
                    String strA = pd1.c.a(eVar3.a());
                    boolean z16 = x8.f182599a;
                    if (strA == null) {
                        strA = "";
                    }
                    n(strA);
                } catch (Exception e17) {
                    m2.n("MicroMsg.AppBrandNetworkWebSocket", e17, "Exception: stringUtf8 error", new Object[0]);
                }
            }
            this.f268768v = null;
        }
    }

    @Override // kd1.c
    public void n(String str) {
        Object[] objArr = new Object[3];
        objArr[0] = this.f268769w;
        objArr[1] = Integer.valueOf(str != null ? str.length() : -1);
        objArr[2] = this.f268770x;
        m2.j("MicroMsg.AppBrandNetworkWebSocket", "url is %s ,socket onmessage length :%d, taskId=%s", objArr);
        ((u51.o) this.f268771y).d(str);
    }

    @Override // kd1.c
    public void o(ByteBuffer byteBuffer) {
        Object[] objArr = new Object[3];
        objArr[0] = this.f268769w;
        objArr[1] = Integer.valueOf(byteBuffer != null ? byteBuffer.capacity() : -1);
        objArr[2] = this.f268770x;
        m2.j("MicroMsg.AppBrandNetworkWebSocket", "url is %s , socket onMessage buffer length : %d, taskId=%s", objArr);
        ((u51.o) this.f268771y).e(byteBuffer);
    }

    @Override // kd1.c
    public void p(od1.g gVar) {
        m2.j("MicroMsg.AppBrandNetworkWebSocket", "url is %s ,state: opened, taskId=%s", this.f268769w, this.f268770x);
        this.f268772z.j(this);
        ((u51.o) this.f268771y).f(gVar, null);
    }
}
