package a02;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class j extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Set f92d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f93e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Set set, long j16, Continuation continuation) {
        super(2, continuation);
        this.f92d = set;
        this.f93e = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f92d, this.f93e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j jVar = (j) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        jVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("[saveBindTagTask] tags = ");
        Set set = this.f92d;
        sb6.append(set);
        sb6.append(", localId = ");
        long j16 = this.f93e;
        sb6.append(j16);
        m2.j("MicroMsg.FavTagsManager", sb6.toString(), null);
        l.f95g.putStringSet("fav_tags_prefix_" + j16, set);
        return f0.f319900a;
    }
}
