package j52;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.ku;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.kc;
import wq4.a21;
import wq4.ay1;
import wq4.jp1;
import wq4.nf1;
import wq4.p72;
import wq4.qx3;
import wq4.uz1;

/* loaded from: classes.dex */
public final class c3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f276931d;

    /* renamed from: e */
    public final /* synthetic */ qp2.f f276932e;

    /* renamed from: f */
    public final /* synthetic */ s3 f276933f;

    /* renamed from: g */
    public final /* synthetic */ Context f276934g;

    /* renamed from: h */
    public final /* synthetic */ long f276935h;

    /* renamed from: i */
    public final /* synthetic */ long f276936i;

    /* renamed from: m */
    public final /* synthetic */ di5.l f276937m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(m82.h hVar, Continuation continuation, qp2.f fVar, s3 s3Var, Context context, long j16, long j17, di5.l lVar) {
        super(2, continuation);
        this.f276931d = hVar;
        this.f276932e = fVar;
        this.f276933f = s3Var;
        this.f276934g = context;
        this.f276935h = j16;
        this.f276936i = j17;
        this.f276937m = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c3(this.f276931d, continuation, this.f276932e, this.f276933f, this.f276934g, this.f276935h, this.f276936i, this.f276937m);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c3 c3Var = (c3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        s3 s3Var;
        long j16;
        String string;
        ay1 ay1Var;
        uz1 uz1Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        a21 a21Var = (a21) ((m82.i) this.f276931d).f303345b;
        this.f276932e.b();
        if (((jp1) a21Var.getCustom(1)) != null) {
            s3 s3Var2 = this.f276933f;
            s3Var2.getClass();
            int iE = kc.e();
            jp1 jp1Var = (jp1) a21Var.getCustom(1);
            int integer = jp1Var != null ? jp1Var.getInteger(6) : 0;
            if (integer == 0) {
                integer = iE;
            }
            jp1 jp1Var2 = (jp1) a21Var.getCustom(1);
            int integer2 = jp1Var2 != null ? jp1Var2.getInteger(4) : 0;
            if (integer2 != 0) {
                iE = integer2;
            }
            int i16 = integer - iE;
            jp1 jp1Var3 = (jp1) a21Var.getCustom(1);
            int integer3 = jp1Var3 != null ? jp1Var3.getInteger(1) : 0;
            jp1 jp1Var4 = (jp1) a21Var.getCustom(1);
            long j17 = jp1Var4 != null ? jp1Var4.getLong(19) : 0L;
            int integer4 = a21Var.getInteger(2);
            long jI0 = md2.k4.f304092a.I0((jp1) a21Var.getCustom(1));
            jp1 jp1Var5 = (jp1) a21Var.getCustom(1);
            int integer5 = jp1Var5 != null ? jp1Var5.getInteger(36) : 0;
            jp1 jp1Var6 = (jp1) a21Var.getCustom(1);
            int integer6 = jp1Var6 != null ? jp1Var6.getInteger(35) : 0;
            jp1 jp1Var7 = (jp1) a21Var.getCustom(1);
            long j18 = jp1Var7 != null ? jp1Var7.getLong(51) : 0L;
            int integer7 = a21Var.getInteger(5);
            jp1 jp1Var8 = (jp1) a21Var.getCustom(1);
            long j19 = jp1Var8 != null ? jp1Var8.getLong(63) : 0L;
            jp1 jp1Var9 = (jp1) a21Var.getCustom(1);
            long j26 = jp1Var9 != null ? jp1Var9.getLong(64) : 0L;
            jp1 jp1Var10 = (jp1) a21Var.getCustom(1);
            if (jp1Var10 != null) {
                s3Var = s3Var2;
                j16 = jp1Var10.getLong(32);
            } else {
                s3Var = s3Var2;
                j16 = 0;
            }
            boolean z16 = ah0.v.z(j16, 16L);
            jp1 jp1Var11 = (jp1) a21Var.getCustom(1);
            long j27 = jp1Var11 != null ? jp1Var11.getLong(66) : 0L;
            jp1 jp1Var12 = (jp1) a21Var.getCustom(1);
            long j28 = jp1Var12 != null ? jp1Var12.getLong(65) : 0L;
            LinkedList list = a21Var.getList(7);
            FinderJumpInfo finderJumpInfo = (FinderJumpInfo) a21Var.getCustom(12);
            int integer8 = a21Var.getInteger(14);
            jp1 jp1Var13 = (jp1) a21Var.getCustom(1);
            int integer9 = (jp1Var13 == null || (uz1Var = (uz1) jp1Var13.getCustom(44)) == null) ? 0 : uz1Var.getInteger(3);
            FinderJumpInfo finderJumpInfo2 = (FinderJumpInfo) a21Var.getCustom(16);
            jp1 jp1Var14 = (jp1) a21Var.getCustom(1);
            nf1 nf1Var = (nf1) a21Var.getCustom(36);
            kotlin.jvm.internal.o.d(list);
            s3 s3Var3 = s3Var;
            xd2.b bVar = new xd2.b(i16, integer3, j17, integer4, jI0, integer6, integer5, j18, integer7, j19, j26, z16, j27, j28, list, integer8, finderJumpInfo, integer9, finderJumpInfo2, jp1Var14, nf1Var, a21Var, null, 4194304, null);
            qx3 qx3Var = (qx3) a21Var.getCustom(9);
            String string2 = qx3Var != null ? qx3Var.getString(0) : null;
            if (string2 == null) {
                string2 = "";
            }
            qx3 qx3Var2 = (qx3) a21Var.getCustom(9);
            boolean z17 = true;
            String string3 = qx3Var2 != null ? qx3Var2.getString(1) : null;
            if (string3 == null) {
                string3 = "";
            }
            String strConcat = string2.concat(string3);
            Context context = this.f276934g;
            long j29 = this.f276935h;
            long j36 = this.f276936i;
            di5.l lVar = this.f276937m;
            s3Var3.getClass();
            com.tencent.mm.feature.finder.live.v4 v4Var = (com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class);
            jp1 jp1Var15 = bVar.f422629t;
            boolean zFa = v4Var.Fa(jp1Var15 != null ? jp1Var15.getInteger(37) : 0);
            int i17 = xb5.g.f422276a;
            jp1 jp1Var16 = bVar.f422629t;
            int integer10 = (jp1Var16 == null || (ay1Var = (ay1) jp1Var16.getCustom(28)) == null) ? 0 : ay1Var.getInteger(0);
            boolean z18 = integer10 == 2 || integer10 == 8 || integer10 == 16;
            jp1 jp1Var17 = bVar.f422629t;
            boolean z19 = ((jp1Var17 != null ? jp1Var17.getInteger(37) : 0) & 1048576) > 0;
            boolean z26 = z18 || !zFa;
            if (!z26) {
                nf1 nf1Var2 = bVar.f422630u;
                if ((nf1Var2 != null ? nf1Var2.getInteger(0) : 0) != 0) {
                    if ((nf1Var2 != null ? nf1Var2.getInteger(1) : 0) != 0) {
                        z17 = false;
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "showGenReplayPanel cantShowDanmuEntrance: " + z26 + "\uff0ccantShowHighLightLayout: " + z17, null);
            ku kuVar = new ku(context, us4.m.b(s3Var3.getActivity()), false, null, 12, null);
            kuVar.f112357m = z26;
            kuVar.f112356i = z17;
            a21 a21Var2 = bVar.f422631v;
            if (a21Var2 == null || (string = a21Var2.getString(34)) == null) {
                p72 p72Var = bVar.f422632w;
                string = p72Var != null ? p72Var.getString(12) : null;
            }
            kuVar.f112358n = string != null ? string : "";
            s3Var3.f277222h = kuVar;
            kuVar.f112359o = new n3(s3Var3, context, j29, j36, bVar, lVar);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "replayGenWidget show", null);
            String string4 = z19 ? s3Var3.getContext().getResources().getString(R.string.d3q) : z18 ? s3Var3.getContext().getResources().getString(R.string.d3p) : s3Var3.getContext().getResources().getString(R.string.d3o);
            kotlin.jvm.internal.o.d(string4);
            ku kuVar2 = s3Var3.f277222h;
            if (kuVar2 != null) {
                kuVar2.x(strConcat, string4);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLivePersonalCente", "get live info success, but liveInfo is null", null);
        }
        return oh5.f0.f319900a;
    }
}
