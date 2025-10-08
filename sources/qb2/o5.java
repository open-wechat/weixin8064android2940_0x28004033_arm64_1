package qb2;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.al2;
import wq4.g21;
import wq4.jp1;
import wq4.v61;

/* loaded from: classes3.dex */
public final class o5 implements zb5.j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f334730a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f334731b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FinderObject f334732c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ al2 f334733d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v61 f334734e;

    public o5(Context context, boolean z16, FinderObject finderObject, al2 al2Var, v61 v61Var) {
        this.f334730a = context;
        this.f334731b = z16;
        this.f334732c = finderObject;
        this.f334733d = al2Var;
        this.f334734e = v61Var;
    }

    @Override // zb5.j0
    public void a(int i16, int i17, String str, g21 resp, int i18, String str2) {
        jp1 jp1Var;
        kotlin.jvm.internal.o.g(resp, "resp");
        x5 x5Var = x5.f335102a;
        Context context = this.f334730a;
        boolean zA = x5Var.a(context);
        al2 al2Var = this.f334733d;
        FinderObject finderObject = this.f334732c;
        boolean z16 = this.f334731b;
        if (zA && !z16) {
            x5Var.e(context, finderObject, al2Var, true);
            return;
        }
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", "live msg errCode = " + i17, null);
        }
        com.tencent.mm.protobuf.g byteString = resp.getByteString(4);
        byte[] bArrG = byteString != null ? byteString.g() : x5.f335110i;
        StringBuilder sb6 = new StringBuilder("getLiveMsg return Cookie = ");
        byte[] bArr = bArrG == null ? new byte[0] : bArrG;
        sb6.append(new com.tencent.mm.protobuf.g(bArr, 0, bArr.length).i());
        sb6.append(", resp.liveCloseFlag = ");
        sb6.append(resp.getInteger(7));
        sb6.append(", errCode = ");
        sb6.append(i17);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", sb6.toString(), null);
        long j16 = x5.f335107f;
        jp1 jp1Var2 = (jp1) resp.getCustom(3);
        if (j16 == (jp1Var2 != null ? jp1Var2.getLong(0) : -1L)) {
            long j17 = x5.f335111j;
            jp1 jp1Var3 = (jp1) resp.getCustom(3);
            if (j17 == (jp1Var3 != null ? jp1Var3.getLong(0) : -1L) && !z16) {
                v61 v61Var = this.f334734e;
                x5.f335109h = v61Var;
                com.tencent.mm.protobuf.g byteString2 = resp.getByteString(4);
                x5.f335110i = byteString2 != null ? byteString2.g() : null;
                if (resp.getInteger(7) > 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", "live is end , return", null);
                    x5Var.e(context, null, null, false);
                    md2.k4 k4Var = md2.k4.f304092a;
                    if (!k4Var.A0() || (jp1Var = (jp1) resp.getCustom(3)) == null) {
                        return;
                    }
                    long j18 = jp1Var.getLong(0);
                    String username = finderObject.getUsername();
                    if (username == null) {
                        username = "";
                    }
                    md2.k4.D2(k4Var, j18, username, 2, 0, 8, null);
                    return;
                }
                if (i17 == -100020) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", "INVALID_COOKIES, but live in on, rejoinLive", null);
                    x5Var.e(context, null, null, false);
                    x5Var.c(context, finderObject, al2Var);
                    return;
                }
                long integer = resp.getInteger(17) * 1000;
                if (integer == 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", "liveMsgDelay == 0, set to 3000", null);
                    integer = 30000;
                }
                x52.c2 c2Var = x52.c2.f420104a;
                if (((Boolean) ((q32.a) ((oh5.n) x52.c2.f420103J).getValue()).p()).booleanValue()) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", "\u7ef4\u4fee\u5382\u5f00\u5173\u5f00\u4e86\uff0c\u56fa\u5b9a\u4f7f\u7528\u4e00\u4e2acookie", null);
                    com.tencent.mm.protobuf.g byteString3 = v61Var.getByteString(1);
                    bArrG = byteString3 != null ? byteString3.g() : null;
                }
                x5Var.b(this.f334730a, this.f334732c, this.f334734e, this.f334733d, integer, this.f334731b, bArrG);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedFlowReporter", "not current liveId or offline\uff0cstop.  offline = " + z16, null);
    }
}
