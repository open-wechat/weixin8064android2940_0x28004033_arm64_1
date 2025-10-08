package st1;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.q;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes.dex */
public final class f extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Set f358867d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f358868e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f358869f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f358870g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Set set, long j16, List list, q qVar, Continuation continuation) {
        super(2, continuation);
        this.f358867d = set;
        this.f358868e = j16;
        this.f358869f = list;
        this.f358870g = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f358867d, this.f358868e, this.f358869f, this.f358870g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f fVar = (f) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        fVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Long l16 = new Long(this.f358868e);
        Set set = this.f358867d;
        set.remove(l16);
        StringBuilder sb6 = new StringBuilder("new frame encoded(");
        List list = this.f358869f;
        sb6.append(list.size() - set.size());
        sb6.append('/');
        sb6.append(list.size());
        sb6.append(')');
        m2.j("MicroMsg.VideoEmojiGenerator", sb6.toString(), null);
        boolean zIsEmpty = set.isEmpty();
        f0 f0Var = f0.f319900a;
        if (zIsEmpty) {
            Result.Companion companion = Result.INSTANCE;
            this.f358870g.resumeWith(Result.m311constructorimpl(f0Var));
        }
        return f0Var;
    }
}
