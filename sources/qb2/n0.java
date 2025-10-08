package qb2;

import com.tencent.trtc.TRTCCloudDef;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.b12;
import wq4.jp1;
import wq4.ps;
import wq4.qz3;
import wq4.rz3;
import wq4.tz3;
import wq4.uz3;
import wq4.vz3;
import x52.nl;

/* loaded from: classes3.dex */
public final class n0 {
    public n0(kotlin.jvm.internal.i iVar) {
    }

    public final uz3 a(String name, tz3 liveSdkInfo, jp1 liveInfo, TRTCCloudDef.TRTCParams trtcParams, vh0.g liveRoomInfo, int i16, tb2.e liveData) {
        int i17;
        TRTCCloudDef.TRTCParams tRTCParams;
        String str;
        boolean z16;
        String str2;
        int i18;
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(liveSdkInfo, "liveSdkInfo");
        kotlin.jvm.internal.o.g(liveInfo, "liveInfo");
        kotlin.jvm.internal.o.g(trtcParams, "trtcParams");
        kotlin.jvm.internal.o.g(liveRoomInfo, "liveRoomInfo");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        trtcParams.roomId = liveSdkInfo.f411173f;
        trtcParams.sdkAppId = liveSdkInfo.f411171d;
        trtcParams.privateMapKey = yy0.j1.b(liveSdkInfo.f411176i);
        trtcParams.userId = liveSdkInfo.f411172e;
        trtcParams.userSig = yy0.j1.b(liveSdkInfo.f411175h);
        trtcParams.role = (i16 == 1 || i16 != 2) ? 20 : 21;
        liveRoomInfo.f381681a = name;
        liveRoomInfo.f381682b = liveInfo.getLong(0);
        HashMap map = liveRoomInfo.f381691k;
        String live_cdn_url = liveSdkInfo.f411182r;
        kotlin.jvm.internal.o.f(live_cdn_url, "live_cdn_url");
        String str3 = "";
        map.put(0, new vh0.r(live_cdn_url, 0, "", ""));
        liveRoomInfo.f381684d = liveSdkInfo.f411178n;
        com.tencent.mm.protobuf.f from = new uz3().parseFrom(liveSdkInfo.f411177m.f181696a);
        kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.LiveSdkParams");
        uz3 uz3Var = (uz3) from;
        md2.k4 k4Var = md2.k4.f304092a;
        if (k4Var.X1(liveData) || k4Var.D1(liveData)) {
            b12 b12Var = (b12) liveInfo.getCustom(9);
            liveRoomInfo.f381683c = b12Var != null ? b12Var.getInteger(0) : 0;
        } else {
            liveRoomInfo.f381683c = uz3Var.f412116f.f409426f;
        }
        int iIntValue = ((Number) ((o32.g) ((oh5.n) nl.B1).getValue()).p()).intValue();
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a() && iIntValue != -1 && i16 != 1) {
            liveRoomInfo.f381683c = iIntValue;
        }
        rz3 rz3Var = uz3Var.f412116f;
        liveRoomInfo.f381685e = rz3Var.f409428h;
        liveRoomInfo.f381686f = rz3Var.f409429i;
        liveRoomInfo.f381694n = rz3Var.f409447v;
        vz3 vz3Var = uz3Var.f412114d;
        qz3 qz3Var = uz3Var.f412115e;
        gi0.c cVar = gi0.b.f247236a;
        String str5 = "MicroMsg.FinderLiveAssistant";
        if (vz3Var != null) {
            boolean z17 = (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_live_hevc_enc_enable_switch, 0) == 1) && vz3Var.f412993r > 0;
            md2.j4 j4Var = md2.j4.f304079a;
            boolean zBooleanValue = ((Boolean) ((oh5.n) md2.j4.f304081c).getValue()).booleanValue();
            boolean z18 = z17 && zBooleanValue;
            boolean z19 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_live_force_hevc_mixing, 0) == 1;
            StringBuilder sb6 = new StringBuilder("processLiveSdkParams enableHEVCEncFromSvr:");
            sb6.append(z17);
            sb6.append(", sdkenable:");
            sb6.append(vz3Var.f412993r);
            sb6.append(", enableHEVCEncFromLocal:");
            sb6.append(zBooleanValue);
            sb6.append(", isHEVCEncEnable:");
            boolean z26 = z18;
            sb6.append(z26);
            sb6.append(", isForceHEVCMixing:");
            sb6.append(z19);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveAssistant", sb6.toString(), null);
            cVar.d().f270181t = z26;
            cVar.d().f270182u = z19;
            if (vz3Var.f412982d > 0) {
                cVar.d().f270168d = vz3Var.f412982d;
            }
            if (vz3Var.f412984f > 0) {
                cVar.d().f270169e = vz3Var.f412984f;
            }
            if (vz3Var.f412985g > 0) {
                cVar.d().f270170f = vz3Var.f412985g;
            }
            if (vz3Var.f412992q > 0) {
                cVar.d().f270171g = vz3Var.f412992q;
            }
            if (vz3Var.f412994s > 0) {
                cVar.d().f270172h = vz3Var.f412994s;
            }
            if (vz3Var.f412995t > 0) {
                cVar.d().f270173i = vz3Var.f412995t;
            }
            if (vz3Var.f412996u > 0) {
                cVar.d().f270174m = vz3Var.f412996u;
            }
            if (vz3Var.f412997v > 0) {
                cVar.d().f270175n = vz3Var.f412997v;
            }
            if (vz3Var.f412987i > 0) {
                cVar.d().f270177p = vz3Var.f412987i;
            }
            int i19 = vz3Var.f412988m;
            if (i19 >= 0 && i19 < 2) {
                cVar.d().f270176o = vz3Var.f412988m;
            }
            nc.f334681a.V(vz3Var);
        }
        if (qz3Var != null) {
            if (qz3Var.f408595d > 0) {
                cVar.a().f270146g = qz3Var.f408595d;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveAssistant", "processLiveSdkParams audioQuality:" + qz3Var.f408595d, null);
        }
        if (rz3Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveAssistant", "userDefineRecordId:" + rz3Var.f409424d + ',' + rz3Var.f409425e, null);
            String str6 = rz3Var.f409425e;
            String str7 = rz3Var.f409424d;
            int i26 = rz3Var.f409437q;
            String str8 = rz3Var.Q;
            ((gb0.z0) ((hb0.m0) bv4.n0.c(hb0.m0.class))).getClass();
            boolean zGa = mu0.r.ga(5);
            aa.f334160a.c(true, zGa);
            if (zGa) {
                z16 = false;
            } else {
                i26 = rz3Var.f409439r;
                z16 = true;
            }
            liveRoomInfo.f381690j = ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).ld().G0(liveRoomInfo.f381682b);
            liveRoomInfo.f381689i = rz3Var.f409439r;
            if (i26 < 100) {
                liveRoomInfo.f381687g = vh0.a.f381640d;
                liveRoomInfo.f381688h = i26;
            } else {
                sh0.a[] aVarArr = sh0.a.f356094d;
                if (i26 == 101) {
                    liveRoomInfo.f381687g = vh0.a.f381641e;
                } else if (i26 == 102) {
                    liveRoomInfo.f381687g = vh0.a.f381642f;
                }
            }
            LinkedList cdn_trans_info = rz3Var.f409431m;
            if (cdn_trans_info == null || cdn_trans_info.isEmpty()) {
                i17 = iIntValue;
                str2 = "MicroMsg.FinderLiveAssistant";
            } else {
                kotlin.jvm.internal.o.f(cdn_trans_info, "cdn_trans_info");
                Iterator it = cdn_trans_info.iterator();
                while (it.hasNext()) {
                    ps psVar = (ps) it.next();
                    HashMap map2 = liveRoomInfo.f381691k;
                    Iterator it5 = it;
                    Integer numValueOf = Integer.valueOf(psVar.f407594f);
                    String str9 = str3;
                    int i27 = iIntValue;
                    String str10 = psVar.f407593e;
                    String str11 = str5;
                    if (str10 == null) {
                        str10 = str9;
                    }
                    int i28 = psVar.f407598m;
                    String str12 = psVar.f407599n;
                    String str13 = psVar.f407601p;
                    if (str13 == null) {
                        str13 = str9;
                    }
                    map2.put(numValueOf, new vh0.r(str10, i28, str12, str13));
                    it = it5;
                    iIntValue = i27;
                    str5 = str11;
                    str3 = str9;
                }
                i17 = iIntValue;
                str2 = str5;
                if (z16) {
                    vh0.r rVarG = liveRoomInfo.g(i26);
                    String str14 = rVarG != null ? rVarG.f381744c : null;
                    if (str14 == null || str14.length() == 0) {
                        nl nlVar = nl.f420402a;
                        if (((Number) ((o32.g) ((oh5.n) nl.I3).getValue()).p()).intValue() == 0) {
                            int i29 = rz3Var.f409437q;
                            vh0.r rVar = (vh0.r) liveRoomInfo.f381691k.get(Integer.valueOf(i26));
                            vh0.r rVar2 = (vh0.r) liveRoomInfo.f381691k.get(Integer.valueOf(i29));
                            if (rVar != null && rVar2 != null) {
                                String str15 = "before exchangeCdnUrl:" + liveRoomInfo.f381691k;
                                String str16 = liveRoomInfo.f381699s;
                                com.tencent.mm.sdk.platformtools.m2.j(str16, str15, null);
                                int i36 = rVar.f381743b;
                                String str17 = rVar.f381744c;
                                rVar.f381743b = rVar2.f381743b;
                                rVar.f381744c = rVar2.f381744c;
                                rVar2.f381743b = i36;
                                rVar2.f381744c = str17;
                                com.tencent.mm.sdk.platformtools.m2.j(str16, "after exchangeCdnUrl:" + liveRoomInfo.f381691k, null);
                            }
                        }
                    }
                }
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(str6) && com.tencent.mm.sdk.platformtools.x8.K0(str7) && com.tencent.mm.sdk.platformtools.x8.K0(str8)) {
                tRTCParams = trtcParams;
            } else {
                lf0.g gVar = new lf0.g();
                Boolean bool = ((zd2.v0) liveData.a(zd2.v0.class)).f444133d2;
                boolean zBooleanValue2 = bool != null ? bool.booleanValue() : false;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str6) && !zBooleanValue2) {
                    gVar.h("userdefine_streamid_main", str6);
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str7)) {
                    gVar.h("userdefine_record_id", str7);
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str8)) {
                    gVar.h("userdefine_push_args", str8);
                }
                if (((ae2.j) liveData.a(ae2.j.class)).A3() == 1 && md2.k4.f304092a.A1() && (i18 = uz3Var.f412116f.f409453x1) == 1) {
                    gVar.o("keepmix", i18);
                    gVar.o("keepmix_idle_time", uz3Var.f412116f.f409456y1);
                }
                lf0.g gVar2 = new lf0.g();
                gVar2.h("Str_uc_params", gVar);
                tRTCParams = trtcParams;
                tRTCParams.businessInfo = gVar2.toString();
            }
            liveRoomInfo.f381695o = rz3Var;
            str = str2;
            com.tencent.mm.sdk.platformtools.m2.j(str, "processLiveSdkParams cdnQualitySvrcfg" + liveRoomInfo.f381688h + " cdnSwitchMode:" + liveRoomInfo.f381687g + " cdn_quality_h265backcfg:" + liveRoomInfo.f381689i, null);
        } else {
            i17 = iIntValue;
            tRTCParams = trtcParams;
            str = "MicroMsg.FinderLiveAssistant";
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "processLiveCgiSDKResponse trtcParams.roomId" + tRTCParams.roomId + " trtcParams.userId:" + tRTCParams.userId + " debugAudienceMode:" + i17 + " liveRoomInfo:" + liveRoomInfo, null);
        return uz3Var;
    }
}
