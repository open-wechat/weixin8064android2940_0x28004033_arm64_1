package com.tencent.mm.plugin.mv.ui.uic;

import android.content.Intent;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class w3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h4 f142697d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f142698e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f142699f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(h4 h4Var, Intent intent, int i16, Continuation continuation) {
        super(2, continuation);
        this.f142697d = h4Var;
        this.f142698e = intent;
        this.f142699f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w3(this.f142697d, this.f142698e, this.f142699f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w3 w3Var = (w3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        h4 h4Var = this.f142697d;
        Intent intent = this.f142698e;
        int i16 = this.f142699f;
        h4Var.getClass();
        if (i16 == -1 && intent != null) {
            String stringExtra = intent.getStringExtra("KEY_RECORD_VIDEO_PATH");
            String str = stringExtra == null ? "" : stringExtra;
            String stringExtra2 = intent.getStringExtra("KEY_RECORD_VIDEO_THUMB_PATH");
            String str2 = stringExtra2 != null ? stringExtra2 : "";
            boolean zK = com.tencent.mm.vfs.w6.k(str);
            boolean zK2 = com.tencent.mm.vfs.w6.k(str2);
            int i17 = h4Var.f142352n.f143051m;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerFixEditUIC", "takePhotoFinished, videoPath:" + str + ", videoExist:" + zK + ", thumbPath:" + str2 + ", thumbExist:" + zK2 + ", pos:" + i17, null);
            if (zK) {
                ((n90.e) ((com.tencent.mm.feature.sight.api.o) bv4.n0.c(com.tencent.mm.feature.sight.api.o.class))).getClass();
                com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
                xa3.q qVar = new xa3.q();
                xa3.h hVar = xa3.q.f421947p;
                Object obj2 = h4Var.f142346e.get(i17);
                kotlin.jvm.internal.o.f(obj2, "get(...)");
                hVar.c((xa3.q) obj2, qVar);
                qVar.f421952g = 3;
                qVar.f421955m = new xa3.g(str2, str);
                Object obj3 = h4Var.f142347f.get(i17);
                kotlin.jvm.internal.o.f(obj3, "get(...)");
                qVar.f421957o = (xa3.q) h4Var.f142346e.get(i17);
                xa3.p pVar = new xa3.p(str + '_' + str.hashCode(), str, bVarC.f152630a, 0, 0, 24, null);
                pVar.f421941d = bVarC.f152632c;
                pVar.f421942e = bVarC.f152633d;
                qVar.f421956n = pVar;
                h4Var.f142346e.set(i17, qVar);
                xa3.g0 g0Var = xa3.g0.f421913a;
                xa3.g0.f421915c = 1;
                g0Var.b(i17, qVar);
                ((rd5.t0) rd5.t0.f344539d).B(new c4(h4Var, i17, qVar));
            }
        }
        return oh5.f0.f319900a;
    }
}
