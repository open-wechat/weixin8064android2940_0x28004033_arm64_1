package com.tencent.mm.plugin.multitalk.ilinkservice;

import com.tencent.wxmm.v2helper;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes13.dex */
public class p {
    public void a() {
        int i16;
        int i17;
        byte[] bArr = {0};
        byte[] bArr2 = new byte[2];
        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.Multitalk.ILinkAudioCompatHelper", "hy: audio info dump begin");
        vn.c cVar = vn.v1.f384935c;
        cVar.c();
        int i18 = cVar.K;
        if (i18 > -1) {
            bArr2[0] = (byte) i18;
            i4.INSTANCE.D(406, bArr2, 1);
        } else if (i18 == -2) {
            i4.INSTANCE.D(407, bArr, 1);
        }
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_mt_cldnn_ns, -1);
        int iSa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_mt_cldnn_ns_ct, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, cldnn_ns_config:%d, cldnn_ns_ct:%d", Integer.valueOf(iSa), Integer.valueOf(iSa2));
        if (iSa > 0) {
            int i19 = iSa & 1;
            int i26 = (iSa >> 1) & 3;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, cldnn ns para: %d, %d, %d", Integer.valueOf(i19), Integer.valueOf(i26), Integer.valueOf(iSa2));
            i4.INSTANCE.D(470, new byte[]{(byte) (i19 & 255), (byte) ((i19 >> 8) & 255), (byte) ((i19 >> 16) & 255), (byte) ((i19 >> 24) & 255), (byte) (i26 & 255), (byte) ((i26 >> 8) & 255), (byte) ((i26 >> 16) & 255), (byte) ((i26 >> 24) & 255), (byte) (iSa2 & 255), (byte) ((iSa2 >> 8) & 255), (byte) ((iSa2 >> 16) & 255), (byte) ((iSa2 >> 24) & 255)}, 3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, agc2, SrvDeviceInfo.mAudioInfo.waveAgcMode:%d", Integer.valueOf(cVar.f384702a0));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, agc1, SrvDeviceInfo.mAudioInfo.agcMode:%d", Integer.valueOf(cVar.O));
        String strCa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ca(iw1.c0.clicfg_mt_agc_device_params, "{\"agc_flag\":-1,\"agc_type\":-1,\"agc_mode\":-1,\"agc_params\":-1}");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, agc y-expt device params:%s", strCa);
        try {
            lf0.g gVar = new lf0.g(strCa);
            int iIntValue = ((Integer) gVar.get("agc_flag")).intValue();
            int iIntValue2 = ((Integer) gVar.get("agc_type")).intValue();
            int iIntValue3 = ((Integer) gVar.get("agc_mode")).intValue();
            int iIntValue4 = ((Integer) gVar.get("agc_params")).intValue();
            if (iIntValue == 1) {
                if (iIntValue2 == 1) {
                    if (iIntValue3 == 3) {
                        byte b16 = (byte) iIntValue3;
                        byte[] bArr3 = {b16, (byte) (iIntValue4 & 31), (byte) ((iIntValue4 >> 5) & 31), (byte) ((iIntValue4 >> 10) & 31), (byte) ((iIntValue4 >> 15) & 31), 1, 5, 1};
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, agc1 y-device paras: %d, %d, %d, %d, %d, %d, %d", Byte.valueOf(b16), Byte.valueOf(bArr3[1]), Byte.valueOf(bArr3[2]), Byte.valueOf(bArr3[3]), Byte.valueOf(bArr3[4]), Byte.valueOf(bArr3[5]), Byte.valueOf(bArr3[6]), Byte.valueOf(bArr3[7]));
                        i4.INSTANCE.D(404, bArr3, 8);
                    }
                } else if (iIntValue2 == 2) {
                    if (iIntValue3 == 1) {
                        byte[] bArr4 = {(byte) iIntValue3, (byte) (iIntValue4 & 31), 30, 15, (byte) ((iIntValue4 >> 5) & 31), 1, 5, (byte) ((iIntValue4 >> 10) & 1), (byte) ((iIntValue4 >> 11) & 31), (byte) ((iIntValue4 >> 16) & 31), (byte) ((iIntValue4 >> 21) & 31)};
                        i4.INSTANCE.D(461, bArr4, 11);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, agc2 y-device paras: %d, %d, %d, %d, %d, %d, %d, %d, %d, %d", Byte.valueOf(bArr4[1]), Byte.valueOf(bArr4[2]), Byte.valueOf(bArr4[3]), Byte.valueOf(bArr4[4]), Byte.valueOf(bArr4[5]), Byte.valueOf(bArr4[6]), Byte.valueOf(bArr4[7]), Byte.valueOf(bArr4[8]), Byte.valueOf(bArr4[9]), Byte.valueOf(bArr4[10]));
                    } else if (iIntValue3 == 2) {
                        byte[] bArr5 = {(byte) iIntValue3, (byte) (iIntValue4 & 31), (byte) ((iIntValue4 >> 5) & 31), (byte) ((iIntValue4 >> 10) & 31), (byte) ((iIntValue4 >> 15) & 31), 1, 5};
                        i4.INSTANCE.D(461, bArr5, 7);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, agc2 y-device paras: %d, %d, %d, %d, %d, %d", Byte.valueOf(bArr5[1]), Byte.valueOf(bArr5[2]), Byte.valueOf(bArr5[3]), Byte.valueOf(bArr5[4]), Byte.valueOf(bArr5[5]), Byte.valueOf(bArr5[6]));
                    }
                }
            } else if (iIntValue == 0) {
                i4.INSTANCE.D(405, bArr, 1);
                com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, y-device close agc.");
            } else {
                int i27 = cVar.f384702a0;
                if (i27 == 1 || i27 == 2) {
                    byte[] bArr6 = new byte[11];
                    byte b17 = (byte) i27;
                    bArr6[0] = b17;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, set agc2 by mAudioInfo, device_paras[0]:%d", Byte.valueOf(b17));
                    byte b18 = bArr6[0];
                    if (b18 == 1) {
                        bArr6[1] = (byte) cVar.f384716h0;
                        bArr6[2] = (byte) cVar.f384718i0;
                        bArr6[3] = (byte) cVar.f384720j0;
                        bArr6[4] = (byte) cVar.f384710e0;
                        bArr6[5] = (byte) cVar.f384712f0;
                        bArr6[6] = (byte) cVar.f384714g0;
                        bArr6[7] = (byte) cVar.f384722k0;
                        bArr6[8] = (byte) cVar.f384704b0;
                        bArr6[9] = (byte) cVar.f384706c0;
                        bArr6[10] = (byte) cVar.f384708d0;
                        i4.INSTANCE.D(461, bArr6, 11);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, agc2 paras: %d, %d, %d, %d, %d, %d, %d, %d, %d, %d", Byte.valueOf(bArr6[1]), Byte.valueOf(bArr6[2]), Byte.valueOf(bArr6[3]), Byte.valueOf(bArr6[4]), Byte.valueOf(bArr6[5]), Byte.valueOf(bArr6[6]), Byte.valueOf(bArr6[7]), Byte.valueOf(bArr6[8]), Byte.valueOf(bArr6[9]), Byte.valueOf(bArr6[10]));
                    } else if (b18 == 2) {
                        bArr6[1] = (byte) cVar.f384704b0;
                        bArr6[2] = (byte) cVar.f384706c0;
                        bArr6[3] = (byte) cVar.f384708d0;
                        bArr6[4] = (byte) cVar.f384710e0;
                        bArr6[5] = (byte) cVar.f384712f0;
                        bArr6[6] = (byte) cVar.f384714g0;
                        i4.INSTANCE.D(461, bArr6, 7);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, agc2 paras: %d, %d, %d, %d, %d, %d", Byte.valueOf(bArr6[1]), Byte.valueOf(bArr6[2]), Byte.valueOf(bArr6[3]), Byte.valueOf(bArr6[4]), Byte.valueOf(bArr6[5]), Byte.valueOf(bArr6[6]));
                    }
                } else {
                    int i28 = cVar.O;
                    if (i28 > -1) {
                        byte[] bArr7 = new byte[8];
                        byte[] bArr8 = new byte[2];
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, set agc1 by mAudioInfo, target:%d, gain:%d, spkgain:%d", Integer.valueOf(cVar.P), Integer.valueOf(cVar.Q), Integer.valueOf(cVar.T));
                        int i29 = cVar.P;
                        if (i29 > -1 && (i17 = cVar.Q) > -1) {
                            bArr8[0] = (byte) i29;
                            bArr8[1] = (byte) i17;
                            if (cVar.R > -1) {
                                bArr7[0] = (byte) cVar.O;
                                byte b19 = (byte) i17;
                                bArr7[1] = b19;
                                bArr7[2] = b19;
                                bArr7[3] = b19;
                                bArr7[4] = (byte) i29;
                                bArr7[5] = (byte) cVar.Y;
                                bArr7[6] = (byte) cVar.Z;
                                bArr7[7] = (byte) cVar.S;
                                i4.INSTANCE.D(404, bArr7, 8);
                            } else {
                                i4.INSTANCE.D(404, bArr8, 2);
                            }
                        } else if (i29 > -1 && (i16 = cVar.T) > -1) {
                            bArr7[0] = (byte) cVar.O;
                            bArr7[1] = (byte) i16;
                            bArr7[2] = (byte) cVar.U;
                            bArr7[3] = (byte) cVar.V;
                            bArr7[4] = (byte) i29;
                            bArr7[5] = (byte) cVar.Y;
                            bArr7[6] = (byte) cVar.Z;
                            bArr7[7] = (byte) cVar.S;
                            i4.INSTANCE.D(404, bArr7, 8);
                        }
                    } else if (i28 == -2) {
                        i4.INSTANCE.D(405, bArr, 1);
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, close agc1");
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, use default agc in engine.");
                    }
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.d("MicroMsg.Multitalk.ILinkAudioCompatHelper", "y-expt json agc_device_params failed" + e16);
        }
        int iG = nd4.d0.g("ladder_cpu");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, nLadderCPU:%d", Integer.valueOf(iG));
        if (iG >= 0) {
            i4.INSTANCE.D(97, new byte[]{(byte) (iG & 255), (byte) ((iG >> 8) & 255), (byte) ((iG >> 16) & 255), (byte) ((iG >> 24) & 255)}, 1);
        }
        int iSa3 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_multiparty_rnn_value, 1002);
        if (iSa3 > 0) {
            i4.INSTANCE.D(408, new byte[]{(byte) (iSa3 & 255), (byte) ((iSa3 >> 8) & 255), (byte) ((iSa3 >> 16) & 255), (byte) ((iSa3 >> 24) & 255)}, 4);
        } else if (iSa3 == 0) {
            bArr[0] = (byte) (iSa3 & 255);
            i4.INSTANCE.D(409, bArr, 1);
        }
        vn.c cVar2 = vn.v1.f384935c;
        int i36 = cVar2.M;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "kerrizhang SrvDeviceInfo.mAudioInfo.nsModeNewMulti %d", Integer.valueOf(i36));
        int i37 = cVar2.M;
        if (i37 > -1) {
            if (i36 > 0) {
                int iFloor = ((int) Math.floor(i36 / 1000.0d)) % 100;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "kerrizhang SrvDeviceInfo.mAudioInfo.iflag %d", Integer.valueOf(iFloor));
                if (iFloor > 0) {
                    i4.INSTANCE.D(408, new byte[]{(byte) (i36 & 255), (byte) ((i36 >> 8) & 255), (byte) ((i36 >> 16) & 255), (byte) ((i36 >> 24) & 255)}, 4);
                }
            } else if (i36 == 0) {
                bArr[0] = (byte) (i36 & 255);
                i4.INSTANCE.D(409, bArr, 1);
            }
        } else if (i37 == -2) {
            bArr[0] = (byte) (i36 & 255);
            i4.INSTANCE.D(409, bArr, 1);
        }
        short[] sArr = cVar2.f384732p0;
        short s16 = sArr[0];
        if (s16 > 0 || sArr[1] > 0) {
            bArr2[0] = 0;
            bArr2[1] = 0;
            if (s16 > 0 && s16 < 10000) {
                bArr2[0] = (byte) s16;
            }
            short s17 = sArr[1];
            if (s17 > 0 && s17 < 10000) {
                bArr2[1] = (byte) s17;
            }
            i4.INSTANCE.D(v2helper.EMethodSetNgStrength, bArr2, 2);
        }
        int i38 = cVar2.f384723l;
        if (i38 > -1 || cVar2.f384727n > -1) {
            bArr2[0] = -1;
            bArr2[1] = -1;
            if (i38 > -1) {
                bArr2[0] = (byte) i38;
            }
            int i39 = cVar2.f384727n;
            if (i39 > -1) {
                bArr2[1] = (byte) i39;
            }
            i4.INSTANCE.D(414, bArr2, 2);
        }
        int i46 = cVar2.f384725m;
        if (i46 > -1 || cVar2.f384729o > -1) {
            bArr2[0] = -1;
            bArr2[1] = -1;
            if (i46 > -1) {
                bArr2[0] = (byte) i46;
            }
            int i47 = cVar2.f384729o;
            if (i47 > -1) {
                bArr2[1] = (byte) i47;
            }
            i4.INSTANCE.D(v2helper.EMethodOutputVolumeScaleEnable, bArr2, 2);
        }
        int i48 = cVar2.f384731p;
        if (i48 > -1 || cVar2.f384733q > -1) {
            bArr2[0] = -1;
            bArr2[1] = -1;
            if (i48 > -1) {
                bArr2[0] = (byte) i48;
            }
            int i49 = cVar2.f384733q;
            if (i49 > -1) {
                bArr2[1] = (byte) i49;
            }
            i4.INSTANCE.D(v2helper.EMethodOutputVolumeGainEnable, bArr2, 2);
        }
        int i56 = cVar2.f384743v;
        if (i56 > -1) {
            bArr2[0] = (byte) i56;
            i4.INSTANCE.D(v2helper.EMethodEhanceHeadsetEC, bArr2, 1);
        }
        int i57 = cVar2.f384745w;
        if (i57 > -1 && i57 != 5) {
            bArr2[0] = (byte) i57;
            i4.INSTANCE.D(417, bArr2, 1);
        }
        int i58 = cVar2.f384747x;
        if (i58 > -1 && i58 != 5) {
            bArr2[0] = (byte) i58;
            i4.INSTANCE.D(418, bArr2, 1);
        }
        int i59 = cVar2.f384749y;
        if (i59 > -1) {
            bArr2[0] = (byte) i59;
            i4.INSTANCE.D(419, bArr2, 1);
        }
        boolean zCa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).Ca();
        int iFa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).fa();
        int iGa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).ga();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "WaveHAid, flag:%s, type:%s, device:%s", Boolean.valueOf(zCa), Integer.valueOf(iFa), Integer.valueOf(iGa));
        if (zCa) {
            byte[] bArr9 = {(byte) (iFa & 255), (byte) ((iFa >> 8) & 255), (byte) ((iFa >> 16) & 255), (byte) ((iFa >> 24) & 255), (byte) (iGa & 255), (byte) ((iGa >> 8) & 255), (byte) ((iGa >> 16) & 255), (byte) ((iGa >> 24) & 255)};
            i4.INSTANCE.D(com.tencent.mm.plugin.appbrand.jsapi.bio.face.h.CTRL_INDEX, bArr9, 8);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "WaveHAid, params:%d,%d,%d,%d, len:%d", Byte.valueOf(bArr9[0]), Byte.valueOf(bArr9[1]), Byte.valueOf(bArr9[2]), Byte.valueOf(bArr9[3]), 8);
        }
        if (1 == cVar2.f384728n0) {
            byte[] bArr10 = new byte[30];
            for (int i66 = 0; i66 < 15; i66++) {
                int i67 = i66 * 2;
                short s18 = vn.v1.f384935c.f384730o0[i66];
                bArr10[i67] = (byte) (s18 & 255);
                bArr10[i67 + 1] = (byte) ((s18 >> 8) & 255);
            }
            i4.INSTANCE.D(v2helper.EMethodSetPlayerPreCorrectCofOn, bArr10, 30);
        }
        vn.c cVar3 = vn.v1.f384935c;
        if (cVar3.f384728n0 == 0) {
            i4.INSTANCE.D(v2helper.EMethodSetPlayerPreCorrectCofOff, bArr, 1);
        }
        int i68 = cVar3.f384734q0;
        if (i68 > 0) {
            bArr2[0] = (byte) i68;
            i4.INSTANCE.D(v2helper.EMethodSetSpkEnhance, bArr2, 1);
        }
        int i69 = cVar3.f384751z;
        if (i69 > 0) {
            bArr2[0] = (byte) i69;
            i4.INSTANCE.D(431, bArr2, 4);
        }
        int iSa4 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_mt_agcrx_params, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, x_agcrx_paras: %d", Integer.valueOf(iSa4));
        if (iSa4 > 0) {
            byte b26 = (byte) (iSa4 & 1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, agcrx_switch: %d", Byte.valueOf(b26));
            if (b26 > 0) {
                byte[] bArr11 = {(byte) ((iSa4 >> 1) & 3), (byte) ((iSa4 >> 3) & 31), (byte) ((iSa4 >> 8) & 31), (byte) ((iSa4 >> 13) & 1)};
                i4.INSTANCE.D(v2helper.EMethodSetAgcRxOn, bArr11, 4);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, agc rx para: %d, %d, %d, %d", Byte.valueOf(bArr11[0]), Byte.valueOf(bArr11[1]), Byte.valueOf(bArr11[2]), Byte.valueOf(bArr11[3]));
            }
        }
        int i76 = cVar3.f384750y0;
        if (i76 > -1) {
            i4.INSTANCE.D(v2helper.EMethodSetAgcRxOn, new byte[]{(byte) i76, (byte) cVar3.f384752z0, (byte) cVar3.A0, (byte) cVar3.B0}, 4);
        }
        int iSa5 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_multi_play_fadeinfadeout_switch, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "kerrizhang, multi_play_fadeinfadeout_switch = %d", Integer.valueOf(iSa5));
        byte[] bArr12 = {0};
        if (iSa5 > 0) {
            bArr12[0] = (byte) iSa5;
        }
        i4 i4Var = i4.INSTANCE;
        i4Var.D(451, bArr12, 1);
        int iSa6 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_multi_play_fadeinfadeout_thresh, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "kerrizhang, multi_play_fadeinfadeout_thresh = %d", Integer.valueOf(iSa6));
        bArr12[0] = 0;
        if (iSa6 > 0) {
            bArr12[0] = (byte) iSa6;
        }
        i4Var.D(452, bArr12, 1);
        long[] jArr = {((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_activerangecnt, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange1, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange2, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange3, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange4, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange5, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange6, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange7, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange8, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange9, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange10, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange11, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange12, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange13, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange14, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange15, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange16, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange17, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange18, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange19, -1L), ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_multi_lossrange20, -1L)};
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(x61.r0.CTRL_INDEX).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asLongBuffer().put(jArr);
        byte[] bArrArray = byteBufferOrder.array();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "kerrizhang, multi_loss_control[0] %d,multi_loss_control[1] %d multi_loss_control[2] %d", Long.valueOf(jArr[0]), Long.valueOf(jArr[1]), Long.valueOf(jArr[2]));
        i4Var.D(453, bArrArray, bArrArray.length);
        int iSa7 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_rcnnvadctr, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "kerrizhang, rcnnvad_switch = %d", Integer.valueOf(iSa7));
        if (iSa7 > 0) {
            i4Var.D(j61.r0.CTRL_INDEX, new byte[]{(byte) iSa7}, 1);
        }
        StringBuilder sb6 = new StringBuilder(1024);
        com.tencent.mm.plugin.voip.model.t1.f166754a.b(sb6);
        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.Multitalk.ILinkAudioCompatHelper", "get ModelRoot: " + sb6.toString());
        i4Var.D(com.tencent.mm.plugin.appbrand.jsapi.lbs.h.CTRL_INDEX, sb6.toString().getBytes(), sb6.toString().length());
        int iSa8 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_frz_sta_peroid, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, iLink updateAudioAdaption, frz_sta_p_x = %d", Integer.valueOf(iSa8));
        if (iSa8 > 0) {
            i4Var.D(com.tencent.mm.plugin.appbrand.jsapi.share.o1.CTRL_INDEX, new byte[]{(byte) (iSa8 & 255), (byte) ((iSa8 >> 8) & 255), (byte) ((iSa8 >> 16) & 255), (byte) ((iSa8 >> 24) & 255)}, 4);
        }
        int iSa9 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_new_net_state_tips, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, updateAudioAdaption, net_state_xexpt = %d", Integer.valueOf(iSa9));
        byte[] bArr13 = {0};
        if (iSa9 == 1) {
            bArr13[0] = 1;
        }
        i4Var.D(z71.d.CTRL_INDEX, bArr13, 1);
        int iSa10 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_mt_play_volume_factor, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, updateAudioAdaption, play_vol = %d", Integer.valueOf(iSa10));
        byte[] bArr14 = {0};
        if (iSa10 > 0 && iSa10 < 20) {
            bArr14[0] = (byte) iSa10;
            i4Var.D(s51.p.CTRL_INDEX, bArr14, 1);
        }
        int i77 = cVar3.X;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, SrvDeviceInfo.mAudioInfo.playVolMT: %d", Integer.valueOf(i77));
        if (i77 > 0 && i77 < 20) {
            bArr14[0] = (byte) i77;
            i4Var.D(s51.p.CTRL_INDEX, bArr14, 1);
        }
        int iSa11 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_engine_get_data_config, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioCompatHelper", "qipengfeng, updateAudioAdaption, switch_flag_x = %d", Integer.valueOf(iSa11));
        byte[] bArr15 = {0};
        if (iSa11 > 0) {
            bArr15[0] = 1;
        }
        i4Var.D(450, bArr15, 1);
    }
}
