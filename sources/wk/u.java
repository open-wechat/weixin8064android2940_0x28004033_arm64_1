package wk;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class u implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f392670a;

    public u(w wVar) {
        this.f392670a = wVar;
    }

    public void a(int i16, byte[] bArr) {
        int i17;
        int i18;
        w wVar = this.f392670a;
        wVar.f392693u++;
        if (wVar.f392695w && System.currentTimeMillis() - wVar.f392687o <= 1000 && wVar.f392693u - 10 > (System.currentTimeMillis() - wVar.f392687o) / wVar.f392680h) {
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.idkeyStat(151L, 0L, 1L, false);
            fVar.idkeyStat(151L, 4L, 1L, false);
            m2.e("MicroMsg.MMPcmRecorder", "return too many data, force stop, %d, %d", Integer.valueOf(wVar.f392693u), Long.valueOf((System.currentTimeMillis() - wVar.f392687o) / wVar.f392680h));
            wVar.f392694v = true;
        }
        bl.c cVar = wVar.A;
        if (cVar != null) {
            cVar.b(bArr, i16);
        }
        if (i16 > 0 && (!wVar.f392690r || -2 != wVar.f392675c)) {
            int i19 = i16 / wVar.f392689q;
            int i26 = 5;
            while (true) {
                int i27 = wVar.f392691s;
                if (i26 > i19 + i27) {
                    break;
                }
                int i28 = (i26 - i27) - 1;
                int i29 = wVar.f392689q;
                i17 = i28 * i29;
                i18 = i29 + i17;
                if (i17 < 0 || i18 > i16) {
                    break;
                }
                while (true) {
                    if (i17 >= i18) {
                        break;
                    }
                    if (bArr[i17] != 0) {
                        wVar.f392675c = -1;
                        wVar.f392690r = true;
                        break;
                    }
                    i17++;
                }
                wVar.f392675c++;
                i26 += 5;
            }
            m2.e("MicroMsg.MMPcmRecorder", "error start: %d, end: %d", Integer.valueOf(i17), Integer.valueOf(i18));
            wVar.f392691s = (wVar.f392691s + i19) % 5;
            if (wVar.f392675c == 20) {
                wVar.f392673a = 6;
                m2.e("MicroMsg.MMPcmRecorder", "[error] RECORDER_DATAZERO_ERROR", null);
                int i36 = wVar.f392674b;
                if (i36 == -1 && wVar.f392676d == -1) {
                    wVar.f392673a = 11;
                    m2.e("MicroMsg.MMPcmRecorder", "[error] RECORDER_DATAZERO_DISTORTION_READRET_ERROR", null);
                } else if (i36 == -1) {
                    wVar.f392673a = 8;
                    m2.e("MicroMsg.MMPcmRecorder", "[error] RECORDER_DATAZERO_DISTORTION_ERROR", null);
                } else if (wVar.f392676d == -1) {
                    wVar.f392673a = 9;
                    m2.e("MicroMsg.MMPcmRecorder", "[error] RECORDER_DATAZERO_READRET_ERROR", null);
                }
                boolean zIsMicrophoneMute = ((mf1.h) ((ht.a) ((jt.o0) bv4.n0.c(jt.o0.class))).aa()).c().isMicrophoneMute();
                int i37 = wVar.f392684l;
                if (zIsMicrophoneMute) {
                    ((ht.c) ((jt.p0) bv4.n0.c(jt.p0.class))).getClass();
                    Integer[] numArr = zk.a.f445361a;
                    if (i37 == 0) {
                        m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markZeroDataCauseMute", null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 47L, 1L);
                    } else if (i37 == 1) {
                        m2.j("MicroMsg.VOIPPCMRecorderIDKeyStat", "markZeroDataCauseMute", null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 47L, 1L);
                    }
                }
                if (((mf1.h) ((ht.a) ((jt.o0) bv4.n0.c(jt.o0.class))).aa()).j() || ((mf1.h) ((ht.a) ((jt.o0) bv4.n0.c(jt.o0.class))).aa()).k()) {
                    ((ht.c) ((jt.p0) bv4.n0.c(jt.p0.class))).getClass();
                    Integer[] numArr2 = zk.a.f445361a;
                    if (i37 == 0) {
                        m2.j("MicroMsg.VoiceMsgPCMRecorderIDKeyStat", "markZeroDataCauseUseHeadsetPlugged", null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1201L, 48L, 1L);
                    } else if (i37 == 1) {
                        m2.j("MicroMsg.VOIPPCMRecorderIDKeyStat", "markZeroDataCauseUseHeadsetPlugged", null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1202L, 48L, 1L);
                    }
                }
                m2.e("MicroMsg.MMPcmRecorder", "record is mute %s", Boolean.valueOf(((mf1.h) ((ht.a) ((jt.o0) bv4.n0.c(jt.o0.class))).aa()).c().isMicrophoneMute()));
                ql3.f fVar2 = ql3.f.INSTANCE;
                fVar2.idkeyStat(151L, 0L, 1L, false);
                fVar2.idkeyStat(151L, 5L, 1L, false);
                wVar.f392675c = -2;
                wVar.d();
            }
        }
        if (wVar.f392682j) {
            if (i16 <= 0) {
                int i38 = wVar.f392676d;
                if (i38 != -1 && i16 < 0) {
                    int i39 = i38 + 1;
                    wVar.f392676d = i39;
                    if (i39 >= 50) {
                        wVar.f392673a = 5;
                        m2.e("MicroMsg.MMPcmRecorder", "[error] RECORDER_READRET_ERROR", null);
                        int i46 = wVar.f392675c;
                        if (i46 == -2 && wVar.f392674b == -1) {
                            wVar.f392673a = 11;
                            m2.e("MicroMsg.MMPcmRecorder", "[error] RECORDER_DATAZERO_DISTORTION_READRET_ERROR", null);
                        } else if (i46 == -2) {
                            wVar.f392673a = 9;
                            m2.e("MicroMsg.MMPcmRecorder", "[error] RECORDER_DATAZERO_READRET_ERROR", null);
                        } else if (wVar.f392674b == -1) {
                            wVar.f392673a = 10;
                            m2.e("MicroMsg.MMPcmRecorder", "[error] RECORDER_DISTORTION_READRET_ERROR", null);
                        }
                        ql3.f fVar3 = ql3.f.INSTANCE;
                        fVar3.idkeyStat(151L, 0L, 1L, false);
                        fVar3.idkeyStat(151L, 7L, 1L, false);
                        wVar.d();
                        wVar.f392676d = -1;
                        return;
                    }
                    return;
                }
                return;
            }
            if (wVar.f392674b == -1) {
                return;
            }
            int i47 = 0;
            int i48 = 0;
            while (true) {
                if (i47 >= i16 / 2) {
                    break;
                }
                int i49 = i47 * 2;
                short s16 = (short) ((bArr[i49 + 0] & 255) | (bArr[i49 + 1] << 8));
                if (s16 >= 32760 || s16 == Short.MIN_VALUE) {
                    i48++;
                }
                if (i48 >= 5) {
                    wVar.f392674b++;
                    break;
                }
                i47++;
            }
            if (wVar.f392674b > 100) {
                wVar.f392673a = 7;
                m2.e("MicroMsg.MMPcmRecorder", "[error] RECORDER_DISTORTION_ERROR", null);
                int i56 = wVar.f392675c;
                if (i56 == -2 && wVar.f392676d == -1) {
                    wVar.f392673a = 11;
                    m2.e("MicroMsg.MMPcmRecorder", "[error] RECORDER_DATAZERO_DISTORTION_READRET_ERROR", null);
                } else if (i56 == -2) {
                    wVar.f392673a = 8;
                    m2.e("MicroMsg.MMPcmRecorder", "[error] RECORDER_DATAZERO_DISTORTION_ERROR", null);
                } else if (wVar.f392676d == -1) {
                    wVar.f392673a = 10;
                    m2.e("MicroMsg.MMPcmRecorder", "[error] RECORDER_DISTORTION_READRET_ERROR", null);
                }
                ql3.f fVar4 = ql3.f.INSTANCE;
                fVar4.idkeyStat(151L, 0L, 1L, false);
                fVar4.idkeyStat(151L, 6L, 1L, false);
                wVar.d();
                wVar.f392674b = -1;
            }
        }
    }
}
