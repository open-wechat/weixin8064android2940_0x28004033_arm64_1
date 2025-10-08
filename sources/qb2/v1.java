package qb2;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.finder.live.plugin.sn;
import com.tencent.mm.plugin.finder.live.plugin.tn;
import java.lang.ref.WeakReference;
import wq4.s02;

/* loaded from: classes3.dex */
public final class v1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e4 f335009a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f335010b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ tn f335011c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rb2.v1 f335012d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f335013e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeakReference f335014f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f335015g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f335016h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g f335017i;

    public v1(e4 e4Var, int i16, tn tnVar, rb2.v1 v1Var, String str, WeakReference weakReference, String str2, int i17, g gVar) {
        this.f335009a = e4Var;
        this.f335010b = i16;
        this.f335011c = tnVar;
        this.f335012d = v1Var;
        this.f335013e = str;
        this.f335014f = weakReference;
        this.f335015g = str2;
        this.f335016h = i17;
        this.f335017i = gVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String str;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        String str2 = fVar.f66522c;
        s02 s02Var = (s02) fVar.f66523d;
        e4 e4Var = this.f335009a;
        String str3 = e4Var.f334293d;
        StringBuilder sb6 = new StringBuilder("doPostGift errType:");
        sb6.append(i16);
        sb6.append(", errCode:");
        sb6.append(i17);
        sb6.append(", errMsg:");
        sb6.append(str2);
        sb6.append(", bill_no:");
        sb6.append(s02Var != null ? s02Var.getString(1) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str3, sb6.toString(), null);
        com.tencent.mm.plugin.finder.assist.d9.f96622a.d(this.f335010b);
        if (i17 == 0 || i17 == -200042) {
            Context context = (Context) this.f335014f.get();
            if (context != null) {
                com.tencent.mm.protobuf.g byteString = s02Var.getByteString(2);
                byte[] bArrG = byteString != null ? byteString.g() : null;
                e4 e4Var2 = this.f335009a;
                tn tnVar = this.f335011c;
                String str4 = this.f335015g;
                int i18 = this.f335016h;
                g gVar = this.f335017i;
                rb2.v1 v1Var = this.f335012d;
                r1 r1Var = new r1(e4Var2, tnVar, str4, i18, gVar, v1Var);
                t1 t1Var = new t1(e4Var2, tnVar, str4, i18, gVar, v1Var);
                u1 u1Var = new u1(e4Var2, tnVar, str4, i18, gVar, v1Var);
                com.tencent.mm.sdk.platformtools.m2.j(e4Var.f334293d, "[WeCoin] sessionID:" + this.f335013e + " consumeGift:" + bArrG, null);
                ge4.l lVar = new ge4.l(1, (FragmentActivity) context, r1Var, t1Var, u1Var);
                if (bArrG == null) {
                    bArrG = new byte[0];
                }
                lVar.f237859g = bArrG;
                ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).getClass();
                new cf4.u(lVar).f();
            }
        } else {
            tn tnVar2 = this.f335011c;
            if (tnVar2 != null) {
                str = str2;
                tn.b(tnVar2, false, i17, sn.f108303e, null, null, 0, null, str2, this.f335012d, 16, null);
            } else {
                str = str2;
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(22129, 1, this.f335013e, "", 1, 3, Integer.valueOf(i17), str);
            g0Var.z(com.tencent.mm.plugin.finder.assist.d9.f96629h, 80L);
        }
        return oh5.f0.f319900a;
    }
}
