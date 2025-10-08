package h74;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.unit_rc.BaseObject;
import java.util.LinkedHashSet;
import java.util.Set;
import rd5.t0;

/* loaded from: classes15.dex */
public final class o extends BaseObject implements b94.t {

    /* renamed from: g */
    public boolean f259707g;

    /* renamed from: h */
    public boolean f259708h;

    /* renamed from: i */
    public boolean f259709i;

    /* renamed from: m */
    public long f259710m;

    /* renamed from: o */
    public di5.l f259712o;

    /* renamed from: q */
    public wk.w f259714q;

    /* renamed from: r */
    public int f259715r;

    /* renamed from: d */
    public final int f259704d = 16000;

    /* renamed from: e */
    public final int f259705e = 1;

    /* renamed from: f */
    public final int f259706f = -1;

    /* renamed from: n */
    public final Set f259711n = new LinkedHashSet();

    /* renamed from: p */
    public final f f259713p = new f(this);

    @Override // b94.t
    public void L(di5.l lVar) {
        this.f259712o = lVar;
    }

    @Override // b94.t
    public void j1(di5.l lVar) {
        Context context = a3.f181960a;
        if (u3.j.a(context, "android.permission.RECORD_AUDIO") == 0) {
            ah0.v.V(new m(lVar, this));
            return;
        }
        ah0.v.V(new j(context));
        if (lVar != null) {
            lVar.invoke("permission_denied");
        }
    }

    @Override // b94.t
    public void l0(b94.y yVar) {
        ((t0) t0.f344539d).h(new d(yVar, this), "MicroMsg.AudioRecorderImpl");
    }

    @Override // b94.t
    public void p1(b94.y yVar) {
        ((t0) t0.f344539d).h(new g(yVar, this), "MicroMsg.AudioRecorderImpl");
    }

    @Override // b94.t
    public void prepare() {
    }

    @Override // b94.t
    public void stop() {
        ((t0) t0.f344539d).h(new n(this), "MicroMsg.AudioRecorderImpl");
    }

    @Override // b94.t
    public b94.u[] v0(long j16) {
        return new b94.u[0];
    }
}
