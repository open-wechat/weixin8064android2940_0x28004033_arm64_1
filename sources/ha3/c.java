package ha3;

import bv4.n0;
import ca3.i;
import ca3.z;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.plugin.appbrand.jsapi.lab.h;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iv0.m;
import iv0.r;
import java.util.ArrayList;
import vz1.f2;
import yz.w;
import zz.y;

/* loaded from: classes9.dex */
public abstract class c {

    /* renamed from: a */
    public static boolean f260255a;

    /* renamed from: b */
    public static boolean f260256b;

    /* renamed from: c */
    public static int f260257c;

    /* renamed from: d */
    public static long f260258d;

    /* renamed from: e */
    public static ia3.a f260259e;

    public static void a(r rVar, boolean z16) {
        int i16;
        int i17;
        if (rVar == null) {
            m2.e("MicroMsg.Music.MusicReportUtil", "idKeyReportMusicPlayerSum music is null", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        IDKey iDKey = new IDKey();
        iDKey.SetID(h.CTRL_INDEX);
        iDKey.SetKey(0);
        iDKey.SetValue(1L);
        IDKey iDKey2 = new IDKey();
        iDKey2.SetID(h.CTRL_INDEX);
        iDKey2.SetValue(1L);
        IDKey iDKey3 = new IDKey();
        iDKey3.SetID(h.CTRL_INDEX);
        iDKey3.SetValue(1L);
        if (z16) {
            iDKey3.SetKey(10);
        } else {
            if (pa3.d.a(rVar)) {
                g0.INSTANCE.c(14174, 2, Integer.valueOf(rVar.f272607d));
                return;
            }
            if (pa3.d.b(rVar.f272607d)) {
                iDKey3.SetKey(2);
                int i18 = rVar.f272607d;
                m2.j("MicroMsg.Music.MusicPlayIdKeyReport", "getQQMusicPlayerSumidKeyByMusicType, musicType:" + i18, null);
                if (i18 == 0) {
                    i17 = 117;
                } else if (i18 != 1) {
                    switch (i18) {
                        case 4:
                            i17 = 119;
                            break;
                        case 5:
                            i17 = 120;
                            break;
                        case 6:
                            i17 = 121;
                            break;
                        case 7:
                            i17 = 122;
                            break;
                        case 8:
                            i17 = 123;
                            break;
                        case 9:
                            i17 = 124;
                            break;
                        case 10:
                            i17 = 125;
                            break;
                        case 11:
                            i17 = 126;
                            break;
                        default:
                            i17 = 127;
                            break;
                    }
                } else {
                    i17 = 118;
                }
                iDKey2.SetKey(i17);
                arrayList.add(iDKey2);
                g0.INSTANCE.c(14174, 1, Integer.valueOf(rVar.f272607d));
                if (ea3.d.a(rVar.Q)) {
                    IDKey iDKey4 = new IDKey();
                    iDKey4.SetID(h.CTRL_INDEX);
                    iDKey4.SetKey(216);
                    iDKey4.SetValue(1L);
                    arrayList.add(iDKey4);
                }
            } else {
                iDKey3.SetKey(1);
                int i19 = rVar.f272607d;
                m2.j("MicroMsg.Music.MusicPlayIdKeyReport", "getMusicPlayerSumidKeyByMusicType, musicType:" + i19, null);
                if (i19 == 0) {
                    i16 = 105;
                } else if (i19 != 1) {
                    switch (i19) {
                        case 4:
                            i16 = 107;
                            break;
                        case 5:
                            i16 = 108;
                            break;
                        case 6:
                            i16 = 109;
                            break;
                        case 7:
                            i16 = 110;
                            break;
                        case 8:
                            i16 = 111;
                            break;
                        case 9:
                            i16 = 112;
                            break;
                        default:
                            i16 = 113;
                            break;
                    }
                } else {
                    i16 = 106;
                }
                iDKey2.SetKey(i16);
                arrayList.add(iDKey2);
                g0.INSTANCE.c(14174, 0, Integer.valueOf(rVar.f272607d));
                if (ea3.d.a(rVar.Q)) {
                    IDKey iDKey5 = new IDKey();
                    iDKey5.SetID(h.CTRL_INDEX);
                    iDKey5.SetKey(215);
                    iDKey5.SetValue(1L);
                    arrayList.add(iDKey5);
                }
            }
        }
        arrayList.add(iDKey);
        arrayList.add(iDKey3);
        g0.INSTANCE.j(arrayList, true, false);
    }

    public static final void b(int i16, int i17) {
        ia3.a aVarZ = ((z) ((i) ka3.b.c(i.class))).z();
        if (aVarZ != null) {
            g0.INSTANCE.c(13232, aVarZ.field_musicId, aVarZ.field_songName, aVarZ.field_songAlbum, Integer.valueOf(aVarZ.field_songId), Integer.valueOf(i17), Integer.valueOf(i16), aVarZ.field_songSinger, aVarZ.field_appId);
        }
    }

    public static void c(int i16, ia3.a aVar) {
        if (aVar == null) {
            m2.e("MicroMsg.Music.MusicReportUtil", "kvReportMusicNotificationStat music is null, err", null);
        } else {
            m2.j("MicroMsg.Music.MusicReportUtil", "kvReportMusicNotificationStat scene:%d, action:%d, src:%s, title:%s, singer:%s", Integer.valueOf(aVar.field_musicType), Integer.valueOf(i16), aVar.field_songWifiUrl, aVar.field_songName, aVar.field_songSinger);
            g0.INSTANCE.c(15106, Integer.valueOf(aVar.field_musicType), Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis()), aVar.field_songWifiUrl, aVar.field_songName, aVar.field_songSinger);
        }
    }

    public static final synchronized void d() {
        if (f260259e != null) {
            if (f260258d > 0) {
                f260257c = (int) (f260257c + ((System.currentTimeMillis() - f260258d) / 1000));
                f260258d = 0L;
            }
            ia3.a aVar = f260259e;
            String str = aVar.field_musicId;
            String str2 = aVar.field_songSinger;
            g0 g0Var = g0.INSTANCE;
            Object[] objArr = new Object[11];
            ia3.a aVar2 = f260259e;
            objArr[0] = aVar2.field_musicId;
            int i16 = 1;
            objArr[1] = aVar2.field_songName;
            objArr[2] = aVar2.field_songAlbum;
            objArr[3] = Integer.valueOf(aVar2.field_songId);
            objArr[4] = 0;
            objArr[5] = Integer.valueOf(f260257c);
            objArr[6] = Integer.valueOf(f260255a ? 1 : 2);
            if (!f260256b) {
                i16 = 2;
            }
            objArr[7] = Integer.valueOf(i16);
            objArr[8] = 0;
            ia3.a aVar3 = f260259e;
            objArr[9] = aVar3.field_songSinger;
            objArr[10] = aVar3.field_appId;
            g0Var.c(13044, objArr);
        }
        f260259e = null;
        f260255a = false;
        f260256b = false;
        f260257c = 0;
        f260258d = 0L;
    }

    public static final void e(int i16) {
        ia3.a aVarZ = ((z) ((i) ka3.b.c(i.class))).z();
        if (aVarZ != null) {
            m2.j("MicroMsg.Music.MusicReportUtil", "ReportMusicPlayerShareStat ShareType:%d, MusicId:%s, MusicTitle:%s, Singer:%s, AppId:%s", Integer.valueOf(i16), aVarZ.field_musicId, aVarZ.field_songName, aVarZ.field_songSinger, aVarZ.field_appId);
            g0.INSTANCE.c(12836, Integer.valueOf(i16), aVarZ.field_musicId, aVarZ.field_songName, aVarZ.field_songSinger, aVarZ.field_appId);
        }
    }

    public static final void f(int i16, int i17, int i18) {
        ia3.a aVarZ = ((z) ((i) ka3.b.c(i.class))).z();
        if (aVarZ != null) {
            g0.INSTANCE.c(13042, Integer.valueOf(i16), Integer.valueOf(i17), aVarZ.field_musicId, aVarZ.field_songName, aVarZ.field_songAlbum, Integer.valueOf(aVarZ.field_songId), Integer.valueOf(i18), aVarZ.field_songSinger, aVarZ.field_appId);
        }
    }

    public static final void g(int i16) {
        r rVarB;
        if (i16 != 2 || (rVarB = m.b()) == null) {
            return;
        }
        y yVar = (y) n0.c(y.class);
        long jU = x8.U(rVarB.E, 0L);
        ((w) yVar).getClass();
        f2.d(jU, 1, 0, -1);
    }

    public static final void h(int i16) {
        r rVarB;
        if (i16 != 2 || (rVarB = m.b()) == null) {
            return;
        }
        y yVar = (y) n0.c(y.class);
        long jU = x8.U(rVarB.E, 0L);
        ((w) yVar).getClass();
        f2.d(jU, 0, 0, -1);
    }
}
