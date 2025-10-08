package qb2;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class l1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f334581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e4 f334582e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(m82.h hVar, Continuation continuation, e4 e4Var) {
        super(2, continuation);
        this.f334581d = hVar;
        this.f334582e = e4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l1(this.f334581d, continuation, this.f334582e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l1 l1Var = (l1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        l1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ch0.j jVar;
        String str;
        Context context;
        ch0.j jVar2;
        ch0.j jVar3;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f334581d).f303333b;
        Integer num = (aVar2 == null || (jVar3 = aVar2.f303331a) == null) ? null : new Integer(jVar3.f23797e);
        Integer num2 = (aVar2 == null || (jVar2 = aVar2.f303331a) == null) ? null : new Integer(jVar2.f23798f);
        com.tencent.mm.sdk.platformtools.m2.j(this.f334582e.f334293d, "[doLikeRecommendLive] onSceneEnd errType:" + num + " errCode:" + num2, null);
        if (aVar2 != null && (jVar = aVar2.f303331a) != null && (str = jVar.f23799g) != null) {
            String str2 = str.length() > 0 ? str : null;
            if (str2 != null) {
                nc ncVar = nc.f334681a;
                com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
                if (k0Var != null && (context = k0Var.getContext()) != null) {
                    int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                    com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
                    b4Var.f198353c = str2;
                    b4Var.c();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
