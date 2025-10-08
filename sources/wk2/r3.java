package wk2;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.ui.MMActivity;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class r3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f393054d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b4 f393055e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tb2.e f393056f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qd2.m0 f393057g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f393058h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(b4 b4Var, tb2.e eVar, qd2.m0 m0Var, com.tencent.mm.plugin.finder.live.plugin.i iVar, Continuation continuation) {
        super(2, continuation);
        this.f393055e = b4Var;
        this.f393056f = eVar;
        this.f393057g = m0Var;
        this.f393058h = iVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r3(this.f393055e, this.f393056f, this.f393057g, this.f393058h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException, IOException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f393054d;
        qd2.m0 m0Var = this.f393057g;
        tb2.e eVar = this.f393056f;
        b4 b4Var = this.f393055e;
        uk2.b2 b2Var = uk2.b2.f373613a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = b4Var.itemView.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            this.f393054d = 1;
            obj = b2Var.h((MMActivity) context, eVar, m0Var, this);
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
            AppBrandLaunchReferrer appBrandLaunchReferrer = w0Var.f275975s;
            if (appBrandLaunchReferrer == null) {
                appBrandLaunchReferrer = new AppBrandLaunchReferrer();
            }
            JSONObject jSONObject = new JSONObject();
            String string = m0Var.f335606v.getString(27);
            if (string == null) {
                string = "";
            }
            jSONObject.put("cookies", string);
            appBrandLaunchReferrer.f72894d = 1;
            appBrandLaunchReferrer.f72897g = jSONObject.toString();
            w0Var.f275975s = appBrandLaunchReferrer;
            b2Var.k(w0Var);
            qb2.d4 d4Var = qb2.d4.f334257a;
            Context context2 = b4Var.itemView.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f393058h;
            d4Var.o(context2, eVar, w0Var, iVar != null ? iVar.X0() : null);
            androidx.recyclerview.widget.c2 c2Var = b4Var.S;
            vk2.l1 l1Var = c2Var instanceof vk2.l1 ? (vk2.l1) c2Var : null;
            if (l1Var != null) {
                l1Var.R(yc2.u3.f434611i, m0Var, 3, w0Var, b4Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
