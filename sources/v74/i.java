package v74;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.dz;
import gf5.h00;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import tw4.u7;
import vj.a9;
import vj.ga;
import vj.ia;
import wq4.kd;

/* loaded from: classes12.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f380048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f380049e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f380050f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a9 f380051g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(z zVar, Context context, a9 a9Var, Continuation continuation) {
        super(2, continuation);
        this.f380049e = zVar;
        this.f380050f = context;
        this.f380051g = a9Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f380049e, this.f380050f, this.f380051g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        Object objB;
        kd baseResponse;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f380048d;
        z zVar = this.f380049e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f380048d = 1;
            objB = zVar.b(null, 2, this);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objB = obj;
        }
        h00 h00Var = (h00) objB;
        boolean z16 = (h00Var == null || (baseResponse = h00Var.getBaseResponse()) == null || baseResponse.f403044d != 0) ? false : true;
        Context context = this.f380050f;
        a9 a9Var = this.f380051g;
        if (z16) {
            m2.j("MicroMsg.TingMembershipHelper", "joinMembershipByBindQQMusicVIP success", null);
            if ((h00Var.f240493h[3] ? h00Var.f240490e : new dz()) != null) {
                z zVar2 = this.f380049e;
                Context context2 = this.f380050f;
                dz dzVar = h00Var.f240493h[3] ? h00Var.f240490e : new dz();
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(R.raw.checkbox_selected);
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.f36535df);
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(dimensionPixelSize, dimensionPixelSize);
                marginLayoutParams.topMargin = context.getResources().getDimensionPixelSize(R.dimen.f36520d1);
                marginLayoutParams.bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.f36506cn);
                imageView.setLayoutParams(marginLayoutParams);
                z.c(zVar2, context2, dzVar, null, imageView, w74.a.f389589e, 0, new f(a9Var), new g(a9Var), null, new h(a9Var), 292, null);
            } else {
                m2.s("MicroMsg.TingMembershipHelper", "joinMembershipByBindQQMusicVIP success but succHalfPanel invalid", null);
                z.a(a9Var);
            }
        } else {
            if (a9Var != null) {
                a9Var.a(new ga(ia.f383106f, null));
            }
            zVar.getClass();
            u7.g(context, context.getString(R.string.lgg));
        }
        return f0.f319900a;
    }
}
