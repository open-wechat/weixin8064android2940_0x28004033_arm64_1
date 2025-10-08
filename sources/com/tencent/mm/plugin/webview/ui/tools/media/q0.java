package com.tencent.mm.plugin.webview.ui.tools.media;

import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.sdk.platformtools.z9;
import dl.d4;
import java.util.LinkedList;
import nt0.i2;
import nt0.k2;
import nt0.w1;
import wq4.al0;
import wq4.bm0;
import wq4.gd;
import wq4.jl0;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public static final q0 f175753a = new q0();

    public final void a(rn0.g1 msgInfo) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        MpVideoDataParcelable mpVideoDataParcelable = new MpVideoDataParcelable();
        mpVideoDataParcelable.f175674h = msgInfo;
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, mpVideoDataParcelable, o0.class, p0.f175748d);
    }

    public final void b(gd gdVar) {
        if (gdVar == null) {
            m2.s("MicroMsg.MpShareVideoMsgFav", "doFav msgInfo is null", null);
            return;
        }
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        String str = gdVar.f399825r;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        i2 i2VarC = k2.d().c(k2.a(str), true);
        kotlin.jvm.internal.o.d(i2VarC);
        i2VarC.i("sendAppMsgScene", 2);
        i2VarC.i("preChatName", gdVar.f399826s);
        i2VarC.i("prePublishId", gdVar.f399825r);
        i2VarC.i("preUsername", gdVar.f399827t);
        i2VarC.i("referUrl", gdVar.f399822o);
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212569m = 36;
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        bm0Var.e(w1.s());
        bm0Var.j(w1.s());
        bm0Var.g(4);
        bm0Var.c(System.currentTimeMillis());
        bm0Var.f(gdVar.f399822o);
        tl0Var.o(bm0Var);
        zk0 zk0Var = new zk0();
        zk0Var.V = "";
        zk0Var.s0(gdVar.f399818h);
        zk0Var.j0(z2.a(gdVar.f399816f + gdVar.f399814d));
        zk0Var.r0(gdVar.f399819i);
        zk0Var.R0(gdVar.f399817g);
        zk0Var.N0(gdVar.f399822o);
        zk0Var.A0(true);
        zk0Var.B0(true);
        jl0 jl0Var = new jl0();
        jl0Var.f402509m = gdVar.f399816f;
        jl0Var.f402516t = gdVar.f399815e;
        jl0Var.f402515s = gdVar.f399814d;
        jl0Var.f402510n = gdVar.f399823p;
        jl0Var.f402511o = gdVar.f399824q;
        jl0Var.f402514r = gdVar.f399818h;
        jl0Var.f402505f = gdVar.f399820m;
        jl0Var.f402506g = gdVar.f399821n;
        jl0Var.f402508i = gdVar.f399819i;
        al0 al0Var = new al0();
        al0Var.f394877x = jl0Var;
        zk0Var.A1 = al0Var;
        LinkedList linkedList = new LinkedList();
        linkedList.add(zk0Var);
        tl0Var.d(linkedList);
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 4;
        zk0Var.k0(4);
        doFavoriteEvent.e();
    }
}
