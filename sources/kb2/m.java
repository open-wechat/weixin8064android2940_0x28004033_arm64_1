package kb2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.ra;
import f12.d1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import org.json.JSONException;
import qb2.nc;
import wq4.le1;
import wq4.tz3;
import zd2.i4;
import zd2.k4;
import zd2.v0;

/* loaded from: classes3.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f288117d;

    /* renamed from: e */
    public final /* synthetic */ s f288118e;

    /* renamed from: f */
    public final /* synthetic */ boolean f288119f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(m82.h hVar, Continuation continuation, s sVar, boolean z16) {
        super(2, continuation);
        this.f288117d = hVar;
        this.f288118e = sVar;
        this.f288119f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f288117d, continuation, this.f288118e, this.f288119f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        m mVar = (m) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        mVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        com.tencent.mm.protobuf.g gVar;
        com.tencent.mm.protobuf.g gVar2;
        com.tencent.mm.protobuf.g gVar3;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        le1 le1Var = (le1) ((m82.i) this.f288117d).f303345b;
        String string = le1Var.getString(3);
        if (string == null) {
            string = "";
        }
        s sVar = this.f288118e;
        sVar.f288135v = string;
        StringBuilder sb6 = new StringBuilder("requestApplyMicIntercom success currentSessionId: ");
        sb6.append(sVar.f288135v);
        sb6.append(" isNeedSdkInfo: ");
        boolean z16 = this.f288119f;
        sb6.append(z16);
        sb6.append(" isShow: ");
        sb6.append(sVar.v1().f297386r);
        m2.j("FinderLiveMicIntercomBo", sb6.toString(), null);
        if (sVar.v1().f297386r) {
            if (z16) {
                k4 k4Var = (k4) sVar.P0(k4.class);
                k kVar = new k(sVar);
                tb2.e eVar = k4Var.f443727d;
                long j16 = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0);
                String string2 = le1Var.getString(3);
                tz3 tz3Var = (tz3) le1Var.getCustom(4);
                String str = tz3Var != null ? tz3Var.f411172e : null;
                tz3 tz3Var2 = (tz3) le1Var.getCustom(4);
                int i16 = tz3Var2 != null ? tz3Var2.f411171d : 0;
                tz3 tz3Var3 = (tz3) le1Var.getCustom(4);
                int i17 = tz3Var3 != null ? tz3Var3.f411174g : 0;
                tz3 tz3Var4 = (tz3) le1Var.getCustom(4);
                int i18 = tz3Var4 != null ? tz3Var4.f411173f : 0;
                tz3 tz3Var5 = (tz3) le1Var.getCustom(4);
                String strI = (tz3Var5 == null || (gVar3 = tz3Var5.f411175h) == null) ? null : gVar3.i();
                tz3 tz3Var6 = (tz3) le1Var.getCustom(4);
                String strI2 = (tz3Var6 == null || (gVar2 = tz3Var6.f411176i) == null) ? null : gVar2.i();
                tz3 tz3Var7 = (tz3) le1Var.getCustom(4);
                long j17 = tz3Var7 != null ? tz3Var7.f411180p : 0L;
                tz3 tz3Var8 = (tz3) le1Var.getCustom(4);
                byte[] bArr = (tz3Var8 == null || (gVar = tz3Var8.f411177m) == null) ? null : gVar.f181696a;
                String str2 = str;
                xi0.a aVar2 = new xi0.a(j16, string2, str2, i16, i17, i18, strI, strI2, j17, bArr, 1, 0L, null, false, false, 30720, null);
                m2.j("LiveMicIntercomSlice", "startTrtcEnterRoom liveId: " + j16 + " session: " + string2 + " userId: " + str2, null);
                if (x8.D0(((v0) eVar.a(v0.class)).k5(), str2)) {
                    ((d1) ((ra) n0.c(ra.class))).ya(aVar2);
                    vh0.i iVar = ((zd2.x0) eVar.a(zd2.x0.class)).f444319s;
                    if (iVar != null) {
                        bv4.m mVarC = n0.c(ra.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        ra.A4((ra) mVarC, null, iVar, new i4(k4Var, aVar2, kVar), 1, null);
                    }
                    bv4.m mVarC2 = n0.c(ra.class);
                    kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                    ra.Eg((ra) mVarC2, 0L, 1, null);
                }
            } else {
                sVar.v1().a().postValue(Boolean.TRUE);
                s.t1(sVar);
                ei0.v0 v0Var = nc.f334685c;
                if (v0Var != null) {
                    v0Var.R().enableMixExternalAudioFrame(false, true);
                }
                ei0.v0 v0Var2 = nc.f334685c;
                if (v0Var2 != null) {
                    v0Var2.Z(false);
                }
                ei0.v0 v0Var3 = nc.f334685c;
                if (v0Var3 != null) {
                    v0Var3.x0(true);
                }
            }
        } else {
            m2.e("FinderLiveMicIntercomBo", "cur window is close: " + sVar.v1().f297386r, null);
            sVar.x1();
        }
        return f0.f319900a;
    }
}
