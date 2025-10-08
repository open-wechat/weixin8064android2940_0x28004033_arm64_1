package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.dn6;
import wq4.en6;
import wq4.v40;
import wq4.w40;

/* loaded from: classes13.dex */
public class v1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w40 f141034d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w1 f141035e;

    public v1(w1 w1Var, w40 w40Var) {
        this.f141035e = w1Var;
        this.f141034d = w40Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        w1 w1Var;
        w40 w40Var = this.f141034d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "update members, imroomid:%d roomid:%d memberNum:%d seq:%d status:%d", Long.valueOf(w40Var.f413140d), Long.valueOf(w40Var.f413141e), Integer.valueOf(w40Var.f413142f.size()), Integer.valueOf(w40Var.f413143g), Integer.valueOf(w40Var.f413144h));
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        Iterator it = w40Var.f413142f.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            w1Var = this.f141035e;
            if (!zHasNext) {
                break;
            }
            v40 v40Var = (v40) it.next();
            w1Var.f141046a.f140822f.f(v40Var.f412223f, v40Var.f412222e, 2);
            x xVarC = w1Var.f141046a.f140822f.c(v40Var.f412222e);
            if (xVarC == null) {
                linkedList.add(v40Var.f412222e);
            } else if (xVarC.f141052c < 2) {
                linkedList2.add(v40Var.f412222e);
            }
        }
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_voip_ilink_getsdkuserinfo_mode, 0);
        boolean z16 = iSa != 2 && (linkedList.size() > 0 || (iSa == 0 && linkedList2.size() > 0));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "needQueryOpenid is %b getSdkUserInfoMode is %d", Boolean.valueOf(z16), Integer.valueOf(iSa));
        i4 i4Var = w1Var.f141046a;
        i4Var.K1 = true;
        if (!z16) {
            i4.l(i4Var, w40Var, null);
            return;
        }
        linkedList.addAll(linkedList2);
        com.tencent.mm.ipcinvoker.wx_extension.x xVar = (com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class);
        i4 i4Var2 = w1Var.f141046a;
        v vVar = i4Var2.f140828i;
        long j16 = i4Var2.f140830l1;
        String str = i4Var2.f140836p1;
        vVar.getClass();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new dn6();
        lVar.f66575b = new en6();
        lVar.f66577d = 3602;
        lVar.f66576c = "/cgi-bin/micromsg-bin/voipmtgetsdkuserinfo";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        dn6 dn6Var = (dn6) oVarA.f66620a.f66594a;
        dn6Var.f397461d = linkedList;
        dn6Var.f397462e = str;
        ((z30.i) xVar).aa(oVarA, new u1(this));
    }
}
