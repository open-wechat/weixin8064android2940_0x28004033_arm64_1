package fe2;

import android.os.Bundle;
import android.os.SystemClock;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveCdnUserEnterLiveTimeCostStruct;
import com.tencent.mm.plugin.finder.live.plugin.h90;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;
import nt0.kc;
import org.json.JSONException;
import wq4.jp1;
import wq4.xz3;

/* loaded from: classes3.dex */
public final class e0 implements sh0.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l5 f228073a;

    public e0(l5 l5Var) {
        this.f228073a = l5Var;
    }

    @Override // sh0.i
    public void callback(int i16, Bundle bundle) throws JSONException {
        ni0.s sVarV1;
        Object[] objArr;
        oh5.f0 f0Var;
        xh0.w wVar;
        zd2.x0 x0Var;
        jp1 jp1Var;
        long j16;
        zd2.x0 x0Var2;
        jp1 jp1Var2;
        zd2.v0 v0Var;
        zd2.x0 x0Var3;
        jp1 jp1Var3;
        fk2.j1 j1Var;
        ni0.s sVarC;
        xh0.w wVar2;
        zd2.x0 x0Var4;
        jp1 jp1Var4;
        l5 l5Var = this.f228073a;
        boolean z16 = l5Var.f228189o1;
        String str = l5Var.f228160f;
        if (z16 && i16 != 2033) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "firstFrameCallback: isPrepareLive callback, eventCode=" + i16, null);
            if (i16 != 2003 || (sVarC = l5Var.C()) == null || (wVar2 = sVarC.G1.f356126a) == null) {
                return;
            }
            ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
            String str2 = ex1.a.f224471n;
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            td2.c cVar = l5Var.f389183c;
            String strValueOf = String.valueOf(p0Var.ma((cVar == null || (x0Var4 = (zd2.x0) cVar.business(zd2.x0.class)) == null || (jp1Var4 = x0Var4.f444317q) == null) ? 0L : jp1Var4.getLong(0)));
            kotlin.jvm.internal.o.d(str2);
            ((xh0.t) wVar2).e(str2, strValueOf + "_isPrepare", l5Var.f228195q1 > 0 ? SystemClock.elapsedRealtime() - l5Var.f228195q1 : 0L);
            l5Var.f228195q1 = 0L;
            return;
        }
        if (i16 == 2001) {
            fk2.j1 j1Var2 = fk2.k1.f230397d;
            if (j1Var2 == null) {
                return;
            }
            j1Var2.f230376d = SystemClock.elapsedRealtime();
            return;
        }
        if (i16 == 2008) {
            fk2.j1 j1Var3 = fk2.k1.f230397d;
            if (j1Var3 == null) {
                return;
            }
            j1Var3.f230377e = SystemClock.elapsedRealtime();
            return;
        }
        if (i16 == 2033) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "firstFrameCallback: PLAY_EVT_RENDER_FIRST_FRAME_ON_VIEW, isPrepareLive=" + l5Var.f228189o1, null);
            if (l5Var.f228189o1) {
                h90 h90Var = l5Var.f228163g;
                if (h90Var != null && (sVarV1 = h90Var.v1()) != null) {
                    sVarV1.G1.g(true);
                }
                l5Var.f228192p1 = true;
            }
            l5Var.f228189o1 = false;
            l5Var.f228195q1 = 0L;
            return;
        }
        if (i16 != 2003) {
            if (i16 == 2004 && (j1Var = fk2.k1.f230397d) != null) {
                j1Var.f230378f = SystemClock.elapsedRealtime();
                return;
            }
            return;
        }
        yc2.p0 p0Var2 = (yc2.p0) bv4.n0.c(yc2.p0.class);
        long j17 = ((zd2.x0) l5Var.c(zd2.x0.class)).f444317q.getLong(0);
        p0Var2.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "#markFirstFrameAvailable " + j17, null);
        FinderLiveCdnUserEnterLiveTimeCostStruct finderLiveCdnUserEnterLiveTimeCostStructGa = p0Var2.ga(j17);
        finderLiveCdnUserEnterLiveTimeCostStructGa.f54262e = j17;
        if (finderLiveCdnUserEnterLiveTimeCostStructGa.f54266i == 0) {
            finderLiveCdnUserEnterLiveTimeCostStructGa.f54266i = kc.c();
        }
        fk2.f5.f230325a.a();
        FinderObject finderObject = ((zd2.v0) l5Var.f389186a.a(zd2.v0.class)).f444180m;
        String nickname = finderObject != null ? finderObject.getNickname() : null;
        vh0.i iVar = ((zd2.x0) l5Var.c(zd2.x0.class)).f444319s;
        vh0.g gVar = iVar != null ? iVar.f381704b : null;
        if (gVar != null) {
            gVar.f381696p = nickname == null ? "" : nickname;
        }
        fk2.k1 k1Var = fk2.k1.f230394a;
        vh0.i iVar2 = ((zd2.x0) l5Var.c(zd2.x0.class)).f444319s;
        k1Var.d(iVar2 != null ? iVar2.f381704b : null, null);
        com.tencent.mm.sdk.platformtools.m2.j(str, "TXLivePlayer:receive first frame", null);
        yc2.y4 y4Var = yc2.y4.f434721a;
        long j18 = ((zd2.x0) l5Var.c(zd2.x0.class)).f444317q.getLong(0);
        if (nickname == null) {
            nickname = "";
        }
        y4Var.b(j18, nickname, 1);
        td2.c cVar2 = l5Var.f389183c;
        if (cVar2 != null) {
            aj0.c.e(cVar2, aj0.b.W3, null, 2, null);
        }
        h hVar = h.f228097a;
        ni0.s sVarC2 = l5Var.C();
        if (sVarC2 == null || (wVar = sVarC2.G1.f356126a) == null) {
            objArr = null;
            f0Var = null;
        } else {
            ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
            String str3 = ex1.a.f224471n;
            yc2.p0 p0Var3 = (yc2.p0) bv4.n0.c(yc2.p0.class);
            td2.c cVar3 = l5Var.f389183c;
            String strValueOf2 = String.valueOf(p0Var3.ma((cVar3 == null || (x0Var3 = (zd2.x0) cVar3.business(zd2.x0.class)) == null || (jp1Var3 = x0Var3.f444317q) == null) ? 0L : jp1Var3.getLong(0)));
            yc2.m1 m1Var = yc2.m1.f434097d;
            if (kotlin.jvm.internal.o.b(str3, "temp_2")) {
                td2.c cVar4 = l5Var.f389183c;
                if (cVar4 == null || (v0Var = (zd2.v0) cVar4.business(zd2.v0.class)) == null) {
                    j16 = 0;
                } else {
                    long j19 = v0Var.f444166i6;
                    v0Var.f444166i6 = 0L;
                    j16 = j19;
                }
                LinkedList linkedList = new LinkedList();
                xz3 xz3Var = new xz3();
                xz3Var.set(0, "ScrollLive");
                xz3Var.set(1, Long.valueOf(j16));
                linkedList.add(xz3Var);
                long jElapsedRealtime = j16 > 0 ? SystemClock.elapsedRealtime() - j16 : 0L;
                xh0.t tVar = (xh0.t) wVar;
                xh0.f0 f0VarI = tVar.i();
                com.tencent.mm.sdk.platformtools.m2.j(str, "firstFrameReport scroll to live:" + jElapsedRealtime + ',' + f0VarI, null);
                kotlin.jvm.internal.o.d(str3);
                tVar.p(str3, strValueOf2, ((h62.z) l5Var.c(h62.z.class)).f259326g, ((h62.z) l5Var.c(h62.z.class)).f259327h);
                tVar.e(str3, strValueOf2, jElapsedRealtime);
                md2.j4 j4Var = md2.j4.f304079a;
                td2.c cVar5 = l5Var.f389183c;
                j4Var.K(str3, (cVar5 == null || (x0Var2 = (zd2.x0) cVar5.business(zd2.x0.class)) == null || (jp1Var2 = x0Var2.f444317q) == null) ? 0L : jp1Var2.getLong(0), strValueOf2, jElapsedRealtime, linkedList, f0VarI, (64 & 64) != 0 ? "" : null);
                objArr = null;
            } else {
                LinkedList linkedListF5 = ((zd2.v0) l5Var.c(zd2.v0.class)).f5();
                xh0.t tVar2 = (xh0.t) wVar;
                xh0.f0 f0VarI2 = tVar2.i();
                md2.j4 j4Var2 = md2.j4.f304079a;
                long jE = j4Var2.e(linkedListF5, f0VarI2);
                kotlin.jvm.internal.o.d(str3);
                tVar2.p(str3, strValueOf2, ((h62.z) l5Var.c(h62.z.class)).f259326g, ((h62.z) l5Var.c(h62.z.class)).f259327h);
                tVar2.e(str3, strValueOf2, jE);
                td2.c cVar6 = l5Var.f389183c;
                j4Var2.K(str3, (cVar6 == null || (x0Var = (zd2.x0) cVar6.business(zd2.x0.class)) == null || (jp1Var = x0Var.f444317q) == null) ? 0L : jp1Var.getLong(0), strValueOf2, jE, linkedListF5, f0VarI2, (64 & 64) != 0 ? "" : null);
                objArr = null;
                com.tencent.mm.sdk.platformtools.m2.j(str, "firstFrameReport businessFirstFrame:" + jE + ',' + f0VarI2, null);
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "firstFrameReport but player is null!", objArr);
        }
    }
}
