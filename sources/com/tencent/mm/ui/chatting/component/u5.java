package com.tencent.mm.ui.chatting.component;

import android.os.Looper;
import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes.dex */
public final class u5 extends a implements ym.e, s53.z {
    /* JADX WARN: Removed duplicated region for block: B:453:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x05a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void i0(com.tencent.mm.ui.chatting.component.u5 r41, java.lang.String r42, boolean r43, i80.t r44) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1869
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.u5.i0(com.tencent.mm.ui.chatting.component.u5, java.lang.String, boolean, i80.t):void");
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        boolean zJ0 = j0();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingRecommendRemarkComponent", "onChattingEnterAnimEnd() called isSingleChat:" + zJ0 + " talker:" + this.f186947d.s().h1() + ' ', null);
        if (!zJ0) {
            u70.b3.f370437a.b(this.f186947d.v(), false);
            return;
        }
        String strV = this.f186947d.v();
        LifecycleScope lifecycleScopeI = this.f186947d.i();
        if (lifecycleScopeI != null) {
            us4.i.d(lifecycleScopeI, null, new j5(strV, this, null), 1, null);
        }
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).s0(this, Looper.getMainLooper());
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).cb(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0084  */
    @Override // s53.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void T0(s53.e0 r7, s53.d0 r8) {
        /*
            r6 = this;
            if (r8 == 0) goto L9b
            nx4.c r7 = r6.f186947d
            java.lang.String r7 = r7.v()
            java.lang.String r0 = r8.f351944a
            boolean r7 = kotlin.jvm.internal.o.b(r0, r7)
            if (r7 == 0) goto L9b
            boolean r7 = r6.j0()
            if (r7 == 0) goto L9b
            java.util.ArrayList r7 = r8.f351946c
            java.lang.String r0 = "msgList"
            kotlin.jvm.internal.o.f(r7, r0)
            boolean r1 = r7.isEmpty()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L27
        L25:
            r1 = r3
            goto L43
        L27:
            java.util.Iterator r1 = r7.iterator()
        L2b:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L25
            java.lang.Object r4 = r1.next()
            com.tencent.mm.storage.i8 r4 = (com.tencent.mm.storage.i8) r4
            int r4 = r4.J0()
            if (r4 != 0) goto L3f
            r4 = r2
            goto L40
        L3f:
            r4 = r3
        L40:
            if (r4 == 0) goto L2b
            r1 = r2
        L43:
            if (r1 == 0) goto L9b
            java.lang.String r1 = "delete"
            java.lang.String r8 = r8.f351945b
            boolean r1 = kotlin.jvm.internal.o.b(r8, r1)
            java.lang.String r4 = "MicroMsg.ChattingRecommendRemarkComponent"
            r5 = 0
            if (r1 == 0) goto L58
            java.lang.String r7 = "onNotifyChange() called hit delete msg case"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r7, r5)
            goto L85
        L58:
            java.lang.String r1 = "update"
            boolean r8 = kotlin.jvm.internal.o.b(r8, r1)
            if (r8 == 0) goto L84
            kotlin.jvm.internal.o.f(r7, r0)
            java.util.Iterator r7 = r7.iterator()
        L67:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L7b
            java.lang.Object r8 = r7.next()
            r0 = r8
            com.tencent.mm.storage.i8 r0 = (com.tencent.mm.storage.i8) r0
            boolean r0 = r0.V2()
            if (r0 == 0) goto L67
            goto L7c
        L7b:
            r8 = r5
        L7c:
            if (r8 == 0) goto L84
            java.lang.String r7 = "onNotifyChange() called hit revoke msg case"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r7, r5)
            goto L85
        L84:
            r3 = r2
        L85:
            nx4.c r7 = r6.f186947d
            java.lang.String r7 = r7.v()
            nx4.c r8 = r6.f186947d
            com.tencent.mm.sdk.coroutines.LifecycleScope r8 = r8.i()
            if (r8 == 0) goto L9b
            com.tencent.mm.ui.chatting.component.k5 r0 = new com.tencent.mm.ui.chatting.component.k5
            r0.<init>(r7, r3, r6, r5)
            us4.i.d(r8, r5, r0, r2, r5)
        L9b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.u5.T0(s53.e0, s53.d0):void");
    }

    public final boolean j0() {
        return (!com.tencent.mm.storage.d3.B4(this.f186947d.v()) || com.tencent.mm.storage.d3.E4(this.f186947d.v()) || this.f186947d.s().o2()) ? false : true;
    }
}
