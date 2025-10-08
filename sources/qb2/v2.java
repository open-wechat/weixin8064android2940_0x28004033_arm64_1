package qb2;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import wq4.a21;
import wq4.jp1;
import wq4.nf1;
import wq4.uz1;

/* loaded from: classes.dex */
public final class v2 implements s00.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e4 f335018a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f335019b;

    public v2(e4 e4Var, Continuation continuation) {
        this.f335018a = e4Var;
        this.f335019b = continuation;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) {
        uz1 uz1Var;
        e4 e4Var = this.f335018a;
        String str = e4Var.f334293d;
        StringBuilder sb6 = new StringBuilder("getLiveInfo,liveData.business(LiveCommonSlice::class.java).liveId:");
        int integer = 0;
        sb6.append(((zd2.x0) e4Var.l(zd2.x0.class)).f444317q.getLong(0));
        sb6.append(",respLiveId:");
        sb6.append(j16);
        sb6.append(",liveStatus:");
        sb6.append(i16);
        sb6.append(",resp:");
        sb6.append(obj);
        xd2.b bVar = null;
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        boolean z16 = j16 == ((zd2.x0) e4Var.l(zd2.x0.class)).f444317q.getLong(0) && (obj instanceof a21);
        if (z16) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLiveInfoResp");
            a21 a21Var = (a21) obj;
            e4Var.getClass();
            int iE = nt0.kc.e();
            jp1 jp1Var = (jp1) a21Var.getCustom(1);
            int integer2 = jp1Var != null ? jp1Var.getInteger(6) : 0;
            if (integer2 == 0) {
                integer2 = iE;
            }
            jp1 jp1Var2 = (jp1) a21Var.getCustom(1);
            int integer3 = jp1Var2 != null ? jp1Var2.getInteger(4) : 0;
            if (integer3 != 0) {
                iE = integer3;
            }
            int i17 = integer2 - iE;
            jp1 jp1Var3 = (jp1) a21Var.getCustom(1);
            int integer4 = jp1Var3 != null ? jp1Var3.getInteger(1) : 0;
            jp1 jp1Var4 = (jp1) a21Var.getCustom(1);
            long j17 = jp1Var4 != null ? jp1Var4.getLong(19) : 0L;
            int integer5 = a21Var.getInteger(2);
            long jI0 = md2.k4.f304092a.I0((jp1) a21Var.getCustom(1));
            jp1 jp1Var5 = (jp1) a21Var.getCustom(1);
            int integer6 = jp1Var5 != null ? jp1Var5.getInteger(36) : 0;
            jp1 jp1Var6 = (jp1) a21Var.getCustom(1);
            int integer7 = jp1Var6 != null ? jp1Var6.getInteger(35) : 0;
            jp1 jp1Var7 = (jp1) a21Var.getCustom(1);
            long j18 = jp1Var7 != null ? jp1Var7.getLong(51) : 0L;
            int integer8 = a21Var.getInteger(5);
            jp1 jp1Var8 = (jp1) a21Var.getCustom(1);
            long j19 = jp1Var8 != null ? jp1Var8.getLong(63) : 0L;
            jp1 jp1Var9 = (jp1) a21Var.getCustom(1);
            long j26 = jp1Var9 != null ? jp1Var9.getLong(64) : 0L;
            jp1 jp1Var10 = (jp1) a21Var.getCustom(1);
            boolean z17 = ah0.v.z(jp1Var10 != null ? jp1Var10.getLong(32) : 0L, 16L);
            jp1 jp1Var11 = (jp1) a21Var.getCustom(1);
            long j27 = jp1Var11 != null ? jp1Var11.getLong(66) : 0L;
            jp1 jp1Var12 = (jp1) a21Var.getCustom(1);
            long j28 = jp1Var12 != null ? jp1Var12.getLong(65) : 0L;
            LinkedList list = a21Var.getList(7);
            FinderJumpInfo finderJumpInfo = (FinderJumpInfo) a21Var.getCustom(12);
            int integer9 = a21Var.getInteger(14);
            jp1 jp1Var13 = (jp1) a21Var.getCustom(1);
            if (jp1Var13 != null && (uz1Var = (uz1) jp1Var13.getCustom(44)) != null) {
                integer = uz1Var.getInteger(3);
            }
            FinderJumpInfo finderJumpInfo2 = (FinderJumpInfo) a21Var.getCustom(16);
            jp1 jp1Var14 = (jp1) a21Var.getCustom(1);
            nf1 nf1Var = (nf1) a21Var.getCustom(36);
            kotlin.jvm.internal.o.d(list);
            bVar = new xd2.b(i17, integer4, j17, integer5, jI0, integer7, integer6, j18, integer8, j19, j26, z17, j27, j28, list, integer9, finderJumpInfo, integer, finderJumpInfo2, jp1Var14, nf1Var, a21Var, null, 4194304, null);
        }
        Result.Companion companion = Result.INSTANCE;
        this.f335019b.resumeWith(Result.m311constructorimpl(new m0(z16, 0, 0, "", bVar)));
    }
}
