package dz0;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class s6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f217372d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f217373e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f217374f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6(m82.h hVar, Continuation continuation, long j16, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f217372d = hVar;
        this.f217373e = j16;
        this.f217374f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s6(this.f217372d, continuation, this.f217373e, this.f217374f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s6 s6Var = (s6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FinderObject finderObject = (FinderObject) ((wz0) ((m82.i) this.f217372d).f303345b).getCustom(2);
        if (finderObject != null) {
            FinderItem finderItemA = FinderItem.Companion.a(finderObject, 1);
            cl2.k kVar = cl2.k.f24702a;
            cl2.j jVar = cl2.j.f24690b;
            kVar.n(finderItemA, cl2.j.f24700l);
            this.f217374f.f292782d = finderObject;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "tryGetFinderObject " + this.f217373e + ", finish", null);
        return oh5.f0.f319900a;
    }
}
