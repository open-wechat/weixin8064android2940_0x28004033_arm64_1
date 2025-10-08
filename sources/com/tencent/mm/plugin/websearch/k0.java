package com.tencent.mm.plugin.websearch;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import f74.a5;
import f74.k8;
import gf5.kb0;
import java.util.Iterator;
import vj.i9;
import yb0.g3;

/* loaded from: classes9.dex */
public class k0 implements a5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r0 f171554a;

    public k0(r0 r0Var) {
        this.f171554a = r0Var;
    }

    @Override // f74.a5
    public void a(int i16, kb0 kb0Var) {
        String str;
        int iYa = ((k8) ((i9) bv4.n0.c(i9.class))).ya();
        m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "onPlayerEvent event: %s, scene: %s", Integer.valueOf(i16), Integer.valueOf(iYa));
        if (iYa == 2000) {
            r0 r0Var = this.f171554a;
            if (i16 != 1 && i16 != 3) {
                if (i16 != 4 && i16 != 5) {
                    if (i16 != 6) {
                        if (i16 != 11 && i16 != 12) {
                            return;
                        }
                    }
                }
                kb0 kb0VarHb = ((k8) ((i9) bv4.n0.c(i9.class))).Hb();
                String strB = kb0VarHb != null ? kb0VarHb.b() : "";
                boolean z16 = x8.f182599a;
                str = strB != null ? strB : "";
                Iterator it = r0Var.f171591d.iterator();
                while (it.hasNext()) {
                    ((cj4.e) ((g3) bv4.n0.c(g3.class))).ma(((Integer) it.next()).intValue(), str, 0);
                }
                return;
            }
            kb0 kb0VarHb2 = ((k8) ((i9) bv4.n0.c(i9.class))).Hb();
            String strB2 = kb0VarHb2 != null ? kb0VarHb2.b() : "";
            boolean z17 = x8.f182599a;
            str = strB2 != null ? strB2 : "";
            Iterator it5 = r0Var.f171591d.iterator();
            while (it5.hasNext()) {
                ((cj4.e) ((g3) bv4.n0.c(g3.class))).ma(((Integer) it5.next()).intValue(), str, 1);
            }
        }
    }
}
