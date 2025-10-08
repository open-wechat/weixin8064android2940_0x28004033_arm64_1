package dz0;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class f5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f217160d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f217161e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f217162f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(m82.h hVar, Continuation continuation, kotlin.jvm.internal.h0 h0Var, long j16) {
        super(2, continuation);
        this.f217160d = hVar;
        this.f217161e = h0Var;
        this.f217162f = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f5(this.f217160d, continuation, this.f217161e, this.f217162f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f5 f5Var = (f5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        f5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FinderObject finderObject = (FinderObject) ((wz0) ((m82.i) this.f217160d).f303345b).getCustom(2);
        if (finderObject != null) {
            FinderItem finderItemA = FinderItem.Companion.a(finderObject, 1);
            cl2.k kVar = cl2.k.f24702a;
            cl2.j jVar = cl2.j.f24690b;
            kVar.n(finderItemA, cl2.j.f24700l);
            kotlin.jvm.internal.h0 h0Var = this.f217161e;
            h0Var.f292782d = finderItemA;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "generateFinderVideoPlayer: fetch feed success, feedId=" + ah0.v.t(this.f217162f) + ", feed=" + h0Var.f292782d, null);
        }
        return oh5.f0.f319900a;
    }
}
