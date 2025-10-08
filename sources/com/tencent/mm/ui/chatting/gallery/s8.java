package com.tencent.mm.ui.chatting.gallery;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189327d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w9 f189328e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ga f189329f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f189330g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8(com.tencent.mm.storage.i8 i8Var, w9 w9Var, ga gaVar, int i16, Continuation continuation) {
        super(2, continuation);
        this.f189327d = i8Var;
        this.f189328e = w9Var;
        this.f189329f = gaVar;
        this.f189330g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s8(this.f189327d, this.f189328e, this.f189329f, this.f189330g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String strG5;
        StringBuilder sb6;
        String str;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.storage.i8 i8Var = this.f189327d;
        aw0.t2 t2VarS = m0.s(i8Var);
        if (t2VarS == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Imagegallery.handler.video.tp", "getVideoFileFromBackupPackage, videoInfo is null", null);
            return Boolean.FALSE;
        }
        String str2 = t2VarS.S;
        boolean z16 = !(str2 == null || str2.length() == 0);
        if (z16) {
            bv4.m mVarC = bv4.n0.c(p53.t0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            com.tencent.mm.storage.i8 i8Var2 = this.f189327d;
            strG5 = p53.t0.G5((p53.t0) mVarC, i8Var2, v55.w.f378990r, i8Var2.I0(), false, 8, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(p53.t0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            strG5 = p53.t0.G5((p53.t0) mVarC2, this.f189327d, v55.w.f378991s, t2VarS.d(), false, 8, null);
        }
        if (z16) {
            sb6 = new StringBuilder();
            sb6.append(i8Var.P0());
            str = "_l";
        } else {
            sb6 = new StringBuilder();
            sb6.append(i8Var.P0());
            str = "_m";
        }
        sb6.append(str);
        String string = sb6.toString();
        long jL = com.tencent.mm.vfs.w6.l(strG5);
        if (jL > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "getImageFileFromBackupPackage fullFileLen=" + jL, null);
            return Boolean.FALSE;
        }
        q qVar = new q(i8Var, strG5, string, 3);
        w9 w9Var = this.f189328e;
        ya yaVar = w9Var.C;
        String strV0 = i8Var.V0();
        kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
        yaVar.a(strV0, i8Var.P0(), i8Var.getCreateTime(), string, qVar, new r8(this.f189329f, w9Var, i8Var, this.f189330g));
        return Boolean.TRUE;
    }
}
