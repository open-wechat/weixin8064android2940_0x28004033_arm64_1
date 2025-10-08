package sl0;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f357173d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f357174e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f357175f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f357176g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(f0 f0Var, float f16, float f17, Continuation continuation) {
        super(2, continuation);
        this.f357174e = f0Var;
        this.f357175f = f16;
        this.f357176g = f17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f357174e, this.f357175f, this.f357176g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f357173d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f0 f0Var2 = this.f357174e;
            vl0.i iVar = f0Var2.f357097e;
            boolean z16 = false;
            if (iVar != null && ((vl0.f) iVar).f384197n.f4303f) {
                z16 = true;
            }
            if (!z16) {
                m2.e("MicroMsg.Camera.CameraKit", "camera is not previewing,ignore focusOn", null);
                return f0Var;
            }
            StringBuilder sb6 = new StringBuilder("focusOn point[");
            float f16 = this.f357175f;
            sb6.append(f16);
            sb6.append(' ');
            float f17 = this.f357176g;
            sb6.append(f17);
            sb6.append(']');
            m2.j("MicroMsg.Camera.CameraKit", sb6.toString(), null);
            vl0.i iVar2 = f0Var2.f357097e;
            if (iVar2 != null) {
                iVar2.h(f16, f17);
            }
            i2 i2Var = f0Var2.f357103u;
            oh5.l lVar = new oh5.l(em0.g.f222065g, new Bundle());
            this.f357173d = 1;
            ((g3) i2Var).emit(lVar, this);
            if (f0Var == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
