package dz0;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class e5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f217143d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f217144e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f217145f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(m82.h hVar, Continuation continuation, long j16, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f217143d = hVar;
        this.f217144e = j16;
        this.f217145f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e5(this.f217143d, continuation, this.f217144e, this.f217145f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e5 e5Var = (e5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        FinderObject finderObject;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f217143d).f303333b;
        ch0.j jVar = aVar2.f303331a;
        kotlin.jvm.internal.h0 h0Var = this.f217145f;
        ch0.j jVar2 = aVar2.f303331a;
        if (jVar != null) {
            if (j42.o.b(jVar != null ? jVar.f23797e : 0, jVar != null ? jVar.f23798f : 0)) {
                com.tencent.mm.protobuf.f fVar = jVar2 != null ? jVar2.f23800h : null;
                wz0 wz0Var = fVar instanceof wz0 ? (wz0) fVar : null;
                if (wz0Var != null && (finderObject = (FinderObject) wz0Var.getCustom(2)) != null) {
                    FinderItem finderItemA = FinderItem.Companion.a(finderObject, 1);
                    cl2.k kVar = cl2.k.f24702a;
                    cl2.j jVar3 = cl2.j.f24690b;
                    kVar.n(finderItemA, cl2.j.f24700l);
                    h0Var.f292782d = finderItemA;
                }
            }
        }
        StringBuilder sb6 = new StringBuilder("generateFinderVideoPlayer: fetch feed fail, errType=");
        sb6.append(jVar2 != null ? jVar2.f23797e : 0);
        sb6.append(", errCode=");
        sb6.append(jVar2 != null ? jVar2.f23798f : 0);
        sb6.append(", feedId=");
        sb6.append(ah0.v.t(this.f217144e));
        sb6.append(", feed=");
        sb6.append(h0Var.f292782d);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
