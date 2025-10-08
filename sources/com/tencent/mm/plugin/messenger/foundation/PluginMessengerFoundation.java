package com.tencent.mm.plugin.messenger.foundation;

import android.content.Context;
import com.tencent.mm.booter.CoreService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import r53.f4;
import r53.q3;

@cv4.b(dependencies = {com.tencent.mm.plugin.zero.n1.class})
/* loaded from: classes7.dex */
public class PluginMessengerFoundation extends bv4.w implements q3 {

    /* renamed from: d */
    public vu4.b f139843d;

    /* renamed from: e */
    public wu4.j f139844e;

    /* renamed from: f */
    public final zn1.a f139845f = new zn1.a();

    /* renamed from: g */
    public int f139846g = 0;

    /* renamed from: com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation$1 */
    class AnonymousClass1 implements ma5.d {
        public AnonymousClass1() {
        }

        @Override // ma5.d
        public co4.u get() {
            return new m2();
        }
    }

    public vu4.b aa() {
        rg0.j1.b().c();
        if (this.f139843d == null) {
            rg0.j1.i();
            this.f139843d = new vu4.b(rg0.j1.u().f345459f);
        }
        return this.f139843d;
    }

    public wu4.j da() {
        rg0.j1.b().c();
        if (this.f139844e == null) {
            this.f139844e = new wu4.j();
        }
        return this.f139844e;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean fa(java.lang.String r6) {
        /*
            r5 = this;
            int r0 = r5.f139846g
            r1 = 0
            if (r0 != 0) goto L6
            goto L2f
        L6:
            boolean r0 = com.tencent.mm.storage.d3.D4(r6)
            r2 = 1
            if (r0 == 0) goto L1b
            int r0 = r5.f139846g
            r0 = r0 & r2
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.f182599a
            if (r0 != r2) goto L16
            r0 = r2
            goto L17
        L16:
            r0 = r1
        L17:
            if (r0 == 0) goto L2f
        L19:
            r1 = r2
            goto L2f
        L1b:
            boolean r0 = com.tencent.mm.storage.d3.E4(r6)
            if (r0 == 0) goto L2f
            int r0 = r5.f139846g
            r3 = 2
            r0 = r0 & r3
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.f182599a
            if (r0 != r3) goto L2b
            r0 = r2
            goto L2c
        L2b:
            r0 = r1
        L2c:
            if (r0 == 0) goto L2f
            goto L19
        L2f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r0}
            java.lang.String r0 = "MicroMsg.TAG"
            java.lang.String r2 = "ifAddTicketByActionFlag %s %s"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation.fa(java.lang.String):boolean");
    }

    public void ga(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TAG", "setEnSendMsgActionFlag %s", Integer.valueOf(i16));
        this.f139846g = i16;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        com.tencent.mm.plugin.zero.b1.f178411b = new ma5.d() { // from class: com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation.1
            public AnonymousClass1() {
            }

            @Override // ma5.d
            public co4.u get() {
                return new m2();
            }
        };
        t tVar = new t();
        f4.a(2, tVar);
        f4.a(17, tVar);
        f4.a(4, tVar);
        f4.a(7, new x());
        n1 n1Var = new n1();
        f4.a(5, n1Var);
        f4.a(8, n1Var);
        f4.a(9, n1Var);
        f4.a(1, new n2());
        if (a3.q()) {
            rg0.j1.q(ao1.f.class, this.f139845f);
            com.tencent.mm.booter.l lVar = CoreService.f60326v;
            r4 r4VarH = r4.H("msg_receive_number");
            long j16 = r4VarH.getLong("recv_num", 0L);
            long j17 = r4VarH.getLong("send_num", 0L);
            long j18 = j16 - j17;
            if (j18 <= 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "checkSyncNum() no problem", null);
                return;
            }
            r4VarH.putLong("send_num", 1 + j16);
            ql3.f.INSTANCE.c(19779, Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "checkSyncNum() why?????? diffValue:%s recvNum:%s sendNum:%s", Long.valueOf(j18), Long.valueOf(j16), Long.valueOf(j17));
        }
    }
}
