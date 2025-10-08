package be3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.palm.ui.PalmPrintFrontUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.security.NoSuchAlgorithmException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f14719d;

    /* renamed from: e */
    public final /* synthetic */ PalmPrintFrontUI f14720e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(PalmPrintFrontUI palmPrintFrontUI, Continuation continuation) {
        super(2, continuation);
        this.f14720e = palmPrintFrontUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f14720e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f14719d;
        PalmPrintFrontUI palmPrintFrontUI = this.f14720e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f14719d = 1;
            obj = PalmPrintFrontUI.L6(palmPrintFrontUI, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!zBooleanValue) {
            m2.e("MicroMsg.palmPrintFrontUI", "[initPalm] doCheckSdkResource failed", null);
            ae3.g gVar = ae3.g.f2712a;
            AppCompatActivity context = palmPrintFrontUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            gVar.i(context, 80010, "ERR_PALM_SDK_CHECK", (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
            return f0Var;
        }
        int i17 = PalmPrintFrontUI.f144064i;
        palmPrintFrontUI.getClass();
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        if (!pp4.u.a(palmPrintFrontUI, "android.permission.CAMERA", 16, "", "")) {
            m2.e("MicroMsg.palmPrintFrontUI", "[initPalm] doCheckPermission failed", null);
            return f0Var;
        }
        m2.j("MicroMsg.palmPrintFrontUI", "[initPalm] check success", null);
        palmPrintFrontUI.M6(palmPrintFrontUI.f144066f, palmPrintFrontUI.f144067g);
        return f0Var;
    }
}
