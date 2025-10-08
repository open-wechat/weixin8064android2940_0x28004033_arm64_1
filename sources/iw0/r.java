package iw0;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.Menu;
import bv4.n0;
import com.tencent.mm.modelvoiceaddr.ui.VoiceSearchLayout;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.ui.tools.k7;
import com.tencent.mm.ui.tools.v2;
import java.io.IOException;
import pp4.u;

/* loaded from: classes13.dex */
public class r extends k7 implements m50.k {

    /* renamed from: r, reason: collision with root package name */
    public boolean f273174r;

    /* renamed from: s, reason: collision with root package name */
    public int f273175s;

    /* renamed from: t, reason: collision with root package name */
    public int f273176t;

    /* renamed from: u, reason: collision with root package name */
    public m50.j f273177u;

    /* renamed from: v, reason: collision with root package name */
    public VoiceSearchLayout f273178v;

    /* renamed from: w, reason: collision with root package name */
    public final o f273179w;

    public r() {
        this.f273174r = true;
        this.f273179w = new q(this);
    }

    @Override // com.tencent.mm.ui.tools.k7
    public boolean h() {
        return this.f273174r;
    }

    @Override // com.tencent.mm.ui.tools.k7
    public boolean l(int i16, KeyEvent keyEvent) {
        if (4 == i16) {
            VoiceSearchLayout voiceSearchLayout = this.f273178v;
            boolean z16 = voiceSearchLayout != null && voiceSearchLayout.getVisibility() == 0;
            s();
            if (z16) {
                return true;
            }
        }
        return super.l(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.tools.k7
    public void m(Activity activity, Menu menu) {
        super.m(activity, menu);
        VoiceSearchLayout voiceSearchLayout = this.f273178v;
        if (voiceSearchLayout != null) {
            voiceSearchLayout.setOnSearchListener(this.f273179w);
        }
    }

    @Override // com.tencent.mm.ui.tools.k7
    public void n(Menu menu) {
        s();
    }

    @Override // com.tencent.mm.ui.tools.k7
    public void p() throws IllegalStateException, IOException {
        v2 v2Var = this.f197215h;
        boolean z16 = false;
        if (v2Var != null) {
            v2Var.setEditTextEnabled(false);
            this.f197215h.setStatusBtnEnabled(false);
        }
        VoiceSearchLayout voiceSearchLayout = this.f273178v;
        if (voiceSearchLayout == null || voiceSearchLayout.getVisibility() != 8) {
            return;
        }
        VoiceSearchLayout voiceSearchLayout2 = this.f273178v;
        int i16 = this.f273176t;
        voiceSearchLayout2.getClass();
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        Context context = voiceSearchLayout2.getContext();
        ((g70.f) jVar).getClass();
        boolean zD = u.d(context, "android.permission.RECORD_AUDIO", true);
        m2.j("MicroMsg.VoiceSearchLayout", "summerper checkPermission checkMicrophone[%b]", Boolean.valueOf(zD));
        if (!zD) {
            if (voiceSearchLayout2.getContext() instanceof Activity) {
                h70.j jVar2 = (h70.j) n0.c(h70.j.class);
                Activity activity = (Activity) voiceSearchLayout2.getContext();
                ((g70.f) jVar2).getClass();
                u.i(activity, "android.permission.RECORD_AUDIO", 80);
                return;
            }
            return;
        }
        voiceSearchLayout2.f67640g = true;
        voiceSearchLayout2.f67641h = false;
        o oVar = voiceSearchLayout2.f67638e;
        if (oVar != null) {
            q qVar = (q) oVar;
            if (!gp.b.C(a3.f181960a) && !gp.b.v(a3.f181960a) && !gp.b.e(a3.f181960a)) {
                g0 g0Var = g0.INSTANCE;
                r rVar = qVar.f273173a;
                g0Var.c(10453, Integer.valueOf(rVar.f273175s), 3);
                m50.j jVar3 = rVar.f273177u;
                if (jVar3 != null) {
                    jVar3.g6();
                }
            }
        }
        voiceSearchLayout2.setVisibility(0);
        voiceSearchLayout2.f67649s.c(50L, 50L);
        voiceSearchLayout2.e(true, null);
        voiceSearchLayout2.f67648r = 0;
        gw0.p pVar = new gw0.p(new n(voiceSearchLayout2), i16);
        voiceSearchLayout2.f67644n = pVar;
        m2.j("MicroMsg.SceneVoiceAddr", "start record", null);
        if (pVar.f256563d == 0 && w4.o(a3.f181960a)) {
            z16 = true;
        }
        pVar.f256568i = z16;
        m2.j("MicroMsg.SceneVoiceAddr", "mEnableAmrMode: %b", Boolean.valueOf(z16));
        ot4.d.b(new gw0.n(pVar), "SceneVoiceAddr_record");
    }

    public void s() {
        VoiceSearchLayout voiceSearchLayout = this.f273178v;
        if (voiceSearchLayout != null) {
            voiceSearchLayout.c();
        }
        v2 v2Var = this.f197215h;
        if (v2Var != null) {
            v2Var.setEditTextEnabled(true);
            this.f197215h.setStatusBtnEnabled(true);
        }
    }

    public r(boolean z16, boolean z17) {
        super(z16, z17);
        this.f273174r = true;
        this.f273179w = new q(this);
    }
}
