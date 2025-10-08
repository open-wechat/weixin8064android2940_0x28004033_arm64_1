package v61;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f379289d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f379290e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f379291f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(int i16, Bitmap bitmap, a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f379289d = i16;
        this.f379290e = bitmap;
        this.f379291f = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f379289d, this.f379290e, this.f379291f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y yVar = (y) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        yVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            float fMin = this.f379289d / Math.min(this.f379290e.getWidth(), this.f379290e.getHeight());
            f fVar = g.f379237i;
            if (fMin >= 1.0f) {
                Bitmap bitmap = this.f379290e;
                c0 c0Var = (c0) this.f379291f.f379227a.f70473p;
                kotlin.jvm.internal.o.f(c0Var, "getService(...)");
                fVar.a(bitmap, c0Var, false);
            } else {
                Bitmap bitmapB0 = com.tencent.mm.sdk.platformtools.x.B0(this.f379290e, fMin, fMin, true);
                if (bitmapB0 != null && !bitmapB0.isRecycled()) {
                    c0 c0Var2 = (c0) this.f379291f.f379227a.f70473p;
                    kotlin.jvm.internal.o.f(c0Var2, "getService(...)");
                    fVar.a(bitmapB0, c0Var2, true);
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrand.SecuritySnapshotContext", "scale and dispatch bitmap for " + this.f379291f.f379227a.f70470m + ", get exception:" + e16, null);
        }
        return f0.f319900a;
    }
}
