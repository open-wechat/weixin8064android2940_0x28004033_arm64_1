package qb4;

import com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes10.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f335242d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MultiVideoPluginLayout f335243e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f335244f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f335245g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Integer[] f335246h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(MultiVideoPluginLayout multiVideoPluginLayout, List list, List list2, Integer[] numArr, Continuation continuation) {
        super(2, continuation);
        this.f335243e = multiVideoPluginLayout;
        this.f335244f = list;
        this.f335245g = list2;
        this.f335246h = numArr;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f335243e, this.f335244f, this.f335245g, this.f335246h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f335242d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.plugin.vlog.model.u0 u0Var = this.f335243e.G;
            List listU0 = ph5.z.u0(this.f335246h);
            this.f335242d = 1;
            List list = this.f335244f;
            List list2 = this.f335245g;
            u0Var.getClass();
            obj = kotlinx.coroutines.l.g(p1.f293216c, new com.tencent.mm.plugin.vlog.model.t0(u0Var, list, list2, listU0, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
