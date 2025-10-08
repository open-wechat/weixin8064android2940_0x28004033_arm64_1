package uk2;

import android.content.Context;
import com.tencent.mm.feature.finder.live.z5;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.xw1;
import wq4.zw1;
import yc2.u3;

/* loaded from: classes3.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f373743d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f373744e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f373745f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(h1 h1Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f373744e = h1Var;
        this.f373745f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f373744e, this.f373745f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object objMa;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f373743d;
        h1 h1Var = this.f373744e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z5 z5Var = (z5) bv4.n0.c(z5.class);
            Context context = h1Var.f373696d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            tb2.e eVar = h1Var.f373698f;
            this.f373743d = 1;
            objMa = z5Var.ma(context, 0L, eVar, 1, true, false, this);
            if (objMa == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMa = obj;
        }
        zw1 zw1Var = (zw1) objMa;
        LinkedList<xw1> list = zw1Var != null ? zw1Var.getList(1) : null;
        if ((list == null || list.isEmpty()) || !h1Var.y()) {
            h1Var.q();
        } else {
            h1Var.i().setVisibility(0);
            if (h1Var.H == null) {
                Context context2 = h1Var.f373696d.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                zk2.r2 r2Var = new zk2.r2(context2, 0L, 1, new g(h1Var, null));
                h1Var.i().removeAllViews();
                h1Var.i().addView(r2Var.d(), -1, -2);
                h1Var.h().setTranslationYChangedListener(new h(h1Var));
                h1Var.H = r2Var;
            }
            zk2.r2 r2Var2 = h1Var.H;
            if (r2Var2 != null) {
                r2Var2.f(zw1Var);
            }
            if (this.f373745f) {
                h1Var.getClass();
                for (xw1 xw1Var : list) {
                    bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    yc2.p0 p0Var = (yc2.p0) mVarC;
                    u3 u3Var = u3.Q;
                    String strT = ah0.v.t(xw1Var.getLong(1));
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cur_page_type", 1);
                    jSONObject.put("bubble_type", xw1Var.getInteger(2));
                    yc2.p0.Zb(p0Var, u3Var, null, strT, null, null, null, 0, 0L, jSONObject, null, null, null, false, null, 16120, null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
