package cc2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import java.util.regex.Pattern;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import qb2.dd;

/* loaded from: classes.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f22225d;

    /* renamed from: e */
    public /* synthetic */ boolean f22226e;

    /* renamed from: f */
    public final /* synthetic */ h f22227f;

    /* renamed from: g */
    public final /* synthetic */ View f22228g;

    /* renamed from: h */
    public final /* synthetic */ LoadingSwitchBtn f22229h;

    /* renamed from: i */
    public final /* synthetic */ p8 f22230i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, View view, LoadingSwitchBtn loadingSwitchBtn, p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f22227f = hVar;
        this.f22228g = view;
        this.f22229h = loadingSwitchBtn;
        this.f22230i = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f fVar = new f(this.f22227f, this.f22228g, this.f22229h, this.f22230i, continuation);
        fVar.f22226e = ((Boolean) obj).booleanValue();
        return fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22225d;
        if (i16 != 0) {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f22226e;
        h hVar = this.f22227f;
        int i17 = hVar.k() ? R.id.okv : R.id.qqx;
        View view = this.f22228g;
        String string = ((TextView) view.findViewById(i17)).getText().toString();
        View viewFindViewById = view.findViewById(hVar.k() ? R.id.hvi : R.id.qlg);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        hVar.s(string, viewFindViewById, this.f22229h);
        dc2.e.e(hVar, false, 1, null);
        boolean z17 = !z16;
        boolean zK = hVar.k();
        this.f22225d = 1;
        hVar.getClass();
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
        rVar.j();
        us4.n nVar = new us4.n(rVar);
        p8 p8Var = this.f22230i;
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "switchVisitorAnonymous isEnable:" + z17 + ", isLiving:" + zK, null);
        if (z17) {
            ((zd2.z0) p8Var.c(zd2.z0.class)).K3(1);
            zd2.v0 v0Var = (zd2.v0) p8Var.c(zd2.v0.class);
            int i18 = ((zd2.v0) p8Var.c(zd2.v0.class)).f444195p;
            Pattern pattern = ah0.v.f3296a;
            v0Var.n5(i18 | 8192);
        } else {
            ((zd2.z0) p8Var.c(zd2.z0.class)).K3(0);
            zd2.v0 v0Var2 = (zd2.v0) p8Var.c(zd2.v0.class);
            int i19 = ((zd2.v0) p8Var.c(zd2.v0.class)).f444195p;
            Pattern pattern2 = ah0.v.f3296a;
            v0Var2.n5(i19 & (-8193));
        }
        if (zK) {
            Integer num = new Integer(1);
            int i26 = z17 ? 2 : 3;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 6);
            num.intValue();
            jSONObject.put("type", num.intValue());
            jSONObject.put("sub_element", 5);
            jSONObject.put("sub_type", i26);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
        } else {
            Integer num2 = new Integer(1);
            int i27 = z17 ? 2 : 3;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("element", 6);
            num2.intValue();
            jSONObject2.put("type", num2.intValue());
            jSONObject2.put("sub_element", 5);
            jSONObject2.put("sub_type", i27);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa qaVar = (qa) mVarC2;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar, 37L, jSONObject2.toString(), null, 4, null);
        }
        if (zK) {
            g gVar = new g(p8Var, nVar);
            ld2.g2.f297647a.f("VisitorAnonymous", ((zd2.v0) p8Var.c(zd2.v0.class)).f444195p);
            dd ddVarF = p8Var.f();
            if (ddVarF != null) {
                dd.a(ddVarF, ((zd2.x0) p8Var.c(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) p8Var.c(zd2.x0.class)).f444313m, ((zd2.v0) p8Var.c(zd2.v0.class)).f444195p, 8192L, 0, gVar, 16, null);
            }
        } else {
            nVar.a(Boolean.TRUE);
        }
        Object objI = rVar.i();
        return objI == aVar ? aVar : objI;
    }
}
