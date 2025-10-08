package qb2;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f334232d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f334233e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f334234f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z52.h f334235g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(LinkedList linkedList, String str, z52.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f334233e = linkedList;
        this.f334234f = str;
        this.f334235g = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c6(this.f334233e, this.f334234f, this.f334235g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f334232d;
        String str = this.f334234f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            w6 w6Var = w6.f335063a;
            this.f334232d = 1;
            obj = kotlinx.coroutines.l.g(kotlinx.coroutines.p1.f293216c, new u6(this.f334233e, str, this.f334235g, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        z52.h hVar = (z52.h) w6.f335066d.get(str);
        if (!zBooleanValue || hVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveGiftLoader", "checkAndDownloadMultiAnimation id:" + str + " failed, succ:" + zBooleanValue + ", lastestGiftInfo:" + hVar, null);
        } else {
            ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).Wc().replace(hVar);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", "checkAndDownloadMultiAnimation id:" + str + " succ", null);
        }
        return oh5.f0.f319900a;
    }
}
