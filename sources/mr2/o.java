package mr2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import l52.o0;
import l52.p1;
import oh5.f0;
import wt.h0;

/* loaded from: classes13.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f306339d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f306340e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f306341f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f306342g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u f306343h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f306344i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(boolean z16, boolean z17, boolean z18, u uVar, boolean z19, Continuation continuation) {
        super(2, continuation);
        this.f306340e = z16;
        this.f306341f = z17;
        this.f306342g = z18;
        this.f306343h = uVar;
        this.f306344i = z19;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f306340e, this.f306341f, this.f306342g, this.f306343h, this.f306344i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f306339d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o0 o0Var = p1.L;
            o0Var.a().f87720d.f87646s = false;
            p1 p1VarA = o0Var.a();
            boolean z16 = this.f306340e;
            boolean z17 = this.f306341f;
            boolean z18 = this.f306342g;
            this.f306339d = 1;
            obj = p1.B2(p1VarA, z16, false, z17, null, z18, this, 10, null);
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
        boolean z19 = this.f306344i;
        u uVar = this.f306343h;
        if (zBooleanValue) {
            uVar.f306360q = true;
            if (z19) {
                uVar.B3().Q6(false);
            } else {
                xh1.m.a(uVar.getActivity(), false);
                h0 h0Var = (h0) ((oh5.n) uVar.f306350d).getValue();
                if (h0Var != null ? ((xh1.k) h0Var).e(null, uVar.getActivity().getWindow().getDecorView(), null, null, new p(uVar)) : false) {
                    uVar.B3().P6();
                    AppCompatActivity activity = uVar.getActivity();
                    MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
                    if (mMActivity != null) {
                        mMActivity.setNavigationbarColor(uVar.getResources().getColor(R.color.f35331b));
                    }
                }
            }
        } else {
            uVar.B3().Q6(false);
        }
        m2.j("MicroMsg.MegaVideoFloatBallAnimationUIC", "addFloatBall: ret=" + zBooleanValue + ", isPassive=" + this.f306340e + ", addFromSwipe=" + z19, null);
        return f0.f319900a;
    }
}
