package fl3;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerImageLoaderDemoUI;
import java.security.NoSuchAlgorithmException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class k2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pe0.k f231403d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RepairerImageLoaderDemoUI f231404e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(pe0.k kVar, RepairerImageLoaderDemoUI repairerImageLoaderDemoUI, Continuation continuation) {
        super(2, continuation);
        this.f231403d = kVar;
        this.f231404e = repairerImageLoaderDemoUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k2(this.f231403d, this.f231404e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws NoSuchAlgorithmException {
        k2 k2Var = (k2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        byte[] bytes = "https://gtimg.wechatpay.cn/pay/img/home/solution/1.jpg".getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strD = gg5.y.d(bytes);
        kotlin.jvm.internal.o.d(strD);
        iu0.a aVar2 = new iu0.a(strD);
        aVar2.f272434b = "https://gtimg.wechatpay.cn/pay/img/home/solution/1.jpg";
        String strAa = ((wv.h) ((pe0.k0) bv4.n0.c(pe0.k0.class))).aa(this.f231403d, aVar2);
        bv4.m mVarC = bv4.n0.c(pe0.n0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pe0.n0 n0Var = (pe0.n0) mVarC;
        pe0.k kVar = this.f231403d;
        RepairerImageLoaderDemoUI repairerImageLoaderDemoUI = this.f231404e;
        hl.y1 y1Var = (hl.y1) ((oh5.n) repairerImageLoaderDemoUI.f).getValue();
        if (y1Var.f263062c == null) {
            y1Var.f263062c = (ImageView) y1Var.f263060a.findViewById(R.id.h5e);
        }
        ct4.z zVarBb = pe0.n0.bb(n0Var, strAa, kVar, y1Var.f263062c, null, 8, null);
        zVarBb.l("KeyCdnParams", aVar2);
        pe0.j.b((pe0.j) ((oh5.n) repairerImageLoaderDemoUI.h).getValue(), zVarBb, null, 2, null);
        return oh5.f0.f319900a;
    }
}
