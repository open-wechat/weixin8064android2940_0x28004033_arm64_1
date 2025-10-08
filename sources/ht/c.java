package ht;

import com.tencent.mm.sdk.platformtools.m2;
import jt.t0;

@cv4.b
/* loaded from: classes13.dex */
public class c extends bv4.w implements t0, jt.p0 {
    public void aa(int i16, int i17) {
        Integer[] numArr = zk.a.f445361a;
        if (i16 == 0) {
            if (i17 == 1) {
                m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markAudioSourceUseMicFailed", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 0L, 1L);
                return;
            } else {
                if (i17 != 7) {
                    return;
                }
                m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markAudioSourceUseVoiceCommunicationFailed", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 1L, 1L);
                return;
            }
        }
        if (i16 != 1) {
            return;
        }
        if (i17 == 1) {
            m2.j("MicroMsg.VOIPPCMRecorderIDKeyStat", "markAudioSourceUseMic", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 0L, 1L);
        } else {
            if (i17 != 7) {
                return;
            }
            m2.j("MicroMsg.VOIPPCMRecorderIDKeyStat", "markAudioSourceUseVoiceCommunicationFailed", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 1L, 1L);
        }
    }

    public void da(int i16, int i17, String featureKey, int i18, int i19, int i26, int i27) {
        Integer[] numArr = zk.a.f445361a;
        kotlin.jvm.internal.o.g(featureKey, "featureKey");
        if (zk.a.f445362b != 0) {
            int iIntValue = (zk.a.f445361a[0].intValue() * 100) / zk.a.f445362b;
            int iIntValue2 = (zk.a.f445361a[1].intValue() * 100) / zk.a.f445362b;
            int iIntValue3 = (zk.a.f445361a[2].intValue() * 100) / zk.a.f445362b;
            int iIntValue4 = (zk.a.f445361a[3].intValue() * 100) / zk.a.f445362b;
            m2.j("MicroMsg.AudioRecordReportUtil", "audioType = " + i16 + " ,scenes = " + i17 + ",featureKey=" + featureKey + ",pcmSilent=" + iIntValue + ", pcmLow=" + iIntValue2 + ",pcmMiddle=" + iIntValue3 + ",pcmHigh=" + iIntValue4 + ",systemSilent=0,systemLow=0,systemMiddle=0,systemHigh=0,audioSource=" + i18 + ",sampleRate=" + i19 + ",mChannelConfig=" + i26 + ",mRecordDetailState=" + i27, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.q(18554, true, true, Integer.valueOf(i16), Integer.valueOf(i17), featureKey, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue4), 0, 0, 0, 0, Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(i26), Integer.valueOf(i27));
            zk.a.f445363c = 0;
        }
    }

    public void fa(int i16, int i17) {
        Integer[] numArr = zk.a.f445361a;
        if (i16 == 0) {
            if (i17 == 1) {
                m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMRecorderAudioSourceFinalRequestMIC", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 34L, 1L);
                return;
            } else {
                if (i17 != 7) {
                    return;
                }
                m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMRecorderAudioSourceFinalRequestVC", null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 35L, 1L);
                return;
            }
        }
        if (i16 != 1) {
            return;
        }
        if (i17 == 1) {
            m2.j("MicroMsg.VOIPPCMRecorderIDKeyStat", "markPCMRecorderAudioSourceFinalRequestMIC", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 34L, 1L);
        } else {
            if (i17 != 7) {
                return;
            }
            m2.j("MicroMsg.VOIPPCMRecorderIDKeyStat", "markPCMRecorderAudioSourceFinalRequestVC", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 35L, 1L);
        }
    }

    public void ga(int i16) {
        Integer[] numArr = zk.a.f445361a;
        if (i16 == 0) {
            m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markdoNewAudioRecordeError", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 39L, 1L);
        } else {
            if (i16 != 1) {
                return;
            }
            m2.j("MicroMsg.VOIPPCMRecorderIDKeyStat", "markdoNewAudioRecordeError", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 39L, 1L);
        }
    }

