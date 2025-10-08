package b95;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f13546d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f13547e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f13548f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f13549g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g0 f13550h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(int i16, int i17, g0 g0Var, Continuation continuation) {
        super(2, continuation);
        this.f13548f = i16;
        this.f13549g = i17;
        this.f13550h = g0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        b0 b0Var = new b0(this.f13548f, this.f13549g, this.f13550h, continuation);
        b0Var.f13547e = obj;
        return b0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f13546d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f13547e;
            StringBuilder sb6 = new StringBuilder("onCameraPreviewApply: ");
            int i17 = this.f13548f;
            sb6.append(i17);
            sb6.append(", ");
            int i18 = this.f13549g;
            sb6.append(i18);
            m2.j("MicroMsg.ILinkVoIPCameraHelper", sb6.toString(), null);
            g0 g0Var = this.f13550h;
            di5.u uVar = g0Var.f13585m;
            if (uVar != null) {
                Integer num = new Integer(g0Var.f13582g);
                Integer num2 = new Integer(i17);
                Integer num3 = new Integer(i18);
                rd4.a aVar2 = g0Var.f13581f;
                Integer num4 = new Integer(aVar2 != null ? aVar2.f344460b : 0);
                rd4.a aVar3 = g0Var.f13581f;
                Boolean boolValueOf = Boolean.valueOf(aVar3 == null || aVar3.f344459a);
                this.f13546d = 1;
                if (uVar.K(x0Var, num, num2, num3, num4, boolValueOf, this) == aVar) {
                    return aVar;
                }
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
