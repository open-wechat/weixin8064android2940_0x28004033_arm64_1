package vk2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.finder.live.viewmodel.q9;
import com.tencent.mm.ui.MMActivity;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import md2.k4;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.s8;
import qb2.dd;
import qb2.e4;
import sf2.j5;
import uk2.b2;
import wk2.b4;
import yc2.h4;
import yc2.u3;

/* loaded from: classes3.dex */
public final class k1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f383809d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f383810e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j5 f383811f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b4 f383812g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(l1 l1Var, j5 j5Var, b4 b4Var, Continuation continuation) {
        super(2, continuation);
        this.f383810e = l1Var;
        this.f383811f = j5Var;
        this.f383812g = b4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k1(this.f383810e, this.f383811f, this.f383812g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException, IOException {
        com.tencent.mm.plugin.finder.live.plugin.i iVar;
        dd ddVarV0;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f383809d;
        j5 j5Var = this.f383811f;
        l1 l1Var = this.f383810e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            b2 b2Var = b2.f373613a;
            Context context = l1Var.f383824h;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            this.f383809d = 1;
            obj = b2Var.g((MMActivity) context, l1Var.f383826m, (qd2.m0) j5Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        j11.w0 w0Var = (j11.w0) obj;
        if (w0Var != null) {
            if (l1Var.f383825i) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
                h4 h4Var = yc2.h0.f433913i;
                String str = w0Var.f275952b;
                h4Var.getClass();
                if (str == null) {
                    str = "";
                }
                h4Var.f433945d = str;
            }
            AppBrandLaunchReferrer appBrandLaunchReferrer = w0Var.f275975s;
            if (appBrandLaunchReferrer == null) {
                appBrandLaunchReferrer = new AppBrandLaunchReferrer();
            }
            JSONObject jSONObject = new JSONObject();
            qd2.m0 m0Var = (qd2.m0) j5Var;
            String string = m0Var.f335606v.getString(27);
            jSONObject.put("cookies", string != null ? string : "");
            appBrandLaunchReferrer.f72894d = 1;
            appBrandLaunchReferrer.f72897g = jSONObject.toString();
            w0Var.f275975s = appBrandLaunchReferrer;
            b4 b4Var = this.f383812g;
            Context context2 = b4Var.itemView.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((q9) ((s8) zVar.a((AppCompatActivity) context2).c(s8.class))).I3(((zd2.x0) l1Var.f383826m.a(zd2.x0.class)).f444317q.getLong(0), w0Var);
            k4 k4Var = k4.f304092a;
            Context context3 = l1Var.f383824h;
            k4Var.g3(context3, true);
            uk2.h1 h1Var = l1Var.f383836w;
            if (h1Var != null && (iVar = h1Var.f373700h) != null && (ddVarV0 = iVar.V0()) != null) {
                kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                ((e4) ddVarV0).g0((MMActivity) context3, m0Var, new j1(l1Var, w0Var, j5Var));
            }
            l1Var.R(u3.f434613m, m0Var, 1, w0Var, b4Var);
        }
        return oh5.f0.f319900a;
    }
}
