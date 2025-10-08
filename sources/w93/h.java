package w93;

import com.tencent.mars.smc.IDKey;
import com.tencent.mm.plugin.appbrand.jsapi.audio.e0;
import com.tencent.mm.plugin.appbrand.jsapi.pay.u1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import e41.t;
import j61.b1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import x61.r;

/* loaded from: classes13.dex */
public class h implements i {

    /* renamed from: a, reason: collision with root package name */
    public static volatile int f389965a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile int f389966b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile int f389967c;

    /* renamed from: d, reason: collision with root package name */
    public static volatile int f389968d;

    /* renamed from: e, reason: collision with root package name */
    public static volatile int f389969e;

    /* renamed from: f, reason: collision with root package name */
    public static volatile int f389970f;

    /* renamed from: g, reason: collision with root package name */
    public static volatile int f389971g;

    /* renamed from: h, reason: collision with root package name */
    public static volatile HashMap f389972h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public static volatile HashMap f389973i = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    public static volatile HashMap f389974j = new HashMap();

    /* renamed from: k, reason: collision with root package name */
    public static volatile HashMap f389975k = new HashMap();

    /* renamed from: l, reason: collision with root package name */
    public static volatile HashMap f389976l = new HashMap();

    /* renamed from: m, reason: collision with root package name */
    public static volatile HashMap f389977m = new HashMap();

    public static void A(h hVar, HashMap map, String str, long j16) {
        hVar.getClass();
        if (map.containsKey(str)) {
            ((List) map.get(str)).add(Long.valueOf(j16));
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(j16));
        map.put(str, arrayList);
    }

