package j84;

import ah0.v;
import android.content.Context;
import b94.j;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObject;
import com.tencent.unit_rc.WeakPtr;
import do5.m;
import do5.n;
import ho4.e0;
import ho4.i0;
import ho4.j0;
import ho4.q;
import ho4.r;
import ho4.x;
import java.util.UUID;
import kotlin.jvm.internal.o;
import rd5.t0;
import z74.l;

/* loaded from: classes9.dex */
public final class i extends BaseObject implements b94.f, ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final WeakPtr f278552d;

    /* renamed from: e, reason: collision with root package name */
    public final String f278553e;

    /* renamed from: f, reason: collision with root package name */
    public final i0 f278554f;

    /* renamed from: g, reason: collision with root package name */
    public j0 f278555g;

    /* renamed from: h, reason: collision with root package name */
    public b94.g f278556h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f278557i;

    public i(g84.c playAppConfig, WeakPtr playAppRef) {
        o.g(playAppConfig, "playAppConfig");
        o.g(playAppRef, "playAppRef");
        this.f278552d = playAppRef;
        String string = UUID.randomUUID().toString();
        o.f(string, "toString(...)");
        this.f278553e = string;
        this.f278554f = new x(string);
    }

    @Override // b94.f
    public void Y0(b94.g gVar) {
        StringBuilder sb6 = new StringBuilder("setAudioFocusCallback, taskId:");
        sb6.append(this.f278553e);
        sb6.append(",callback:");
        sb6.append(gVar != null ? Integer.valueOf(gVar.hashCode()) : "null");
        m2.j("MicroMsg.TingAudioFocusController", sb6.toString(), null);
        this.f278556h = gVar;
    }

    public final void g0(j0 j0Var, boolean z16) {
        String strG;
        if (!z16) {
            if (!((j0Var != null ? ((io4.e) j0Var).f271785d : null) instanceof q)) {
                if (!((j0Var != null ? ((io4.e) j0Var).f271785d : null) instanceof e0)) {
                    if (!((j0Var != null ? ((io4.e) j0Var).f271785d : null) instanceof r)) {
                        v.V(e.f278546d);
                        return;
                    }
                }
            }
        }
        Context context = a3.f181960a;
        if (z16) {
            strG = context.getString(R.string.ge8);
        } else {
            strG = (j0Var != null ? ((io4.e) j0Var).f271785d : null) instanceof e0 ? gp.b.G(context, gp.b.E()) : gp.b.G(context, false);
        }
        v.V(new d(context, strG));
    }

    @Override // ho4.f
    public void k(boolean z16) {
        m2.j("MicroMsg.TingAudioFocusController", "TingAudioFocusController " + this.f278553e + " onPause, canDuck:" + z16, null);
        v.V(new c(this));
    }

    @Override // ho4.f
    public void onResume() {
        m2.j("MicroMsg.TingAudioFocusController", "TingAudioFocusController " + this.f278553e + " onResume", null);
        v.V(new g(this));
    }

    @Override // ho4.f
    public void onStop() {
        m mVarG0;
        m2.j("MicroMsg.TingAudioFocusController", "TingAudioFocusController " + this.f278553e + " onStop", null);
        do5.g gVar = (do5.g) this.f278552d.lock();
        if (gVar != null && (mVarG0 = ((do5.i) gVar).g0()) != null) {
            ((n) mVarG0).o0();
        }
        if (l.f442493b) {
            m2.j("MicroMsg.TingAudioFocusLossToastLogic", "mark lost audio focus in background", null);
            l.f442492a = true;
        }
    }

    @Override // b94.f
    public void s0(j type, byte[] context) {
        o.g(type, "type");
        o.g(context, "context");
        ((t0) t0.f344539d).h(new h(this, type, context), "MicroMsg.TingPlatformPlayerCoreTask");
    }
}
