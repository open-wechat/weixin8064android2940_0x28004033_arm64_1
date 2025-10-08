package f12;

import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.trtc.TRTCCloudDef;
import dz0.ra;
import dz0.w6;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.qa;
import qb2.ja;
import qb2.ka;
import qb2.nc;
import qb2.q8;
import wq4.lk2;
import wq4.rz3;
import wq4.uz3;
import zd2.d4;

@cv4.b
/* loaded from: classes3.dex */
public final class d1 extends bv4.w implements ra {
    public void Ba(long j16, String str) {
        nc ncVar = nc.f334681a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "startBattleEndDelayTimer delay:" + j16 + " battleId:" + str, null);
        x3.l(nc.S);
        ja jaVar = new ja(str);
        nc.S = jaVar;
        x3.i(jaVar, j16);
    }

    public void Ca(long j16, String str) {
        nc ncVar = nc.f334681a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "startBattleStartDelayTimer delay:" + j16 + " battleId:" + str, null);
        if (str != null) {
            x3.l(nc.T);
            ka kaVar = new ka(str);
            nc.T = kaVar;
            x3.i(kaVar, j16);
        }
    }

    public void aa(tb2.e liveData, int i16) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        nc ncVar = nc.f334681a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "checkAcceptMicType micType:" + i16, null);
        ((d4) liveData.a(d4.class)).C = i16 != 1 ? i16 != 2 ? 0 : 4 : 3;
    }

    public void da(String path, long j16, JSONObject json) throws JSONException {
        String str;
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(json, "json");
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((w6) ((f5) bv4.n0.c(f5.class))).ke().I0(path);
        if (raVarI0 != null) {
            com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) xc2.e.f422337a.g(path).getValue();
            boolean z16 = false;
            if (aVar != null && aVar.f99557a) {
                z16 = true;
            }
            if (z16) {
                lk2 lk2Var = raVarI0.field_ctrInfo;
                if (lk2Var == null || (str = lk2Var.f404138h) == null) {
                    str = "";
                }
                json.put("reddot_id", str);
                bv4.m mVarC = bv4.n0.c(qa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                qa.wf((qa) mVarC, j16, json.toString(), null, 4, null);
            }
        }
    }

    public void fa(int i16, long j16, long j17) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicWatcher", "onVisitorEnterRoomMicFail errCode: " + i16 + " roomId: " + j16 + " liveId: " + j17, null);
        ah0.z.a(np2.b.f313277b, "mic_visitorEnterRoomFail", false, null, null, false, false, new q8(i16, j16, j17), 60, null);
    }

    public void ga() {
        nc ncVar = nc.f334681a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "removeBattleEndDelayTimer", null);
        x3.l(nc.S);
    }

    public void ma() {
        nc ncVar = nc.f334681a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "removeBattleStartDelayTimer", null);
        x3.l(nc.T);
    }

    public void sa(long j16, JSONObject json) {
        kotlin.jvm.internal.o.g(json, "json");
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.wf((qa) mVarC, j16, json.toString(), null, 4, null);
    }

    public void ya(xi0.a info) {
        Boolean bool;
        kotlin.jvm.internal.o.g(info, "info");
        try {
            zd2.x0 x0Var = (zd2.x0) nc.f334681a.i(zd2.x0.class);
            if (x0Var != null) {
                vh0.i iVar = x0Var.f444319s;
                TRTCCloudDef.TRTCParams tRTCParams = iVar != null ? iVar.f381703a : null;
                String str = info.f423940h;
                if (tRTCParams != null) {
                    tRTCParams.privateMapKey = str;
                }
                ei0.v0 v0Var = nc.f334685c;
                if (v0Var != null) {
                    if (str == null) {
                        str = "";
                    }
                    v0Var.J0(str);
                }
                uz3 uz3Var = new uz3();
                byte[] bArr = info.f423942j;
                if (bArr == null) {
                    uz3Var = null;
                } else {
                    try {
                        uz3Var.parseFrom(bArr);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                    }
                }
                if (uz3Var != null) {
                    rz3 rz3Var = uz3Var.f412116f;
                    String str2 = rz3Var.f409425e;
                    String str3 = rz3Var.f409424d;
                    String str4 = rz3Var.Q;
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "streamId:" + str2 + ", recordId:" + str3 + ", pushArg:" + str4, null);
                    if (x8.K0(str2) && x8.K0(str3) && x8.K0(str4)) {
                        return;
                    }
                    lf0.d dVar = new lf0.d();
                    zd2.v0 v0Var2 = (zd2.v0) nc.f334681a.i(zd2.v0.class);
                    boolean zBooleanValue = (v0Var2 == null || (bool = v0Var2.f444133d2) == null) ? false : bool.booleanValue();
                    if (!x8.K0(str2) && !zBooleanValue) {
                        dVar.e("userdefine_streamid_main", str2);
                    }
                    if (!x8.K0(str3)) {
                        dVar.e("userdefine_record_id", str3);
                    }
                    if (!x8.K0(str4)) {
                        dVar.e("userdefine_push_args", str4);
                    }
                    lf0.g gVar = new lf0.g();
                    gVar.s("Str_uc_params", dVar);
                    vh0.i iVar2 = x0Var.f444319s;
                    TRTCCloudDef.TRTCParams tRTCParams2 = iVar2 != null ? iVar2.f381703a : null;
                    if (tRTCParams2 == null) {
                        return;
                    }
                    tRTCParams2.businessInfo = gVar.toString();
                }
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveService", "setupSdkParam fail:" + e17.getMessage(), null);
        }
    }
}