    public void ma(int i16) {
        Integer[] numArr;
        String str;
        Object obj;
        boolean z16;
        boolean z17;
        Object obj2;
        int i17 = i16;
        if (zk.a.f445362b != 0) {
            Integer[] numArr2 = zk.a.f445361a;
            int length = numArr2.length;
            int i18 = 0;
            int i19 = 0;
            while (i18 < length) {
                int i26 = i19 + 1;
                int iIntValue = numArr2[i18].intValue() * 100;
                long j16 = iIntValue / zk.a.f445362b;
                if (i17 != 0) {
                    if (i17 == 1) {
                        if (i19 == 0) {
                            numArr = numArr2;
                            str = "MicroMsg.VOIPPCMRecorderIDKeyStat";
                            z17 = true;
                            obj2 = null;
                            m2.j(str, "markPCMAmplitudeSilent " + j16, null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 12L, j16);
                        } else if (i19 == 1) {
                            numArr = numArr2;
                            str = "MicroMsg.VOIPPCMRecorderIDKeyStat";
                            z17 = true;
                            m2.j(str, "markPCMAmplitudeInLow=" + j16, null);
                            obj2 = null;
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 19L, j16);
                        } else if (i19 == 2) {
                            numArr = numArr2;
                            str = "MicroMsg.VOIPPCMRecorderIDKeyStat";
                            z17 = true;
                            obj2 = null;
                            m2.j(str, "markPCMAmplitudeMiddle: " + j16, null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 26L, j16);
                        } else if (i19 == 3) {
                            obj2 = null;
                            m2.j("MicroMsg.VOIPPCMRecorderIDKeyStat", "markPCMAmplitudeHigh " + j16, null);
                            numArr = numArr2;
                            z17 = true;
                            str = "MicroMsg.VOIPPCMRecorderIDKeyStat";
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 33L, j16);
                        }
                        z16 = z17;
                        obj = obj2;
                    }
                    numArr = numArr2;
                    str = "MicroMsg.VOIPPCMRecorderIDKeyStat";
                } else {
                    numArr = numArr2;
                    str = "MicroMsg.VOIPPCMRecorderIDKeyStat";
                    obj = null;
                    z16 = true;
                    if (i19 == 0) {
                        m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeSilent " + j16, null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 12L, j16);
                    } else if (i19 == 1) {
                        m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeInLow=" + j16, null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 19L, j16);
                    } else if (i19 == 2) {
                        m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeMiddle: " + j16, null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 26L, j16);
                    } else if (i19 == 3) {
                        m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeHigh " + j16, null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 33L, j16);
                    }
                }
                int i27 = iIntValue / zk.a.f445362b;
                int i28 = length;
                int i29 = i18;
                if (i17 != 0) {
                    if (i17 == 1) {
                        if (i19 != 0) {
                            if (i19 != 1) {
                                if (i19 != 2) {
                                    if (i19 == 3) {
                                        if (i27 == 0) {
                                            m2.j(str, "markPCMAmplitudeHighPercentAround0", null);
                                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 27L, 1L);
                                        } else if (i27 <= 20) {
                                            m2.j(str, "markPCMAmplitudeHighPercentAround20", null);
                                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 28L, 1L);
                                        } else if (i27 <= 40) {
                                            m2.j(str, "markPCMAmplitudeHighPercentAround40", null);
                                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 29L, 1L);
                                        } else if (i27 <= 60) {
                                            m2.j(str, "markPCMAmplitudeHighPercentAround60", null);
                                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 30L, 1L);
                                        } else if (i27 <= 80) {
                                            m2.j(str, "markPCMAmplitudeHighPercentAround80", null);
                                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 31L, 1L);
                                        } else if (i27 <= 100) {
                                            m2.j(str, "markPCMAmplitudeHighPercentAround100", null);
                                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 32L, 1L);
                                        }
                                    }
                                } else if (i27 == 0) {
                                    m2.j(str, "markPCMAmplitudeMiddlePercentAround0", null);
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 20L, 1L);
                                } else if (i27 <= 20) {
                                    m2.j(str, "markPCMAmplitudeMiddlePercentAround20", null);
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 21L, 1L);
                                } else if (i27 <= 40) {
                                    m2.j(str, "markPCMAmplitudeMiddlePercentAround40", null);
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 22L, 1L);
                                } else if (i27 <= 60) {
                                    m2.j(str, "markPCMAmplitudeMiddlePercentAround60", null);
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 23L, 1L);
                                } else if (i27 <= 80) {
                                    m2.j(str, "markPCMAmplitudeMiddlePercentAround80", null);
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 24L, 1L);
                                } else if (i27 <= 100) {
                                    m2.j(str, "markPCMAmplitudeMiddlePercentAround100", null);
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 25L, 1L);
                                }
                            } else if (i27 == 0) {
                                m2.j(str, "markPCMAmplitudeLowPercentAround0", null);
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 13L, 1L);
                            } else if (i27 <= 20) {
                                m2.j(str, "markPCMAmplitudeLowPercentAround20", null);
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 14L, 1L);
                            } else if (i27 <= 40) {
                                m2.j(str, "markPCMAmplitudeLowPercentAround40", null);
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 15L, 1L);
                            } else if (i27 <= 60) {
                                m2.j(str, "markPCMAmplitudeLowPercentAround60", null);
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 16L, 1L);
                            } else if (i27 <= 80) {
                                m2.j(str, "markPCMAmplitudeLowPercentAround80", null);
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 17L, 1L);
                            } else if (i27 <= 100) {
                                m2.j(str, "markPCMAmplitudeLowPercentAround100", null);
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 18L, 1L);
                            }
                        } else if (i27 == 0) {
                            m2.j(str, "markPCMAmplitudeSilentPercentAround0", null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 6L, 1L);
                        } else if (i27 <= 20) {
                            m2.j(str, "markPCMAmplitudeSilentPercentAround20", null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 7L, 1L);
                        } else if (i27 <= 40) {
                            m2.j(str, "markPCMAmplitudeSilentPercentAround40", null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 8L, 1L);
                        } else if (i27 <= 60) {
                            m2.j(str, "markPCMAmplitudeSilentPercentAround60", null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 9L, 1L);
                        } else if (i27 <= 80) {
                            m2.j(str, "markPCMAmplitudeSilentPercentAround80", null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 10L, 1L);
                        } else if (i27 <= 100) {
                            m2.j(str, "markPCMAmplitudeSilentPercentAround100", null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 11L, 1L);
                        }
                    }
                } else if (i19 != 0) {
                    if (i19 != 1) {
                        if (i19 != 2) {
                            if (i19 == 3) {
                                if (i27 == 0) {
                                    m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeHighPercentAround0", null);
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 27L, 1L);
                                } else if (i27 <= 20) {
                                    m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeHighPercentAround20", null);
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 28L, 1L);
                                } else if (i27 <= 40) {
                                    m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeHighPercentAround40", null);
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 29L, 1L);
                                } else if (i27 <= 60) {
                                    m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeHighPercentAround60", null);
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 30L, 1L);
                                } else if (i27 <= 80) {
                                    m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeHighPercentAround80", null);
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 31L, 1L);
                                } else if (i27 == 100) {
                                    m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeHighPercentAround100", null);
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 32L, 1L);
                                }
                            }
                        } else if (i27 == 0) {
                            m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeMiddlePercentAround0", null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 20L, 1L);
                        } else if (i27 <= 20) {
                            m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeMiddlePercentAround20", null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 21L, 1L);
                        } else if (i27 <= 40) {
                            m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeMiddlePercentAround40", null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 22L, 1L);
                        } else if (i27 <= 60) {
                            m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeMiddlePercentAround60", null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 23L, 1L);
                        } else if (i27 <= 80) {
                            m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeMiddlePercentAround80", null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 24L, 1L);
                        } else if (i27 == 100) {
                            m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeMiddlePercentAround100", null);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 25L, 1L);
                        }
                    } else if (i27 == 0) {
                        m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeLowPercentAround0", null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 13L, 1L);
                    } else if (i27 <= 20) {
                        m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeLowPercentAround20", null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 14L, 1L);
                    } else if (i27 <= 40) {
                        m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeLowPercentAround40", null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 15L, 1L);
                    } else if (i27 <= 60) {
                        m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeLowPercentAround60", null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 16L, 1L);
                    } else if (i27 <= 80) {
                        m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeLowPercentAround80", null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 17L, 1L);
                    } else if (i27 == 100) {
                        m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeLowPercentAround100", null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 18L, 1L);
                    }
                } else if (i27 == 0) {
                    m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeSilentPercentAround0", null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 6L, 1L);
                } else if (i27 <= 20) {
                    m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeSilentPercentAround20", null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 7L, 1L);
                } else if (i27 <= 40) {
                    m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeSilentPercentAround40", null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 8L, 1L);
                } else if (i27 <= 60) {
                    m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeSilentPercentAround60", null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 9L, 1L);
                } else if (i27 <= 80) {
                    m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeSilentPercentAround80", null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 10L, 1L);
                } else if (i27 == 100) {
                    m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markPCMAmplitudeSilentPercentAround100", null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 11L, 1L);
                }
                i18 = i29 + 1;
                i17 = i16;
                numArr2 = numArr;
                length = i28;
                i19 = i26;
            }
            zk.a.f445362b = 0;
            Integer[] numArr3 = new Integer[4];
            for (int i36 = 0; i36 < 4; i36++) {
                numArr3[i36] = 0;
            }
            zk.a.f445361a = numArr3;
        }
    }

    public void sa(int i16) {
        Integer[] numArr = zk.a.f445361a;
        if (i16 == 0) {
            m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markdoRecordReport", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 42L, 1L);
        } else {
            if (i16 != 1) {
                return;
            }
            m2.j("MicroMsg.VOIPPCMRecorderIDKeyStat", "markdoRecordReport", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 42L, 1L);
        }
    }

    public void ya(int i16) {
        Integer[] numArr = zk.a.f445361a;
        if (i16 == 0) {
            m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markdoStartRecordError", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 40L, 1L);
        } else {
            if (i16 != 1) {
                return;
            }
            m2.j("MicroMsg.VOIPPCMRecorderIDKeyStat", "markdoStartRecordError", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 40L, 1L);
        }
    }
}
