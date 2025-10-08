package com.tencent.mm.feature.finder.live;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.finder.view.fi;
import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.ge;
import wq4.cu2;
import wq4.la0;
import wq4.t41;

/* loaded from: classes3.dex */
public final class t5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f63054d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j11.w0 f63055e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z5 f63056f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f63057g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f63058h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f63059i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(j11.w0 w0Var, z5 z5Var, Context context, String str, long j16, Continuation continuation) {
        super(2, continuation);
        this.f63055e = w0Var;
        this.f63056f = z5Var;
        this.f63057g = context;
        this.f63058h = str;
        this.f63059i = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t5(this.f63055e, this.f63056f, this.f63057g, this.f63058h, this.f63059i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object objAa;
        String objectNonceId;
        String string;
        HalfScreenConfig halfScreenConfigA;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f63054d;
        Context context = this.f63057g;
        z5 z5Var = this.f63056f;
        j11.w0 w0Var = this.f63055e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
            w0Var.f275954c = md2.j4.f304079a.x();
            z5 z5Var2 = this.f63056f;
            Context context2 = this.f63057g;
            String str = this.f63058h;
            long j16 = this.f63059i;
            this.f63054d = 1;
            objAa = z5.aa(z5Var2, context2, str, j16, this);
            if (objAa == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                z5Var.da(w0Var);
                ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(context, w0Var);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
            objAa = obj;
        }
        oh5.l lVar = (oh5.l) objAa;
        FinderObject finderObject = (FinderObject) lVar.f319907d;
        t41 t41Var = (t41) lVar.f319908e;
        String strT = ah0.v.t(finderObject != null ? finderObject.getId() : 0L);
        if (finderObject == null || (objectNonceId = finderObject.getObjectNonceId()) == null) {
            objectNonceId = "";
        }
        j11.p0 p0Var = w0Var.f275965i;
        ge geVar = p0Var instanceof ge ? (ge) p0Var : null;
        String str2 = geVar != null ? geVar.f334413u : null;
        z5Var.getClass();
        int integer = t41Var != null ? t41Var.getInteger(3) : 0;
        int integer2 = t41Var != null ? t41Var.getInteger(2) : 0;
        boolean z16 = integer == 1 && integer2 == 1;
        String str3 = z5Var.f63178d;
        com.tencent.mm.sdk.platformtools.m2.j(str3, "isLiving = " + integer + ", isInLivingRoom = " + integer2, null);
        if (z16) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("feedId", strT);
            jSONObject.put("nonceId", objectNonceId);
            jSONObject.put("lastGMsgId", str2 == null ? "" : str2);
            string = jSONObject.toString();
        } else {
            string = "";
        }
        kotlin.jvm.internal.o.d(string);
        com.tencent.mm.sdk.platformtools.m2.j(str3, "fillTraceInfoToTongue lastGMsgId:" + str2, null);
        if (z16) {
            ((v52.d5) bv4.n0.c(v52.d5.class)).getClass();
            w0Var.U = fi.class;
            w0Var.V = string;
        }
        cu2 cu2Var = t41Var != null ? (cu2) t41Var.getCustom(1) : null;
        if (cu2Var != null) {
            np2.b bVar = np2.b.f313277b;
            j11.p0 p0Var2 = w0Var.f275965i;
            ah0.z.a(bVar, "setDragBarIfNeeded", p0Var2 != null && (p0Var2 instanceof ge), ah0.w.f3300g, null, false, false, new w5(w0Var), 56, null);
            j11.p0 p0Var3 = w0Var.f275965i;
            ge geVar2 = p0Var3 != null ? p0Var3 instanceof ge ? (ge) p0Var3 : null : new ge();
            la0 la0Var = (la0) cu2Var.getCustom(8);
            boolean z17 = la0Var != null && la0Var.getInteger(6) == 1;
            com.tencent.mm.sdk.platformtools.m2.j(str3, "open with dragbar = " + z17, null);
            if (geVar2 != null) {
                geVar2.f334406n = z17;
            }
            w0Var.f275965i = geVar2;
            HalfScreenConfig halfScreenConfig = w0Var.G;
            if (halfScreenConfig != null) {
                com.tencent.mm.plugin.appbrand.config.k kVarE = halfScreenConfig.e();
                HalfScreenConfig halfScreenConfig2 = w0Var.G;
                kVarE.f73109l = halfScreenConfig2.f72943n;
                kVarE.C = halfScreenConfig2.d() && z17;
                la0 la0Var2 = (la0) cu2Var.getCustom(8);
                kVarE.H = !(la0Var2 != null && la0Var2.getInteger(5) == 1);
                halfScreenConfigA = kVarE.a();
            } else {
                halfScreenConfigA = null;
            }
            w0Var.G = halfScreenConfigA;
        }
        if (md2.k4.f304092a.G1(t41Var != null ? (cu2) t41Var.getCustom(1) : null)) {
            com.tencent.mm.plugin.appbrand.config.k kVarE2 = w0Var.G.e();
            kVarE2.f73111n = true;
            kVarE2.f73108k = h21.a2.f258101e;
            kVarE2.C = true;
            kVarE2.f73118u = new HalfScreenConfig.ShareActionConfig(true, "");
            w0Var.G = kVarE2.a();
            w0Var.Y = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47391m81);
        }
        cu2 cu2Var2 = t41Var != null ? (cu2) t41Var.getCustom(1) : null;
        this.f63054d = 2;
        if (z5Var.Fa(context, cu2Var2, this) == aVar) {
            return aVar;
        }
        z5Var.da(w0Var);
        ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(context, w0Var);
        return oh5.f0.f319900a;
    }
}
