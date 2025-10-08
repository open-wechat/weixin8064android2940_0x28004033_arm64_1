package y62;

import android.content.Context;
import com.tencent.mm.rfx.RfxPagFile;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.libpag.PAGFile;
import wq4.kw1;
import wq4.qw2;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class u6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f431883d;

    /* renamed from: e */
    public Object f431884e;

    /* renamed from: f */
    public Object f431885f;

    /* renamed from: g */
    public Object f431886g;

    /* renamed from: h */
    public int f431887h;

    /* renamed from: i */
    public final /* synthetic */ kw1 f431888i;

    /* renamed from: m */
    public final /* synthetic */ xa1 f431889m;

    /* renamed from: n */
    public final /* synthetic */ j7 f431890n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6(kw1 kw1Var, xa1 xa1Var, j7 j7Var, Continuation continuation) {
        super(2, continuation);
        this.f431888i = kw1Var;
        this.f431889m = xa1Var;
        this.f431890n = j7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u6(this.f431888i, this.f431889m, this.f431890n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String string;
        MMPAGView mMPAGView;
        Object objB;
        String str;
        j82.a aVar;
        Object objD;
        j82.a aVar2;
        MMPAGView mMPAGView2;
        MMPAGView mMPAGView3;
        qw2 qw2Var;
        Object objU9;
        j82.a aVar3;
        j7 j7Var;
        qw2 qw2Var2;
        uh5.a aVar4 = uh5.a.f373049d;
        int i16 = this.f431887h;
        kw1 kw1Var = this.f431888i;
        j7 j7Var2 = this.f431890n;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            nd2.p.f310209c.a(kw1Var);
            j82.a aVar5 = new j82.a(this.f431889m);
            String str2 = (!j7Var2.I3() ? (string = kw1Var.getString(0)) == null : (string = kw1Var.getString(4)) == null) ? string : "";
            com.tencent.mm.sdk.platformtools.m2.j(j7Var2.f430970m, "[onStatusFundingSuc] start download url:" + str2 + ", isLandscape:" + j7Var2.I3(), null);
            boolean zA = x52.nl.f420402a.a(s65.x5.B1);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            MMPAGView mMPAGView4 = new MMPAGView(context);
            s65.k2 k2Var = s65.k2.f352543a;
            s65.i2[] i2VarArr = s65.i2.f352507d;
            mMPAGView4.o(zA);
            if (zA) {
                yi.j jVarC = pe2.d.f326752a.c();
                this.f431883d = aVar5;
                this.f431884e = str2;
                this.f431885f = mMPAGView4;
                this.f431887h = 1;
                mMPAGView = mMPAGView4;
                String str3 = str2;
                objD = yi.j.d(jVarC, str2, null, this, 2, null);
                if (objD == aVar4) {
                    return aVar4;
                }
                str = str3;
                aVar = aVar5;
                mMPAGView.setComposition((RfxPagFile) objD);
            } else {
                mMPAGView = mMPAGView4;
                String str4 = str2;
                yi.j jVarC2 = pe2.d.f326752a.c();
                this.f431883d = aVar5;
                this.f431884e = str4;
                this.f431885f = mMPAGView;
                this.f431887h = 2;
                objB = yi.j.b(jVarC2, str4, null, this, 2, null);
                if (objB == aVar4) {
                    return aVar4;
                }
                str = str4;
                aVar = aVar5;
                mMPAGView.setComposition((PAGFile) objB);
            }
        } else if (i16 == 1) {
            MMPAGView mMPAGView5 = (MMPAGView) this.f431885f;
            str = (String) this.f431884e;
            aVar = (j82.a) this.f431883d;
            ResultKt.throwOnFailure(obj);
            mMPAGView = mMPAGView5;
            objD = obj;
            mMPAGView.setComposition((RfxPagFile) objD);
        } else {
            if (i16 != 2) {
                if (i16 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                qw2 qw2Var3 = (qw2) this.f431886g;
                j7 j7Var3 = (j7) this.f431885f;
                MMPAGView mMPAGView6 = (MMPAGView) this.f431884e;
                aVar3 = (j82.a) this.f431883d;
                ResultKt.throwOnFailure(obj);
                mMPAGView3 = mMPAGView6;
                j7Var = j7Var3;
                qw2Var2 = qw2Var3;
                objU9 = obj;
                oh5.o oVar = (oh5.o) objU9;
                boolean zBooleanValue = ((Boolean) oVar.f319915d).booleanValue();
                String str5 = (String) oVar.f319916e;
                com.tencent.mm.sdk.platformtools.m2.j(j7Var.f430970m, "music url:" + qw2Var2.getString(0) + ", succ:" + zBooleanValue + ", path:" + str5, null);
                aVar2 = aVar3;
                mMPAGView2 = mMPAGView3;
                ((ld2.e1) ((zd2.v0) j7Var2.business(zd2.v0.class)).f444149g).b(aVar2);
                j7Var2.f430969l1 = mMPAGView2.c();
                return oh5.f0.f319900a;
            }
            MMPAGView mMPAGView7 = (MMPAGView) this.f431885f;
            str = (String) this.f431884e;
            aVar = (j82.a) this.f431883d;
            ResultKt.throwOnFailure(obj);
            mMPAGView = mMPAGView7;
            objB = obj;
            mMPAGView.setComposition((PAGFile) objB);
        }
        aVar2 = aVar;
        mMPAGView2 = mMPAGView;
        aVar2.f278517b = new Long(mMPAGView2.c());
        com.tencent.mm.sdk.platformtools.m2.j(j7Var2.f430970m, "[onStatusFundingSuc] get duration suc, url = " + str + ", duration = " + aVar2.f278517b, null);
        wq4.f7 f7Var = j7Var2.I3() ? (wq4.f7) kw1Var.getCustom(7) : (wq4.f7) kw1Var.getCustom(6);
        if (f7Var == null || (qw2Var = (qw2) f7Var.getCustom(0)) == null) {
            mMPAGView3 = mMPAGView2;
            aVar2 = aVar2;
            mMPAGView2 = mMPAGView3;
            ((ld2.e1) ((zd2.v0) j7Var2.business(zd2.v0.class)).f444149g).b(aVar2);
            j7Var2.f430969l1 = mMPAGView2.c();
            return oh5.f0.f319900a;
        }
        String string2 = qw2Var.getString(0);
        if (string2 == null || string2.length() == 0) {
            ((ld2.e1) ((zd2.v0) j7Var2.business(zd2.v0.class)).f444149g).b(aVar2);
            j7Var2.f430969l1 = mMPAGView2.c();
            return oh5.f0.f319900a;
        }
        bv4.m mVarC = bv4.n0.c(rw.u.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        rw.w wVarE5 = rw.u.e5((rw.u) mVarC, null, 1, null);
        String string3 = qw2Var.getString(0);
        if (string3 == null) {
            string3 = "";
        }
        this.f431883d = aVar2;
        this.f431884e = mMPAGView2;
        this.f431885f = j7Var2;
        this.f431886g = qw2Var;
        this.f431887h = 3;
        mMPAGView3 = mMPAGView2;
        objU9 = rw.w.u9(wVarE5, string3, false, null, 0, 0, null, null, this, 126, null);
        if (objU9 == aVar4) {
            return aVar4;
        }
        aVar3 = aVar2;
        j7Var = j7Var2;
        qw2Var2 = qw2Var;
        oh5.o oVar2 = (oh5.o) objU9;
        boolean zBooleanValue2 = ((Boolean) oVar2.f319915d).booleanValue();
        String str52 = (String) oVar2.f319916e;
        com.tencent.mm.sdk.platformtools.m2.j(j7Var.f430970m, "music url:" + qw2Var2.getString(0) + ", succ:" + zBooleanValue2 + ", path:" + str52, null);
        aVar2 = aVar3;
        mMPAGView2 = mMPAGView3;
        ((ld2.e1) ((zd2.v0) j7Var2.business(zd2.v0.class)).f444149g).b(aVar2);
        j7Var2.f430969l1 = mMPAGView2.c();
        return oh5.f0.f319900a;
    }
}