    public static void y(h hVar, g gVar, HashMap map) {
        int i16;
        hVar.getClass();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            List list = (List) ((Map.Entry) it.next()).getValue();
            for (int i17 = 0; i17 < list.size(); i17++) {
                gVar.f389963b += ((Long) list.get(i17)).longValue();
            }
            gVar.f389962a += list.size();
        }
        long j16 = gVar.f389963b;
        if (j16 <= 0 || (i16 = gVar.f389962a) <= 0) {
            return;
        }
        gVar.f389964c = j16 / i16;
    }

    public static void z(h hVar, String str) {
        hVar.getClass();
        for (Map.Entry entry : f389974j.entrySet()) {
            f fVar = (f) entry.getValue();
            if (fVar != null && fVar.f389958a >= 1) {
                long jE = fVar.f389960c;
                if (jE == 0) {
                    jE = uk.a.e((String) entry.getKey());
                }
                g0.INSTANCE.c(16577, str, Long.valueOf(jE), Long.valueOf(fVar.f389961d), Long.valueOf(fVar.f389959b), Integer.valueOf(fVar.f389958a), 0);
            }
        }
    }

    public void B(int i16, long j16, long j17, long j18, int i17, int i18, long j19, long j26, int i19, int i26) {
        IDKey iDKey;
        long j27;
        int i27;
        int i28;
        int i29;
        int i36;
        int i37;
        int i38;
        int i39;
        int i46;
        int i47;
        int i48;
        int i49;
        int i56;
        int i57;
        int i58;
        int i59;
        int i66;
        int i67;
        int i68;
        int i69;
        int i76;
        int i77;
        int i78;
        int i79;
        int i86;
        int i87;
        int i88;
        IDKey iDKey2 = new IDKey();
        iDKey2.SetID(971);
        iDKey2.SetKey(0);
        iDKey2.SetValue(1L);
        ArrayList arrayList = new ArrayList();
        arrayList.add(iDKey2);
        IDKey iDKey3 = new IDKey();
        iDKey3.SetID(971);
        iDKey3.SetValue(1L);
        arrayList.add(iDKey3);
        IDKey iDKey4 = new IDKey();
        iDKey4.SetID(971);
        iDKey4.SetValue(1L);
        arrayList.add(iDKey4);
        IDKey iDKey5 = new IDKey();
        iDKey5.SetID(971);
        iDKey5.SetValue(1L);
        arrayList.add(iDKey5);
        IDKey iDKey6 = new IDKey();
        iDKey6.SetID(971);
        iDKey6.SetValue(1L);
        arrayList.add(iDKey6);
        IDKey iDKey7 = new IDKey();
        iDKey7.SetID(971);
        iDKey7.SetValue(1L);
        arrayList.add(iDKey7);
        IDKey iDKey8 = new IDKey();
        iDKey8.SetID(971);
        iDKey8.SetValue(1L);
        arrayList.add(iDKey8);
        IDKey iDKey9 = new IDKey();
        iDKey9.SetID(971);
        iDKey9.SetValue(1L);
        arrayList.add(iDKey9);
        IDKey iDKey10 = new IDKey();
        IDKey iDKey11 = new IDKey();
        if (i17 > 0) {
            iDKey10.SetID(971);
            iDKey10.SetValue(1L);
            arrayList.add(iDKey10);
            iDKey11.SetID(971);
            iDKey11.SetValue(1L);
            arrayList.add(iDKey11);
        }
        IDKey iDKey12 = new IDKey();
        IDKey iDKey13 = new IDKey();
        if (i18 > 0) {
            iDKey12.SetID(971);
            iDKey = iDKey10;
            iDKey12.SetValue(1L);
            arrayList.add(iDKey12);
            iDKey13.SetID(971);
            iDKey13.SetValue(1L);
            arrayList.add(iDKey13);
        } else {
            iDKey = iDKey10;
        }
        if (i16 == 0) {
            iDKey3.SetKey(1);
            iDKey4.SetKey(2);
            iDKey5.SetKey((0 > j16 || j16 > 3) ? (3 >= j16 || j16 > 6) ? (6 >= j16 || j16 > 10) ? (10 >= j16 || j16 > 15) ? (15 >= j16 || j16 > 20) ? 8 : 7 : 6 : 5 : 4 : 3);
            iDKey6.SetKey(11);
            iDKey7.SetKey((0 > j17 || j17 > 6) ? (6 >= j17 || j17 > 10) ? (10 >= j17 || j17 > 15) ? (15 >= j17 || j17 > 20) ? (20 >= j17 || j17 > 30) ? (30 >= j17 || j17 > 40) ? (40 >= j17 || j17 > 50) ? 19 : 18 : 17 : 16 : 15 : 14 : 13 : 12);
            iDKey8.SetKey(22);
            iDKey9.SetKey((0 > j18 || j18 > 20) ? (20 >= j18 || j18 > 30) ? (30 >= j18 || j18 > 40) ? (40 >= j18 || j18 > 50) ? (50 >= j18 || j18 > 60) ? (60 >= j18 || j18 > 70) ? (70 >= j18 || j18 > 80) ? (80 >= j18 || j18 > 90) ? (90 >= j18 || j18 > 100) ? (100 >= j18 || j18 > 110) ? (110 >= j18 || j18 > 120) ? (120 >= j18 || j18 > 130) ? (130 >= j18 || j18 > 140) ? (140 >= j18 || j18 > 150) ? (150 >= j18 || j18 > 200) ? 38 : 37 : 36 : 35 : 34 : 33 : 32 : 31 : 30 : 29 : 28 : 27 : 26 : 25 : 24 : 23);
            if (i17 > 0) {
                iDKey.SetKey(41);
                if (i17 == 0) {
                    i88 = 42;
                } else if (1 <= i17 && i17 <= 3) {
                    i88 = 43;
                } else if (4 <= i17 && i17 <= 6) {
                    i88 = 44;
                } else if (7 <= i17 && i17 <= 10) {
                    i88 = 45;
                } else if (11 > i17 || i17 > 15) {
                    if (15 < i17) {
                        i86 = 20;
                        if (i17 <= 20) {
                            i88 = 47;
                        }
                    } else {
                        i86 = 20;
                    }
                    if (i86 < i17) {
                        i87 = 40;
                        if (i17 <= 40) {
                            i88 = 48;
                        }
                    } else {
                        i87 = 40;
                    }
                    i88 = (i87 >= i17 || i17 > 60) ? (60 >= i17 || i17 > 100) ? 51 : 50 : 49;
                } else {
                    i88 = 46;
                }
                iDKey11.SetKey(i88);
            }
            if (i18 > 0) {
                iDKey12.SetKey(124);
                if (i18 == 0) {
                    i78 = 125;
                } else {
                    if (i18 < 0 || i18 > 10) {
                        if (10 <= i18) {
                            i76 = 20;
                            if (i18 <= 20) {
                                i79 = 127;
                            }
                        } else {
                            i76 = 20;
                        }
                        if (i76 <= i18) {
                            i77 = 40;
                            if (i18 <= 40) {
                                i79 = 128;
                            }
                        } else {
                            i77 = 40;
                        }
                        if (i77 > i18 || i18 > 60) {
                            if (60 < i18 && i18 <= 100) {
                                i79 = 130;
                            } else if (100 < i18 && i18 <= 150) {
                                i78 = 131;
                            } else if (150 >= i18 || i18 > 200) {
                                i78 = (200 >= i18 || i18 > 500) ? 134 : 133;
                            } else {
                                i79 = 132;
                            }
                            i78 = i79;
                        } else {
                            i79 = 129;
                        }
                    } else {
                        i79 = 126;
                    }
                    i78 = i79;
                }
                iDKey13.SetKey(i78);
            }
            i29 = i19;
            i28 = 200;
        } else {
            IDKey iDKey14 = iDKey;
            iDKey3.SetKey(59);
            iDKey4.SetKey(60);
            iDKey5.SetKey((0 >= j16 || j16 > 3) ? (3 >= j16 || j16 > 6) ? (6 >= j16 || j16 > 10) ? (10 >= j16 || j16 > 15) ? (15 >= j16 || j16 > 20) ? 66 : 65 : 64 : 63 : 62 : 61);
            iDKey6.SetKey(69);
            iDKey7.SetKey((0 > j17 || j17 > 6) ? (6 >= j17 || j17 > 10) ? (10 >= j17 || j17 > 15) ? (15 >= j17 || j17 > 20) ? (20 >= j17 || j17 > 30) ? (30 >= j17 || j17 > 40) ? (40 >= j17 || j17 > 50) ? 77 : 76 : 75 : 74 : 73 : 72 : 71 : 70);
            iDKey8.SetKey(80);
            if (0 <= j18 && j18 <= 20) {
                i27 = 81;
            } else if (20 < j18 && j18 <= 30) {
                i27 = 82;
            } else if (30 < j18 && j18 <= 40) {
                i27 = 83;
            } else if (40 < j18 && j18 <= 50) {
                i27 = 84;
            } else if (50 < j18 && j18 <= 60) {
                i27 = 85;
            } else if (60 >= j18 || j18 > 70) {
                if (70 < j18) {
                    j27 = 80;
                    if (j18 <= 80) {
                        i27 = 87;
                    }
                } else {
                    j27 = 80;
                }
                i27 = (j27 >= j18 || j18 > 90) ? (90 >= j18 || j18 > 100) ? (100 >= j18 || j18 > 110) ? (110 >= j18 || j18 > 120) ? (120 >= j18 || j18 > 130) ? (130 >= j18 || j18 > 140) ? (140 >= j18 || j18 > 150) ? (150 >= j18 || j18 > 200) ? 96 : 95 : 94 : 93 : 92 : 91 : 90 : 89 : 88;
            } else {
                i27 = 86;
            }
            iDKey9.SetKey(i27);
            if (i17 > 0) {
                iDKey14.SetKey(98);
                if (i17 == 0) {
                    i49 = 99;
                } else if (1 <= i17 && i17 <= 3) {
                    i49 = 100;
                } else if (4 <= i17 && i17 <= 6) {
                    i49 = 101;
                } else if (7 > i17 || i17 > 10) {
                    if (11 <= i17) {
                        i46 = 15;
                        if (i17 <= 15) {
                            i49 = 103;
                        }
                    } else {
                        i46 = 15;
                    }
                    if (i46 < i17) {
                        i47 = 20;
                        if (i17 <= 20) {
                            i49 = 104;
                        }
                    } else {
                        i47 = 20;
                    }
                    if (i47 < i17) {
                        i48 = 40;
                        if (i17 <= 40) {
                            i49 = 105;
                        }
                    } else {
                        i48 = 40;
                    }
                    i49 = (i48 >= i17 || i17 > 60) ? (60 >= i17 || i17 > 100) ? 108 : 107 : 106;
                } else {
                    i49 = 102;
                }
                iDKey11.SetKey(i49);
            }
            if (i18 > 0) {
                iDKey12.SetKey(139);
                if (i18 == 0) {
                    i39 = 140;
                } else {
                    if (i18 < 0 || i18 > 10) {
                        if (10 <= i18) {
                            i36 = 20;
                            if (i18 <= 20) {
                                i38 = TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS;
                            }
                        } else {
                            i36 = 20;
                        }
                        if (i36 <= i18) {
                            i37 = 40;
                            if (i18 <= 40) {
                                i38 = TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER;
                            }
                        } else {
                            i37 = 40;
                        }
                        if (i37 <= i18 && i18 <= 60) {
                            i38 = 144;
                        } else if (60 < i18 && i18 <= 100) {
                            i38 = 145;
                            i28 = 200;
                            iDKey13.SetKey(i38);
                        } else if (100 >= i18 || i18 > 150) {
                            i28 = 200;
                            i38 = (150 >= i18 || i18 > 200) ? (200 >= i18 || i18 > 500) ? u1.CTRL_INDEX : 148 : 147;
                            iDKey13.SetKey(i38);
                        } else {
                            i39 = 146;
                        }
                    } else {
                        i38 = 141;
                    }
                    i28 = 200;
                    iDKey13.SetKey(i38);
                }
                i38 = i39;
                i28 = 200;
                iDKey13.SetKey(i38);
            } else {
                i28 = 200;
            }
            if (j19 > 0 && j26 > 0) {
                IDKey iDKey15 = new IDKey();
                iDKey15.SetID(971);
                iDKey15.SetValue(1L);
                iDKey15.SetKey(ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS);
                arrayList.add(iDKey15);
                IDKey iDKey16 = new IDKey();
                iDKey16.SetID(971);
                iDKey16.SetValue(1L);
                iDKey16.SetKey((0 > j19 || j19 > 10485760) ? (10485760 >= j19 || j19 > 20971520) ? (20971520 >= j19 || j19 > 31457280) ? (31457280 >= j19 || j19 > 41943040) ? (41943040 >= j19 || j19 > 52428800) ? (52428800 >= j19 || j19 > 62914560) ? (62914560 >= j19 || j19 > 73400320) ? (73400320 >= j19 || j19 > 94371840) ? (94371840 >= j19 || j19 > 115343360) ? 163 : 162 : 161 : 160 : e0.CTRL_INDEX : 158 : 157 : 156 : 155 : 154);
                arrayList.add(iDKey16);
                IDKey iDKey17 = new IDKey();
                iDKey17.SetID(971);
                iDKey17.SetValue(1L);
                iDKey17.SetKey((0 > j26 || j26 > 10485760) ? (10485760 >= j26 || j26 > 20971520) ? (20971520 >= j26 || j26 > 31457280) ? (31457280 >= j26 || j26 > 41943040) ? (41943040 >= j26 || j26 > 52428800) ? (52428800 >= j26 || j26 > 62914560) ? (62914560 >= j26 || j26 > 73400320) ? (73400320 >= j26 || j26 > 94371840) ? (94371840 >= j26 || j26 > 115343360) ? 178 : 177 : 176 : 175 : 174 : t.CTRL_INDEX : 172 : 171 : 170 : r.CTRL_INDEX);
                arrayList.add(iDKey17);
            }
            i29 = i19;
        }
        if (i29 > 0) {
            IDKey iDKey18 = new IDKey();
            iDKey18.SetID(971);
            iDKey18.SetValue(1L);
            iDKey18.SetKey(181);
            arrayList.add(iDKey18);
            IDKey iDKey19 = new IDKey();
            iDKey19.SetID(971);
            iDKey19.SetValue(1L);
            if (1 <= i29 && i29 <= 3) {
                i69 = 182;
            } else if (4 <= i29 && i29 <= 6) {
                i69 = 183;
            } else if (7 > i29 || i29 > 10) {
                if (11 <= i29) {
                    i66 = 15;
                    if (i29 <= 15) {
                        i69 = 185;
                    }
                } else {
                    i66 = 15;
                }
                if (i66 < i29) {
                    i67 = 20;
                    if (i29 <= 20) {
                        i69 = 186;
                    }
                } else {
                    i67 = 20;
                }
                if (i67 < i29) {
                    i68 = 40;
                    if (i29 <= 40) {
                        i69 = 187;
                    }
                } else {
                    i68 = 40;
                }
                i69 = (i68 >= i29 || i29 > 60) ? (60 >= i29 || i29 > 100) ? 190 : 189 : 188;
            } else {
                i69 = 184;
            }
            iDKey19.SetKey(i69);
            arrayList.add(iDKey19);
        }
        if (i26 > 0) {
            IDKey iDKey20 = new IDKey();
            IDKey iDKey21 = new IDKey();
            iDKey20.SetID(971);
            iDKey20.SetValue(1L);
            iDKey20.SetKey(193);
            arrayList.add(iDKey20);
            iDKey21.SetID(971);
            iDKey21.SetValue(1L);
            if (1 <= i26 && i26 <= 3) {
                i59 = 194;
            } else if (4 <= i26 && i26 <= 6) {
                i59 = 195;
            } else if (7 > i26 || i26 > 10) {
                if (11 <= i26) {
                    i56 = 15;
                    if (i26 <= 15) {
                        i59 = 197;
                    }
                } else {
                    i56 = 15;
                }
                if (i56 < i26) {
                    i57 = 20;
                    if (i26 <= 20) {
                        i59 = b1.CTRL_INDEX;
                    }
                } else {
                    i57 = 20;
                }
                if (i57 < i26) {
                    i58 = 40;
                    if (i26 <= 40) {
                        i59 = 199;
                    }
                } else {
                    i58 = 40;
                }
                i59 = (i58 >= i26 || i26 > 60) ? (60 >= i26 || i26 > 100) ? 202 : 201 : i28;
            } else {
                i59 = 196;
            }
            iDKey21.SetKey(i59);
            arrayList.add(iDKey21);
        }
        g0.INSTANCE.j(arrayList, true, false);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IDKey iDKey22 = (IDKey) it.next();
            iDKey22.GetKey();
            iDKey22.GetValue();
        }
        int i89 = uk.b.f373543a;
    }

    public void C(int i16) {
        IDKey iDKey = new IDKey();
        iDKey.SetID(j31.e.CTRL_INDEX);
        iDKey.SetKey(118);
        iDKey.SetValue(1L);
        IDKey iDKey2 = new IDKey();
        iDKey2.SetID(j31.e.CTRL_INDEX);
        iDKey2.SetKey(a.a(i16));
        iDKey2.SetValue(1L);
        ArrayList arrayList = new ArrayList();
        arrayList.add(iDKey);
        arrayList.add(iDKey2);
        g0.INSTANCE.j(arrayList, true, false);
        a.b(arrayList);
    }

    public void D(int i16) {
        ArrayList arrayList = new ArrayList();
        IDKey iDKey = new IDKey();
        iDKey.SetID(j31.e.CTRL_INDEX);
        iDKey.SetKey(0);
        iDKey.SetValue(1L);
        IDKey iDKey2 = new IDKey();
        iDKey2.SetID(j31.e.CTRL_INDEX);
        iDKey2.SetKey(2);
        iDKey2.SetValue(1L);
        arrayList.add(iDKey);
        arrayList.add(iDKey2);
        g0.INSTANCE.j(arrayList, true, false);
    }

    public void E(String str, String str2, long j16, long j17, long j18, boolean z16, String str3, long j19, long j26, long j27) {
        iv4.a.a(new d(this, str, str2, j16, j17, j18, z16, str3, j27, j26, j19));
    }
}
