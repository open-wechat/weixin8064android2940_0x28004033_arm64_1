package s72;

import android.content.Context;
import android.content.res.AssetManager;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class x3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f353465d;

    /* renamed from: e */
    public final /* synthetic */ c4 f353466e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(c4 c4Var, Continuation continuation) {
        super(2, continuation);
        this.f353466e = c4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x3(this.f353466e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        AssetManager assets;
        Context context;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353465d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c4 c4Var = this.f353466e;
            MMPAGView mMPAGView = c4Var.f352844h;
            if (mMPAGView != null) {
                c75.s0 s0Var = c4Var.f369882d.f369890i;
                if (s0Var == null || (context = s0Var.f20431e) == null || (assets = context.getAssets()) == null) {
                    assets = com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets();
                }
                kotlin.jvm.internal.o.d(assets);
                mMPAGView.k(assets, "finder_feed_small_lottery_anim.pag");
            }
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            w3 w3Var = new w3(c4Var, null);
            this.f353465d = 1;
            if (kotlinx.coroutines.l.g(f3Var, w3Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
