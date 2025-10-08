package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.io.IOException;
import java.util.Iterator;
import wq4.fn6;
import wq4.u40;

/* loaded from: classes13.dex */
public class b3 implements b {

    /* renamed from: a */
    public final /* synthetic */ i3 f140711a;

    public b3(i3 i3Var) {
        this.f140711a = i3Var;
    }

    @Override // com.tencent.mm.plugin.multitalk.ilinkservice.b
    public void a(int i16, int i17, String str, Object obj) {
        int iJoinRoom;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "joinSync initEngine done! %d, %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0) {
            if (i17 != -66) {
                i4.m(this.f140711a.f140810f, true);
            }
            i4 i4Var = this.f140711a.f140810f;
            i4Var.Y.c(2, i4Var.f140836p1, null);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkService", "joinSync initEngine fail errtype %d errcode %d", Integer.valueOf(i16), Integer.valueOf(i17));
            return;
        }
        i3 i3Var = this.f140711a;
        i4 i4Var2 = i3Var.f140810f;
        String str2 = i3Var.f140808d;
        String str3 = i3Var.f140809e;
        i4Var2.f140836p1 = str3;
        i4Var2.f140838q1 = str2;
        i4Var2.f140850w1 = e4.ILinkMemberRoleJoin;
        i4Var2.f140835p0 = false;
        i4Var2.f140822f.f140716a.clear();
        i4Var2.O();
        i4Var2.u();
        u3 u3Var = new u3(i4Var2, str3, str2);
        i4Var2.A = u3Var;
        i4Var2.B = new w3(i4Var2);
        i4Var2.C = new z3(i4Var2);
        i4Var2.D = new a4(i4Var2);
        f0 f0Var = i4Var2.f140820e;
        f0Var.b(3, u3Var);
        f0Var.b(4, i4Var2.B);
        f0Var.b(22, i4Var2.C);
        f0Var.b(23, i4Var2.D);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "join sdkGroupId:%s", str2);
        if (yc4.v.ma()) {
            i4Var2.E();
        }
        i4Var2.W();
        int i18 = i4Var2.f140840r1;
        String[] strArr = g0.f140782a;
        u40 u40Var = new u40();
        u40Var.f411299e = str2;
        u40Var.f411300f = i4Var2.f140837q;
        u40Var.f411303i = i18;
        u40Var.f411302h = true;
        u40Var.f411305n = "";
        u40Var.f411306o = str3;
        try {
            iJoinRoom = g0.f140784c.JoinRoom(u40Var.toByteArray(), u40Var.toByteArray().length);
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Multitalk.ILinkNativeEngine", e16, "JoinRoom exception", new Object[0]);
            iJoinRoom = -1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "joinRoom ret:" + iJoinRoom + ", groupId:" + str2, null);
        if (iJoinRoom == 0) {
            i4Var2.f140823f2 = true;
            i4Var2.U(new b4(i4Var2));
        }
        synchronized (this.f140711a.f140810f.J1) {
            Iterator it = this.f140711a.f140810f.J1.iterator();
            while (it.hasNext()) {
                fn6 fn6Var = (fn6) it.next();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "joinSync deal with the cached invite notify", null);
                this.f140711a.f140810f.W();
                byte[] bArr = fn6Var.f399226i.f181696a;
                g0.f140784c.RecvNotify(bArr, bArr.length, this.f140711a.f140810f.f140840r1);
            }
            this.f140711a.f140810f.J1.clear();
        }
    }
}
