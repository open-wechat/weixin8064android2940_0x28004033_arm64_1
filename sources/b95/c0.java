package b95;

import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f13559d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d95.u f13560e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(g0 g0Var, d95.u uVar, Continuation continuation) {
        super(2, continuation);
        this.f13559d = g0Var;
        this.f13560e = uVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f13559d, this.f13560e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        rd4.a aVar;
        Size size;
        uh5.a aVar2 = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        g0 g0Var = this.f13559d;
        int i16 = g0Var.f13588p;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 <= 1 && (aVar = g0Var.f13581f) != null && (size = aVar.f344464f) != null) {
            int width = size.getWidth();
            int height = size.getHeight();
            if (width < height) {
                width = height;
            }
            d95.u uVar = this.f13560e;
            int i17 = uVar.f209347a;
            int i18 = uVar.f209348b;
            if (i17 < i18) {
                i17 = i18;
            }
            if (width != i17) {
                int i19 = 1280;
                if (i17 != 640) {
                    if (i17 != 1280 && i17 == 1920) {
                        i19 = 1920;
                    }
                } else if (nd4.b0.o()) {
                    g0Var.getClass();
                }
                g0Var.getClass();
                Size size2 = new Size(i19, (int) (i19 * (size.getHeight() / size.getWidth())));
                rd4.a aVar3 = g0Var.f13581f;
                if (kotlin.jvm.internal.o.b(aVar3 != null ? Boolean.valueOf(aVar3.g(size2.getWidth(), size2.getHeight())) : null, Boolean.FALSE)) {
                    m2.e("MicroMsg.ILinkVoIPCameraHelper", "current switch preview " + width + " and " + i17 + " failed", null);
                    g0Var.f13588p = g0Var.f13588p + 1;
                }
            }
        }
        return f0Var;
    }
}
