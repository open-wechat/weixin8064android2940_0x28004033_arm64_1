package bh2;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.ac2;

/* loaded from: classes9.dex */
public final class i extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f15913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f15914e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m82.h hVar, Continuation continuation, boolean z16) {
        super(2, continuation);
        this.f15913d = hVar;
        this.f15914e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f15913d, continuation, this.f15914e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ac2 ac2Var = (ac2) ((m82.i) this.f15913d).f303345b;
        StringBuilder sb6 = new StringBuilder("preloadLiveSquareRecommendData: success, isKaraPredict=");
        sb6.append(this.f15914e);
        sb6.append(", size=");
        LinkedList list = ac2Var.getList(1);
        sb6.append(list != null ? new Integer(list.size()) : null);
        sb6.append(", currentRedPreloadObjectKey=");
        sb6.append(k.f15927h);
        m2.j("NewSquarePreloadUtil", sb6.toString(), null);
        return f0.f319900a;
    }
}
