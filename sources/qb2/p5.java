package qb2;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import wq4.a02;
import wq4.al2;
import wq4.jp1;
import wq4.rq0;
import wq4.v61;

/* loaded from: classes3.dex */
public final class p5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f334771d;

    /* renamed from: e */
    public final /* synthetic */ boolean f334772e;

    /* renamed from: f */
    public final /* synthetic */ FinderObject f334773f;

    /* renamed from: g */
    public final /* synthetic */ al2 f334774g;

    /* renamed from: h */
    public final /* synthetic */ v61 f334775h;

    /* renamed from: i */
    public final /* synthetic */ byte[] f334776i;

    public p5(Context context, boolean z16, FinderObject finderObject, al2 al2Var, v61 v61Var, byte[] bArr) {
        this.f334771d = context;
        this.f334772e = z16;
        this.f334773f = finderObject;
        this.f334774g = al2Var;
        this.f334775h = v61Var;
        this.f334776i = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        a02 a02VarU;
        long j16;
        x5 x5Var = x5.f335102a;
        Context context2 = this.f334771d;
        boolean zA = x5Var.a(context2);
        FinderObject finderObject = this.f334773f;
        al2 al2Var = this.f334774g;
        if (zA && !this.f334772e) {
            x5Var.e(context2, finderObject, al2Var, true);
            return;
        }
        zb5.k0 k0Var = (zb5.k0) bv4.n0.c(zb5.k0.class);
        rq0 rq0VarB = g32.i4.f235504a.b(3976, al2Var);
        String strE = np2.c.e(context2);
        v61 v61Var = this.f334775h;
        jp1 jp1Var = (jp1) v61Var.getCustom(3);
        long j17 = jp1Var != null ? jp1Var.getLong(0) : -1L;
        long id6 = finderObject.getId();
        String objectNonceId = finderObject.getObjectNonceId();
        if (objectNonceId == null) {
            objectNonceId = "";
        }
        yc2.t3 t3Var = yc2.t3.f434550e;
        if (al2Var == null) {
            al2Var = new al2();
        }
        StringBuilder sb6 = new StringBuilder();
        jp1 jp1Var2 = (jp1) v61Var.getCustom(3);
        sb6.append(jp1Var2 != null ? jp1Var2.getLong(0) : -1L);
        sb6.append('_');
        sb6.append(System.currentTimeMillis());
        String string = sb6.toString();
        Context context3 = this.f334771d;
        boolean z16 = this.f334772e;
        FinderObject finderObject2 = this.f334773f;
        al2 al2Var2 = this.f334774g;
        v61 v61Var2 = this.f334775h;
        o5 o5Var = new o5(context3, z16, finderObject2, al2Var2, v61Var2);
        nc ncVar = nc.f334681a;
        ei0.v0 v0Var = nc.f334685c;
        String str = v0Var != null ? v0Var.Y : null;
        if (z16) {
            md2.k4 k4Var = md2.k4.f304092a;
            jp1 jp1Var3 = (jp1) v61Var2.getCustom(3);
            if (jp1Var3 != null) {
                context = context2;
                j16 = jp1Var3.getLong(0);
            } else {
                context = context2;
                j16 = -1;
            }
            a02VarU = k4Var.U(context3, j16, "Finder.FinderLiveFeedFlowReporter");
        } else {
            context = context2;
            a02VarU = null;
        }
        kotlin.jvm.internal.o.d(k0Var);
        ma5.g gVarJ = zb5.k0.y3(k0Var, rq0VarB, strE, this.f334776i, j17, id6, objectNonceId, 9, this.f334772e, 4, null, 2, al2Var, string, o5Var, str, null, a02VarU, true, null, null, 0L, null, 2884096, null).j();
        Context context4 = context;
        MMActivity mMActivity = context4 instanceof MMActivity ? (MMActivity) context4 : null;
        if (mMActivity != null) {
            gVarJ.m(mMActivity);
        }
    }
}
