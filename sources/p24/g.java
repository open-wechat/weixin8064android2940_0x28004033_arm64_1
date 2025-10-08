package p24;

import com.tencent.mm.modelbase.i1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.Queue;
import nt0.n8;
import yy0.j1;

/* loaded from: classes4.dex */
public class g implements i1, u0 {

    /* renamed from: d, reason: collision with root package name */
    public Queue f323958d = null;

    /* renamed from: e, reason: collision with root package name */
    public boolean f323959e = false;

    @Override // com.tencent.mm.modelbase.t0
    public void S6(r0 r0Var) {
    }

    public final void b() {
        if (this.f323959e || this.f323958d.size() == 0) {
            return;
        }
        f fVar = (f) this.f323958d.peek();
        if (((LinkedList) fVar.f323957b).size() == 0) {
            this.f323958d.poll();
            n8.b().q().w(8193, fVar.f323956a);
            n8.b().q().w(8449, Long.valueOf(x8.i1()));
            return;
        }
        String str = (String) ((LinkedList) fVar.f323957b).peek();
        if (str == null || str.length() <= 0) {
            return;
        }
        this.f323959e = true;
        e eVar = new e(str);
        n8.e().a(141, this);
        n8.e().g(eVar);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var.getType() != 141) {
            this.f323959e = false;
            return;
        }
        n8.e().s(141, this);
        e eVar = (e) n1Var;
        f fVar = (f) this.f323958d.peek();
        if (fVar != null) {
            Queue queue = fVar.f323957b;
            if (((LinkedList) queue).size() != 0) {
                if (((LinkedList) queue).size() == 0) {
                    m2.e("MicroMsg.PushMessageExtension", "get imgQueue failed ! ignore this message", null);
                    this.f323958d.poll();
                    this.f323959e = false;
                    return;
                }
                String str2 = (String) ((LinkedList) queue).peek();
                String str3 = eVar.f323951e;
                if (!str2.equals(str3)) {
                    m2.e("MicroMsg.PushMessageExtension", "check img url failed ! ignore this message", null);
                    this.f323958d.poll();
                    this.f323959e = false;
                    return;
                }
                if (i16 == 0 && i17 == 0) {
                    ((LinkedList) queue).poll();
                    this.f323959e = false;
                    b();
                    return;
                }
                m2.e("MicroMsg.PushMessageExtension", "down failed [" + i16 + "," + i17 + "] ignore this message : img:[" + str3 + "] ", null);
                this.f323958d.poll();
                this.f323959e = false;
                return;
            }
        }
        m2.e("MicroMsg.PushMessageExtension", "getDoSceneQueue failed ! reset queue!", null);
        this.f323958d = new LinkedList();
        this.f323959e = false;
    }

    @Override // com.tencent.mm.modelbase.t0
    public q0 v5(p0 p0Var) {
        String strG = j1.g(p0Var.f66635a.f395287h);
        if (this.f323958d == null) {
            this.f323958d = new LinkedList();
        }
        f fVar = new f(strG);
        if (strG == null) {
            return null;
        }
        ((LinkedList) this.f323958d).offer(fVar);
        b();
        return null;
    }
}
