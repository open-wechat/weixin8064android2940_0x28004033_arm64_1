package qb4;

import com.tencent.mm.plugin.vlog.ui.MultiVideoFullScreenPluginLayout;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes10.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f335410d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MultiVideoFullScreenPluginLayout f335411e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f335412f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f335413g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Integer[] f335414h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(MultiVideoFullScreenPluginLayout multiVideoFullScreenPluginLayout, List list, List list2, Integer[] numArr, Continuation continuation) {
        super(2, continuation);
        this.f335411e = multiVideoFullScreenPluginLayout;
        this.f335412f = list;
        this.f335413g = list2;
        this.f335414h = numArr;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f335411e, this.f335412f, this.f335413g, this.f335414h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f335410d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.plugin.vlog.model.u0 u0Var = this.f335411e.H;
            List listU0 = ph5.z.u0(this.f335414h);
            this.f335410d = 1;
            List list = this.f335412f;
            List list2 = this.f335413g;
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
