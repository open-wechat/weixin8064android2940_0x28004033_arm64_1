package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.storage.i8;
import java.util.List;
import java.util.Random;
import wq4.s95;
import wq4.tl0;

/* loaded from: classes7.dex */
public class q0 implements ow.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f178811a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i8 f178812b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f178813c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rn0.q f178814d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tl0 f178815e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s95 f178816f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i8 f178817g;

    public q0(long j16, i8 i8Var, String str, rn0.q qVar, tl0 tl0Var, s95 s95Var, i8 i8Var2) {
        this.f178811a = j16;
        this.f178812b = i8Var;
        this.f178813c = str;
        this.f178814d = qVar;
        this.f178815e = tl0Var;
        this.f178816f = s95Var;
        this.f178817g = i8Var2;
    }

    @Override // ow.f
    public void a(int i16, String str, List list) {
        long j16 = this.f178811a;
        if (i16 != 0) {
            if (-3200 == i16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "why errCode equals %s", Integer.valueOf(i16));
            }
            i8 i8Var = this.f178817g;
            i8Var.C1(5);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().sb(j16, i8Var);
            i8 i8Var2 = new i8();
            i8Var2.h1(i8Var.getCreateTime() + 1);
            i8Var2.G1(i8Var.V0());
            i8Var2.g1(str);
            i8Var2.setType(10000);
            i8Var2.C1(6);
            i8Var2.p1(0);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Ka(i8Var2);
            return;
        }
        mh3.b0 b0Var = new mh3.b0();
        b0Var.field_msgId = j16;
        i8 i8Var3 = this.f178812b;
        b0Var.field_oriMsgId = i8Var3.getMsgId();
        b0Var.field_oriMsgTalker = i8Var3.V0();
        b0Var.field_toUser = this.f178813c;
        rn0.q qVar = this.f178814d;
        b0Var.field_title = qVar.f347423f;
        b0Var.field_desc = qVar.f347427g;
        b0Var.field_dataProto = this.f178815e;
        b0Var.field_type = 0;
        b0Var.field_favFrom = this.f178816f.f409736g;
        b0Var.field_localId = new Random().nextInt(2147483645) + 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "summerrecord needNetScene insert ret:%b, id:%d, localid:%d", Boolean.valueOf(((oh3.c2) ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ma()).insert(b0Var)), Long.valueOf(j16), Integer.valueOf(b0Var.field_localId));
        ((lh3.i) ((mh3.q) bv4.n0.c(mh3.q.class))).Ka().f(b0Var, false);
    }
}
