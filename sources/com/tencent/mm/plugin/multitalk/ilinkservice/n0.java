package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.util.Iterator;
import wq4.fn6;

/* loaded from: classes13.dex */
public class n0 implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f140926a;

    public n0(o0 o0Var) {
        this.f140926a = o0Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.b
    public void a(int i16, int i17, String str, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "initEngine done! %d, %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkService", "initEngine fail errtype %d errcode %d", Integer.valueOf(i16), Integer.valueOf(i17));
            if (i17 != -66) {
                i4.m(this.f140926a.f140935e, true);
                return;
            }
            synchronized (this.f140926a.f140935e.J1) {
                o0 o0Var = this.f140926a;
                o0Var.f140935e.J1.add(o0Var.f140934d);
            }
            return;
        }
        o0 o0Var2 = this.f140926a;
        i4 i4Var = o0Var2.f140935e;
        fn6 fn6Var = o0Var2.f140934d;
        if (i4Var.Y != null) {
            w0 w0Var = new w0(i4Var);
            i4Var.H = w0Var;
            f0 f0Var = i4Var.f140820e;
            f0Var.b(8, w0Var);
            y0 y0Var = new y0(i4Var);
            i4Var.I = y0Var;
            f0Var.b(9, y0Var);
            a1 a1Var = new a1(i4Var);
            i4Var.P = a1Var;
            f0Var.b(16, a1Var);
            b1 b1Var = new b1(i4Var);
            i4Var.f140814J = b1Var;
            f0Var.b(11, b1Var);
            i4Var.W();
            byte[] bArr = fn6Var.f399226i.f181696a;
            g0.f140784c.RecvNotify(bArr, bArr.length, i4Var.f140840r1);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "no delegate, return !", null);
        }
        synchronized (this.f140926a.f140935e.J1) {
            Iterator it = this.f140926a.f140935e.J1.iterator();
            while (it.hasNext()) {
                fn6 fn6Var2 = (fn6) it.next();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "recvnotify deal with the cached invite notify", null);
                this.f140926a.f140935e.W();
                byte[] bArr2 = fn6Var2.f399226i.f181696a;
                g0.f140784c.RecvNotify(bArr2, bArr2.length, this.f140926a.f140935e.f140840r1);
            }
            this.f140926a.f140935e.J1.clear();
        }
    }
}
