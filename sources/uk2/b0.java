package uk2;

import android.content.Context;
import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import md2.k4;
import org.json.JSONException;
import qb2.d4;
import tw4.u7;
import wq4.ao1;
import wq4.kd;
import wq4.oh5;
import yc2.u3;
import zd2.c6;

/* loaded from: classes3.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f373607d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f373608e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qd2.k0 f373609f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(h1 h1Var, qd2.k0 k0Var, Continuation continuation) {
        super(2, continuation);
        this.f373608e = h1Var;
        this.f373609f = k0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f373608e, this.f373609f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        h1 h1Var;
        String str;
        Class cls;
        qd2.k0 k0Var;
        Object objH;
        kd kdVar;
        oh5 oh5Var;
        String str2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f373607d;
        qd2.k0 k0Var2 = this.f373609f;
        h1 h1Var2 = this.f373608e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k4 k4Var = k4.f304092a;
            Context context = h1Var2.f373696d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            k4Var.g3(context, true);
            d4 d4Var = d4.f334257a;
            Context context2 = h1Var2.f373696d.getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            tb2.e eVar = h1Var2.f373698f;
            boolean zV = h1Var2.v();
            boolean z16 = ((c6) h1Var2.f373698f.a(c6.class)).f443646g;
            long j16 = ((zd2.x0) h1Var2.f373698f.a(zd2.x0.class)).f444317q.getLong(0);
            long j17 = ((zd2.x0) h1Var2.f373698f.a(zd2.x0.class)).f444313m;
            String str3 = ((zd2.v0) h1Var2.f373698f.a(zd2.v0.class)).f444185n;
            byte[] bArr = ((zd2.x0) h1Var2.f373698f.a(zd2.x0.class)).f444314n;
            String str4 = ((zd2.v0) h1Var2.f373698f.a(zd2.v0.class)).E3;
            String str5 = k0Var2.f335600x;
            String str6 = ((zd2.v0) h1Var2.f373698f.a(zd2.v0.class)).f444126b5;
            this.f373607d = 1;
            h1Var = h1Var2;
            str = "getContext(...)";
            cls = c6.class;
            k0Var = k0Var2;
            objH = d4Var.h((MMActivity) context2, eVar, zV, z16, j16, j17, str3, bArr, str4, str5, 3, str6, (4096 & 4096) != 0 ? Boolean.TRUE : null, this);
            if (objH == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objH = obj;
            h1Var = h1Var2;
            str = "getContext(...)";
            cls = c6.class;
            k0Var = k0Var2;
        }
        oh5.l lVar = (oh5.l) objH;
        k4 k4Var2 = k4.f304092a;
        h1 h1Var3 = h1Var;
        Context context3 = h1Var3.f373696d.getContext();
        kotlin.jvm.internal.o.f(context3, str);
        k4Var2.g3(context3, false);
        if (((Boolean) lVar.f319907d).booleanValue()) {
            c6 c6Var = (c6) h1Var3.f373698f.a(cls);
            String string = k0Var.f335598v.getString(20);
            if (string == null) {
                string = "";
            }
            c6Var.V = string;
            h1Var3.e(Boolean.FALSE);
        } else {
            ao1 ao1Var = (ao1) lVar.f319908e;
            if (ao1Var != null && (kdVar = (kd) ao1Var.getCustom(0)) != null && (oh5Var = kdVar.f403045e) != null && (str2 = oh5Var.f406577d) != null) {
                u7.g(h1Var3.f373696d.getContext(), str2);
            }
            h1Var3.F();
            com.tencent.mm.sdk.platformtools.m2.s("Finder.LiveShoppingListPlugin", "get shop shelf failed on gotouse", null);
        }
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.hc((yc2.p0) mVarC, u3.D, this.f373609f, "0", null, 8, null);
        return oh5.f0.f319900a;
    }
}
