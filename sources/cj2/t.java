package cj2;

import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import nt0.kc;
import wq4.po2;

/* loaded from: classes2.dex */
public final class t extends i1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(FinderStreamTabPreloadCore core) {
        super(4, core);
        kotlin.jvm.internal.o.g(core, "core");
    }

    @Override // cj2.i1
    public d0 g() {
        return d0.f24050m;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    @Override // cj2.i1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m(cj2.d0 r13, g32.s2 r14) {
        /*
            r12 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.o.g(r13, r0)
            java.lang.String r0 = "resp"
            kotlin.jvm.internal.o.g(r14, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "isAcceptCgiBack: source="
            r0.<init>(r1)
            r0.append(r13)
            java.lang.String r1 = ", refreshPrefetchStatus="
            r0.append(r1)
            int r1 = r13.f24057e
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = r12.f24096c
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            cj2.d0 r0 = cj2.d0.f24051n
            r3 = 1
            if (r13 != r0) goto L33
            java.lang.String r13 = "[isAcceptCgiBack] is finder enter load."
            com.tencent.mm.sdk.platformtools.m2.j(r1, r13, r2)
            return r3
        L33:
            int r0 = r13.f24057e
            r4 = 2
            if (r0 != r4) goto L39
            return r3
        L39:
            cj2.d0 r0 = cj2.d0.f24054q
            if (r13 != r0) goto L3e
            return r3
        L3e:
            cj2.d0 r0 = cj2.d0.f24050m
            int r4 = r12.f24094a
            com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore r5 = r12.f24095b
            cj2.x r6 = r12.f24112s
            r7 = 0
            if (r13 == r0) goto L61
            cj2.d0 r0 = cj2.d0.f24046f
            if (r13 != r0) goto L4e
            goto L61
        L4e:
            long r8 = nt0.kc.c()
            long r10 = r6.f24190f
            long r8 = r8 - r10
            long r4 = r5.B3(r4, r7)
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 < 0) goto L5f
        L5d:
            r0 = r3
            goto L7f
        L5f:
            r0 = r7
            goto L7f
        L61:
            cj2.d0 r0 = cj2.d0.f24046f
            if (r13 != r0) goto L67
            r0 = r3
            goto L68
        L67:
            r0 = r7
        L68:
            g32.s2 r8 = r6.f24186b
            if (r8 == 0) goto L6e
            r8 = r3
            goto L6f
        L6e:
            r8 = r7
        L6f:
            long r4 = r5.C3(r4, r0, r8)
            long r8 = nt0.kc.c()
            long r10 = r6.f24190f
            long r8 = r8 - r10
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 < 0) goto L5f
            goto L5d
        L7f:
            if (r0 != 0) goto L95
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "[isAcceptCgiBack] is not over time. lastTime="
            r13.<init>(r14)
            long r3 = r6.f24190f
            r13.append(r3)
            java.lang.String r13 = r13.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r13, r2)
            return r7
        L95:
            super.m(r13, r14)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cj2.t.m(cj2.d0, g32.s2):boolean");
    }

    @Override // cj2.i1
    public boolean o(d0 source, String log) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(log, "log");
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(w6.class).a(to2.l0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        int i16 = this.f24094a;
        if (((to2.l0) c1VarA).A3(i16).f366228k) {
            m2.s(this.f24096c, "[isValid] is at appPush scene ".concat(log), null);
            return false;
        }
        FinderStreamTabPreloadCore finderStreamTabPreloadCore = this.f24095b;
        boolean z16 = finderStreamTabPreloadCore.F3() == 4;
        boolean zF3 = ((to2.l0) ((oh5.n) finderStreamTabPreloadCore.f115631f).getValue()).F3(i16);
        boolean z17 = ((source == d0.f24046f || source == d0.f24048h || source == d0.f24050m || source == d0.f24051n || source == d0.f24054q) && z16 && zF3) || ((source == d0.f24049i || source == d0.f24052o) && this.f24097d);
        StringBuilder sb6 = new StringBuilder(", ret=");
        sb6.append(z17);
        sb6.append(" targetEnterHot=");
        sb6.append(z16);
        sb6.append(" isAutoRefresh=");
        sb6.append(zF3);
        return super.o(source, sb6.toString()) && z17;
    }

    @Override // cj2.i1
    public void p(int i16, po2 serverConfig) {
        kotlin.jvm.internal.o.g(serverConfig, "serverConfig");
        super.p(i16, serverConfig);
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.K1).getValue()).p()).intValue();
        boolean z16 = serverConfig.getBoolean(16);
        if (iIntValue >= 0) {
            z16 = iIntValue == 1;
        }
        String str = this.f24096c;
        int i17 = this.f24094a;
        if (i16 == i17 || !z16 || !this.f24097d) {
            m2.j(str, "[performConfigChange] not need to check hot preload. debugValue=" + iIntValue + " fromTabType=" + i16, null);
            return;
        }
        FinderStreamTabPreloadCore finderStreamTabPreloadCore = this.f24095b;
        boolean zF3 = ((to2.l0) ((oh5.n) finderStreamTabPreloadCore.f115631f).getValue()).F3(i17);
        x xVar = this.f24112s;
        boolean z17 = xVar.f24186b != null;
        long jB3 = finderStreamTabPreloadCore.B3(i17, false);
        boolean z18 = kc.c() - xVar.f24190f >= finderStreamTabPreloadCore.B3(i17, false);
        StringBuilder sb6 = new StringBuilder("[performConfigChange] isAutoRefresh=");
        sb6.append(zF3);
        sb6.append(" isLoading=");
        c0 c0Var = this.f24114u;
        sb6.append(c0Var);
        sb6.append(" isOverTime=");
        sb6.append(z18);
        sb6.append(" expired=");
        sb6.append(jB3);
        sb6.append(" debugValue=");
        sb6.append(iIntValue);
        sb6.append(" hasCache=");
        sb6.append(z17);
        m2.j(str, sb6.toString(), null);
        if (zF3 && !c0Var.f24042a && z18) {
            this.f24098e.c("performServerConfigChanged");
            c.b(this.f24098e, new s(this), 0L, "performConfigChange", null, 8, null);
        } else {
            m2.j(str, "[performConfigChange] not need to preload. debugValue=" + iIntValue, null);
        }
    }
}
