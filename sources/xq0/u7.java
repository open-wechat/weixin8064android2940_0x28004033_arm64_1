package xq0;

import android.util.Size;
import android.view.Surface;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class u7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426757d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Surface f426758e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Size f426759f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7(ShootComposingPluginLayout shootComposingPluginLayout, Surface surface, Size size, Continuation continuation) {
        super(2, continuation);
        this.f426757d = shootComposingPluginLayout;
        this.f426758e = surface;
        this.f426759f = size;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u7(this.f426757d, this.f426758e, this.f426759f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426757d;
        boolean z16 = shootComposingPluginLayout.B1;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z16) {
            return f0Var;
        }
        em0.j jVar = shootComposingPluginLayout.f65462q;
        em0.h hVar = jVar instanceof em0.h ? (em0.h) jVar : null;
        if (hVar != null) {
            Size size = this.f426759f;
            hVar.z(this.f426758e, new Integer(size.getWidth()), new Integer(size.getHeight()));
        }
        return f0Var;
    }
}
