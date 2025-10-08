package fl3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerImageLoaderDemoUI;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class n2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f231437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pe0.k f231438e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RepairerImageLoaderDemoUI f231439f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(pe0.k kVar, RepairerImageLoaderDemoUI repairerImageLoaderDemoUI, Continuation continuation) {
        super(2, continuation);
        this.f231438e = kVar;
        this.f231439f = repairerImageLoaderDemoUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n2(this.f231438e, this.f231439f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f231437d;
        RepairerImageLoaderDemoUI repairerImageLoaderDemoUI = this.f231439f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            pe0.h hVar = new pe0.h("https://gtimg.wechatpay.cn/pay/img/home/solution/2.jpg");
            String strGa = ((qy2.g) ((pe0.n0) bv4.n0.c(pe0.n0.class))).ga(hVar, this.f231438e);
            bv4.m mVarC = bv4.n0.c(pe0.n0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ct4.z zVarBb = pe0.n0.bb((pe0.n0) mVarC, strGa, this.f231438e, null, null, 12, null);
            zVarBb.l("Common_HttpParams", hVar);
            pe0.b bVar = (pe0.b) ((oh5.n) repairerImageLoaderDemoUI.i).getValue();
            this.f231437d = 1;
            obj = bVar.a(zVarBb, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            LifecycleScope lifecycleScopeL6 = repairerImageLoaderDemoUI.L6();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(lifecycleScopeL6, kotlinx.coroutines.internal.b0.f293133a, null, new m2(repairerImageLoaderDemoUI, bitmap, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
