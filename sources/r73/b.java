package r73;

import bv4.n0;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;
import com.tencent.mm.sdk.platformtools.m2;
import jk.g;
import jt.r0;
import jt.s0;
import k83.e4;
import mf1.p;

/* loaded from: classes13.dex */
public final class b implements f4.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f342953a;

    public b(f fVar) {
        this.f342953a = fVar;
    }

    @Override // f4.a
    public void accept(Object obj) {
        r0 r0Var = (r0) obj;
        if (e3.sa().f141368s == e4.Init) {
            return;
        }
        f fVar = this.f342953a;
        fVar.getClass();
        m2.j("MicroMsg.MT.MultiTalkAudioManager", "audioRouteConsumer: " + r0Var, null);
        int i16 = r0Var.f284106c;
        int i17 = r0Var.f284104a;
        if (i16 == 1) {
            r0 r0Var2 = fVar.f342966r;
            boolean z16 = r0Var2 != null && r0Var2.f284104a == i17;
            fVar.f342966r = r0Var;
            if (i17 == 1) {
                f.B(fVar, r0Var, z16);
                fVar.f342965q = 1;
                return;
            } else if (i17 == 2) {
                f.B(fVar, r0Var, z16);
                fVar.f342965q = 2;
                return;
            } else if (i17 == 3) {
                f.B(fVar, r0Var, z16);
                return;
            } else {
                if (i17 != 4) {
                    return;
                }
                f.B(fVar, r0Var, false);
                return;
            }
        }
        p pVar = fVar.f342963o;
        if (i16 != 2) {
            if (i16 != 3) {
                return;
            }
            if (i17 == 3) {
                f.O(fVar, 3, false, 2, null);
            } else if (i17 == 4) {
                f.O(fVar, 4, false, 2, null);
            }
            MultiTalkMainUI multiTalkMainUI = fVar.f342967s;
            if (multiTalkMainUI != null) {
                multiTalkMainUI.j2(pVar.a());
                return;
            }
            return;
        }
        if (i17 == 3) {
            pVar.getClass();
            if (((g) ((s0) n0.c(s0.class))).fa().f284104a == 3) {
                if (((g) ((s0) n0.c(s0.class))).Ba()) {
                    f.O(fVar, 4, false, 2, null);
                } else {
                    int i18 = fVar.f342965q;
                    if (i18 != -1) {
                        f.O(fVar, i18, false, 2, null);
                    } else {
                        f.O(fVar, 1, false, 2, null);
                    }
                }
            }
        } else if (i17 == 4) {
            if (((g) ((s0) n0.c(s0.class))).Ia()) {
                f.O(fVar, 3, false, 2, null);
            } else {
                int i19 = fVar.f342965q;
                if (i19 != -1) {
                    f.O(fVar, i19, false, 2, null);
                } else {
                    f.O(fVar, 1, false, 2, null);
                }
            }
        }
        MultiTalkMainUI multiTalkMainUI2 = fVar.f342967s;
        if (multiTalkMainUI2 != null) {
            multiTalkMainUI2.j2(pVar.a());
        }
    }
}
