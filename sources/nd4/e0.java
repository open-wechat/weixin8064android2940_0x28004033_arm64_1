package nd4;

import com.tencent.mm.plugin.appbrand.service.v4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import jt.r0;
import jt.s0;

/* loaded from: classes13.dex */
public final class e0 implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f310409a;

    public e0(m0 m0Var) {
        this.f310409a = m0Var;
    }

    @Override // f4.a
    public void accept(Object obj) {
        r0 r0Var = (r0) obj;
        m0 m0Var = this.f310409a;
        if (m0Var.f310474v) {
            m2.e("MicroMsg.VoIP.VoIPAudioManager", "current running system telecom \uff0cwechat should not response audio changed", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("audioRouteConsumer ");
        sb6.append(r0Var.f284106c);
        sb6.append(" ==== ");
        int i16 = r0Var.f284104a;
        sb6.append(i16);
        m2.j("MicroMsg.VoIP.VoIPAudioManager", sb6.toString(), null);
        int i17 = r0Var.f284106c;
        mf1.p pVar = m0Var.f310473u;
        if (i17 == 1) {
            if (i16 == 1) {
                yc4.v.fa().Q(true);
                com.tencent.mm.plugin.voip.ui.f fVar = m0Var.B;
                if (fVar != null) {
                    fVar.n0(r0Var);
                }
                yc4.v.fa().K(false);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11080, 2, 1, 0);
            } else if (i16 == 2) {
                yc4.v.fa().Q(false);
                com.tencent.mm.plugin.voip.ui.f fVar2 = m0Var.B;
                if (fVar2 != null) {
                    fVar2.n0(r0Var);
                }
                yc4.v.fa().K(false);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11080, 2, 2, 0);
            } else if (i16 == 3) {
                yc4.v.fa().Q(false);
                yc4.v.fa().K(true);
                com.tencent.mm.plugin.voip.ui.f fVar3 = m0Var.B;
                if (fVar3 != null) {
                    fVar3.n0(r0Var);
                }
            } else if (i16 == 4) {
                yc4.v.fa().Q(false);
                com.tencent.mm.plugin.voip.ui.f fVar4 = m0Var.B;
                if (fVar4 != null) {
                    fVar4.n0(r0Var);
                }
                yc4.v.fa().K(true);
            }
            if (tl3.f0.h()) {
                if (m0Var.C) {
                    m0Var.f310470r = r0Var;
                } else {
                    m0Var.f310471s = r0Var;
                }
            }
            m0Var.f310472t = r0Var;
            com.tencent.mm.plugin.voip.ui.f fVar5 = m0Var.B;
            if (fVar5 != null) {
                fVar5.j2(pVar.a());
                return;
            }
            return;
        }
        if (i17 != 2) {
            if (i17 != 3) {
                if (i17 == 4 && i16 == 4) {
                    m0Var.g();
                    return;
                }
                return;
            }
            if (i16 == 3) {
                m0Var.l(3, false);
            } else if (i16 == 4) {
                o0 o0Var = m0Var.f310465m;
                if (o0Var != null) {
                    int i18 = o0Var.f310485a;
                    boolean zContains = ((ArrayList) ((com.tencent.mm.modelsimple.t) ((v4) bv4.n0.c(v4.class))).aa()).contains(6);
                    if (n0.e(i18) && (zContains || !m0Var.f310469q)) {
                        m2.e("MicroMsg.VoIP.VoIPAudioManager", "current is car online ,and we not allow to response start bt", null);
                        return;
                    }
                }
                m0Var.h();
                m0Var.l(4, false);
            }
            com.tencent.mm.plugin.voip.ui.f fVar6 = m0Var.B;
            if (fVar6 != null) {
                fVar6.j2(pVar.a());
                return;
            }
            return;
        }
        if (i16 != 3) {
            if (i16 == 4) {
                if (tl3.f0.h()) {
                    if (m0Var.a() == 4 || m0Var.a() == -1) {
                        if (((jk.g) ((s0) bv4.n0.c(s0.class))).Ia()) {
                            m0Var.l(3, false);
                        } else {
                            int i19 = m0Var.f310464l;
                            if (i19 != -1) {
                                m0Var.l(i19, false);
                            } else {
                                b0 b0Var = b0.f310384a;
                                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_voip_fix_xiaomi_watch_error_t2, false)) {
                                    o0 o0Var2 = m0Var.f310465m;
                                    if (o0Var2 == null || n0.e(o0Var2.f310485a)) {
                                        m0Var.l(1, false);
                                    } else {
                                        m0Var.l(m0Var.f310476x ? 1 : 2, false);
                                    }
                                } else if (m0Var.f310476x) {
                                    m0Var.l(1, false);
                                } else {
                                    m0Var.l(2, false);
                                }
                            }
                        }
                    }
                } else if (m0Var.a() == 4) {
                    if (((jk.g) ((s0) bv4.n0.c(s0.class))).Ia()) {
                        m0Var.l(3, false);
                    } else {
                        int i26 = m0Var.f310464l;
                        if (i26 != -1) {
                            m0Var.l(i26, false);
                        } else if (m0Var.f310476x) {
                            m0Var.l(1, false);
                        } else {
                            m0Var.l(2, false);
                        }
                    }
                }
                o0 o0Var3 = m0Var.f310465m;
                if (o0Var3 != null) {
                    if (m0Var.A && n0.e(o0Var3.f310485a)) {
                        m0Var.A = false;
                        if (!m0Var.f310475w) {
                            m2.e("MicroMsg.VoIP.VoIPAudioManager", "direct play ringtone nor tts cause not support tts", null);
                        }
                        String str = yc4.v.fa().f166574a.f166414u;
                        if (str != null) {
                            m0Var.e(str, yc4.v.fa().f166574a.f166415v, yc4.v.fa().f166574a.f166416w);
                        }
                    } else {
                        m2.e("MicroMsg.VoIP.VoIPAudioManager", "not allow to play tts cause " + m0Var.A + " && " + n0.e(o0Var3.f310485a), null);
                    }
                }
            }
        } else if (m0Var.a() == 3) {
            if (((jk.g) ((s0) bv4.n0.c(s0.class))).Ba()) {
                m0Var.l(4, false);
            } else {
                int i27 = m0Var.f310464l;
                if (i27 != -1) {
                    m0Var.l(i27, false);
                } else {
                    o0 o0Var4 = m0Var.f310465m;
                    if (o0Var4 == null || n0.e(o0Var4.f310485a)) {
                        m0Var.l(1, false);
                    } else {
                        m0Var.l(m0Var.f310476x ? 1 : 2, false);
                    }
                }
            }
        }
        com.tencent.mm.plugin.voip.ui.f fVar7 = m0Var.B;
        if (fVar7 != null) {
            fVar7.j2(pVar.a());
        }
    }
}
