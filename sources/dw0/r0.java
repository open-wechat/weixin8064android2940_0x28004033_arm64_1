package dw0;

import android.content.Context;
import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.fa;
import rg0.j1;

@cv4.b
/* loaded from: classes7.dex */
public class r0 extends bv4.w {

    /* renamed from: d */
    public g1 f216713d;

    /* renamed from: e */
    public fa f216714e;

    /* renamed from: f */
    public wk.q0 f216715f;

    /* renamed from: g */
    public final k2 f216716g = new p0(this);

    public static r0 aa() {
        return (r0) bv4.n0.c(r0.class);
    }

    public static fa da() {
        j1.b().c();
        if (aa().f216714e == null) {
            nh5.a.g("dataDB is null ", j1.u().f345459f != null);
            aa().f216714e = new fa(j1.u().f345459f);
        }
        return aa().f216714e;
    }

    public static wk.q0 fa() {
        j1.b().c();
        if (aa().f216715f == null) {
            aa().f216715f = wk.v0.f392672a;
        }
        m2.j("MicroMsg.SubCoreVoice", "getVoiceService %s", aa().f216715f.toString());
        return aa().f216715f;
    }

    public static g1 ga() {
        j1.b().c();
        if (aa().f216713d == null) {
            nh5.a.g("dataDB is null ", j1.u().f345459f != null);
            aa().f216713d = new g1(j1.u().f345459f);
        }
        return aa().f216713d;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        wk.q0 q0VarFa = fa();
        q0VarFa.getClass();
        m2.s("MicroMsg.SceneVoiceService", "setAccountReady: true", null);
        q0VarFa.f392620f = true;
        this.f216716g.alive();
        so4.b.b(new q0(), "//voicetrymore");
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        if (aa().f216715f != null) {
            wk.q0 q0Var = aa().f216715f;
            q0Var.f392627p = 0;
            q0Var.f(true);
        }
        this.f216716g.dead();
        so4.b.c("//voicetrymore");
        wk.q0 q0VarFa = fa();
        q0VarFa.getClass();
        m2.s("MicroMsg.SceneVoiceService", "setAccountReady: false", null);
        q0VarFa.f392620f = false;
    }
}
