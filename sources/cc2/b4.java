package cc2;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;

/* loaded from: classes.dex */
public final class b4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f22099d;

    /* renamed from: e */
    public Object f22100e;

    /* renamed from: f */
    public int f22101f;

    /* renamed from: g */
    public /* synthetic */ boolean f22102g;

    /* renamed from: h */
    public final /* synthetic */ p8 f22103h;

    /* renamed from: i */
    public final /* synthetic */ c4 f22104i;

    /* renamed from: m */
    public final /* synthetic */ View f22105m;

    /* renamed from: n */
    public final /* synthetic */ LoadingSwitchBtn f22106n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(p8 p8Var, c4 c4Var, View view, LoadingSwitchBtn loadingSwitchBtn, Continuation continuation) {
        super(2, continuation);
        this.f22103h = p8Var;
        this.f22104i = c4Var;
        this.f22105m = view;
        this.f22106n = loadingSwitchBtn;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        b4 b4Var = new b4(this.f22103h, this.f22104i, this.f22105m, this.f22106n, continuation);
        b4Var.f22102g = ((Boolean) obj).booleanValue();
        return b4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b4) create(Boolean.valueOf(((Boolean) obj).booleanValue()), (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22101f;
        if (i16 != 0) {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f22102g;
        p8 p8Var = this.f22103h;
        if (z16) {
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ((g70.f) jVar).getClass();
            if (!pp4.u.d(context, "android.permission.ACCESS_FINE_LOCATION", false)) {
                b32.i1.f0((b32.i1) d05.u.f207372a.e(pp2.f5.class).c(b32.i1.class), p8Var.f22521d, false, 2, null);
                return Boolean.FALSE;
            }
            if (((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ga(yt4.h0.LOCAION, yt4.g0.f439604o, z3.f22814a)) {
                return Boolean.FALSE;
            }
        }
        View view = this.f22105m;
        String string = ((TextView) view.findViewById(R.id.rvw)).getText().toString();
        View viewFindViewById = view.findViewById(R.id.rtc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        c4 c4Var = this.f22104i;
        c4Var.s(string, viewFindViewById, this.f22106n);
        ((zd2.d4) p8Var.c(zd2.d4.class)).F = z16;
        this.f22099d = p8Var;
        this.f22100e = c4Var;
        this.f22102g = z16;
        this.f22101f = 1;
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
        rVar.j();
        us4.n nVar = new us4.n(rVar);
        boolean zY = ah0.v.y(((zd2.v0) p8Var.c(zd2.v0.class)).f444195p, 134217728);
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "enable/disable show location isOpenShowLocation: " + zY, null);
        int i17 = zY ? 11 : 10;
        if (c4Var.k()) {
            Integer num = new Integer(2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 6);
            num.intValue();
            jSONObject.put("type", num.intValue());
            jSONObject.put("sub_element", 10);
            jSONObject.put("sub_type", i17);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
        } else {
            Integer num2 = new Integer(2);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("element", 6);
            num2.intValue();
            jSONObject2.put("type", num2.intValue());
            jSONObject2.put("sub_element", 10);
            jSONObject2.put("sub_type", i17);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa qaVar = (qa) mVarC2;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar, 37L, jSONObject2.toString(), null, 4, null);
        }
        p8Var.i(134217728, z16, c4Var.k(), new a4(p8Var, z16, c4Var, nVar));
        Object objI = rVar.i();
        return objI == aVar ? aVar : objI;
    }
}
