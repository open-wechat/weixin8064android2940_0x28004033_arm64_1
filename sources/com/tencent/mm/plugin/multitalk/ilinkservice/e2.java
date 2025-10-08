package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.fn6;
import wq4.r40;

/* loaded from: classes13.dex */
public class e2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f140759d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f140760e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i4 f140761f;

    public e2(i4 i4Var, String str, ArrayList arrayList) {
        this.f140761f = i4Var;
        this.f140759d = str;
        this.f140760e = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        i4 i4Var = this.f140761f;
        i4Var.f140822f.e();
        c0 c0Var = i4Var.f140822f;
        c0Var.f140719d = this.f140759d;
        c0Var.getClass();
        final ArrayList arrayList = this.f140760e;
        i4.j(i4Var, new b() { // from class: com.tencent.mm.plugin.multitalk.ilinkservice.e2$$a
            @Override // com.tencent.mm.plugin.multitalk.ilinkservice.b
            public final void a(int i16, int i17, String str, Object obj) {
                e2 e2Var = this.f140762a;
                ArrayList arrayList2 = arrayList;
                e2Var.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "initEngine done! %d, %d, %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                if (i16 != 0 || i17 != 0) {
                    if (i17 != -66) {
                        i4.m(e2Var.f140761f, true);
                    }
                    i4 i4Var2 = e2Var.f140761f;
                    i4Var2.Y.c(16, i4Var2.f140836p1, null);
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkService", "initEngine fail errtype %d errcode %d", Integer.valueOf(i16), Integer.valueOf(i17));
                    return;
                }
                i4 i4Var3 = e2Var.f140761f;
                i4Var3.getClass();
                LinkedList linkedList = new LinkedList();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    w wVar = (w) it.next();
                    if (!wVar.f141041c.equals(i4Var3.f140855y0)) {
                        linkedList.add(wVar.f141041c);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "on invite users: %s, usrname:%s", wVar.f141040b, wVar.f141041c);
                }
                c0 c0Var2 = i4Var3.f140822f;
                c0Var2.f140720e = arrayList2;
                h1 h1Var = new h1(i4Var3);
                i4Var3.E = h1Var;
                i4Var3.F = new j1(i4Var3, null);
                i4Var3.C = new m1(i4Var3);
                i4Var3.D = new o1(i4Var3, null);
                i4Var3.G = new p1(i4Var3);
                f0 f0Var = i4Var3.f140820e;
                f0Var.b(5, h1Var);
                f0Var.b(6, i4Var3.F);
                f0Var.b(22, i4Var3.C);
                f0Var.b(23, i4Var3.D);
                f0Var.b(7, i4Var3.G);
                i4Var3.u();
                c0Var2.f140716a.clear();
                i4Var3.O();
                if (yc4.v.ma()) {
                    i4Var3.E();
                }
                i4Var3.W();
                String str2 = i4Var3.f140836p1;
                int i18 = i4Var3.f140840r1;
                String[] strArr = g0.f140782a;
                r40 r40Var = new r40();
                r40Var.f408713d = linkedList;
                r40Var.f408714e = i4Var3.f140837q;
                r40Var.f408715f = true;
                r40Var.f408716g = i18;
                r40Var.f408717h = str2;
                r40Var.f408718i = "";
                int iInvite = -1;
                try {
                    iInvite = g0.f140784c.Invite(r40Var.toByteArray(), r40Var.toByteArray().length);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNativeEngine", "steve: invite ret:" + iInvite, null);
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Multitalk.ILinkNativeEngine", e16, "Invite exception", new Object[0]);
                }
                if (iInvite != 0) {
                    i4Var3.q(null, -10086, -4, "join room sdk failed: " + iInvite, null);
                } else {
                    i4Var3.f140823f2 = true;
                    i4Var3.T(new q1(i4Var3));
                }
                synchronized (e2Var.f140761f.J1) {
                    Iterator it5 = e2Var.f140761f.J1.iterator();
                    while (it5.hasNext()) {
                        fn6 fn6Var = (fn6) it5.next();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "inviteSync deal with the cached invite notify", null);
                        e2Var.f140761f.W();
                        byte[] bArr = fn6Var.f399226i.f181696a;
                        g0.f140784c.RecvNotify(bArr, bArr.length, e2Var.f140761f.f140840r1);
                    }
                    e2Var.f140761f.J1.clear();
                }
            }
        });
    }
}
