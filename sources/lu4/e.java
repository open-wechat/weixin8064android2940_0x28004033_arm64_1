package lu4;

import bv4.n0;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import na0.z;
import oh5.f0;
import wq4.q84;

/* loaded from: classes3.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f300766d;

    /* renamed from: e, reason: collision with root package name */
    public int f300767e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f300768f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, Continuation continuation) {
        super(2, continuation);
        this.f300768f = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f300768f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        t64.u uVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f300767e;
        f0 f0Var = f0.f319900a;
        g gVar = this.f300768f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MiscroMsg.PlayerState", "getPlayer snsId:" + gVar.f300772e + " isPlay:" + gVar.f300778n, null);
            d74.d dVar = gVar.f300777m;
            if (dVar == null) {
                return f0Var;
            }
            kotlin.jvm.internal.o.d(dVar);
            if (dVar.isInitialized()) {
                d74.d dVar2 = gVar.f300777m;
                kotlin.jvm.internal.o.d(dVar2);
                dVar2.stop();
            }
            if (gVar.f300779o == null) {
                int i17 = gVar.f300773f;
                q84 media = gVar.f300774g;
                kotlin.jvm.internal.o.g(media, "media");
                gVar.f300779o = null;
            }
            if (gVar.f300779o != null) {
                d74.d dVar3 = gVar.f300777m;
                kotlin.jvm.internal.o.d(dVar3);
                ((w3) dVar3).setVideoPath(gVar.f300779o);
                d74.d dVar4 = gVar.f300777m;
                kotlin.jvm.internal.o.d(dVar4);
                dVar4.setVideoCallback(gVar);
                d74.d dVar5 = gVar.f300777m;
                kotlin.jvm.internal.o.d(dVar5);
                dVar5.setLoop(true);
                d74.d dVar6 = gVar.f300777m;
                kotlin.jvm.internal.o.d(dVar6);
                dVar6.setScaleType(k1.COVER);
                return f0Var;
            }
            int i18 = gVar.f300773f;
            q84 media2 = gVar.f300774g;
            int i19 = gVar.f300775h;
            kotlin.jvm.internal.o.g(media2, "media");
            kotlin.jvm.internal.o.d(null);
            ((z) ((oa0.s) n0.c(oa0.s.class))).getClass();
            t64.k kVar = new t64.k(null);
            kVar.o();
            this.f300766d = kVar;
            this.f300767e = 1;
            if (kVar.d(this) == aVar) {
                return aVar;
            }
            uVar = kVar;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uVar = (t64.u) this.f300766d;
            ResultKt.throwOnFailure(obj);
        }
        d74.d dVar7 = gVar.f300777m;
        kotlin.jvm.internal.o.d(dVar7);
        dVar7.setResourceDownloader(uVar);
        d74.d dVar8 = gVar.f300777m;
        kotlin.jvm.internal.o.d(dVar8);
        dVar8.prepare();
        d74.d dVar42 = gVar.f300777m;
        kotlin.jvm.internal.o.d(dVar42);
        dVar42.setVideoCallback(gVar);
        d74.d dVar52 = gVar.f300777m;
        kotlin.jvm.internal.o.d(dVar52);
        dVar52.setLoop(true);
        d74.d dVar62 = gVar.f300777m;
        kotlin.jvm.internal.o.d(dVar62);
        dVar62.setScaleType(k1.COVER);
        return f0Var;
    }
}
