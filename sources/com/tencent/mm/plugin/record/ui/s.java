package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.al0;
import wq4.bl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f146252d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f146253e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xn4.h f146254f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ zk0 f146255g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(String str, xn4.h hVar, zk0 zk0Var, Continuation continuation) {
        super(2, continuation);
        this.f146253e = str;
        this.f146254f = hVar;
        this.f146255g = zk0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f146253e, this.f146254f, this.f146255g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        bl0 bl0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f146252d;
        zk0 zk0Var = this.f146255g;
        String str = this.f146253e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            gt.b bVar = gt.b.f255612e;
            String str2 = zk0Var.V;
            if (str2 == null) {
                str2 = "";
            }
            xn4.h hVar = this.f146254f;
            is.h hVar2 = new is.h(str, bVar, hVar, str2);
            sn0.f0 f0Var = sn0.g0.U0;
            al0 al0Var = zk0Var.A1;
            i8 i8VarL = f0Var.l((al0Var == null || (bl0Var = al0Var.f394860d) == null) ? null : bl0Var.f395664f, hVar.D());
            if (i8VarL != null) {
                hVar2.f272264e = ((ww.h) ((hs.a0) bv4.n0.c(hs.a0.class))).Na(i8VarL);
                hVar2.f272265f = 4;
                hVar2.f272266g = 30;
            }
            hs.b0 b0Var = (hs.b0) bv4.n0.c(hs.b0.class);
            this.f146252d = 1;
            ((gs.m) b0Var).getClass();
            obj = is.f.f272253f.a().I3(hVar2, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        is.i iVar = (is.i) obj;
        is.g gVar = iVar.f272268a;
        if (gVar == is.g.f272254d) {
            m2.j("MicroMsg.AppMsg.ForwardRecordMsgDataLogic", str + " download data img " + gVar + ' ' + w6.l(zk0Var.V), null);
        } else {
            m2.j("MicroMsg.AppMsg.ForwardRecordMsgDataLogic", str + " download data img " + gVar + ' ' + iVar.f272269b, null);
        }
        return oh5.f0.f319900a;
    }
}
