package ha3;

import ca3.h;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.appbrand.jsapi.audio.e0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import iv0.p;
import iv0.r;
import j61.b1;
import java.util.ArrayList;
import wq4.gg4;
import wq4.xd5;
import wq4.yd5;

/* loaded from: classes9.dex */
public class e implements h {

    /* renamed from: a */
    public final f f260260a = new f();

    /* renamed from: b */
    public final g f260261b = new g();

    /* renamed from: c */
    public final b f260262c = new b();

    /* renamed from: d */
    public p f260263d = null;

    public final void A(r rVar, long j16, long j17, long j18) {
        l lVar = new l();
        lVar.f66574a = new xd5();
        lVar.f66575b = new yd5();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/reportmusic";
        lVar.f66577d = 2718;
        o oVarA = lVar.a();
        xd5 xd5Var = (xd5) oVarA.f66620a.f66594a;
        gg4 gg4Var = new gg4();
        xd5Var.f414227d = gg4Var;
        p pVar = this.f260263d;
        if (pVar != null) {
            gg4Var.f399895d = pVar.f272604a;
            xd5Var.f414228e = pVar.f272605b;
            this.f260263d = null;
        }
        gg4Var.f399896e = j17 + "";
        xd5Var.f414227d.f399897f = j16 + "";
        c3.d(oVarA, new d(this), false);
    }

    public void y(r rVar, int i16, int i17) {
        int i18;
        boolean z16;
        boolean z17;
        int i19;
        int i26;
        int i27;
        int i28;
        b bVar = this.f260262c;
        bVar.getClass();
        IDKey iDKey = new IDKey();
        iDKey.SetID(com.tencent.mm.plugin.appbrand.jsapi.lab.h.CTRL_INDEX);
        iDKey.SetKey(3);
        iDKey.SetValue(1L);
        IDKey iDKey2 = new IDKey();
        iDKey2.SetID(com.tencent.mm.plugin.appbrand.jsapi.lab.h.CTRL_INDEX);
        int i29 = rVar.f272607d;
        m2.j("MicroMsg.Music.MusicPlayIdKeyReport", "getMusicPlayerErrIdKeyByMusicType, musicType:" + i29, null);
        if (i29 == 0) {
            i18 = 60;
        } else if (i29 != 1) {
            switch (i29) {
                case 4:
                    i18 = 62;
                    break;
                case 5:
                    i18 = 63;
                    break;
                case 6:
                    i18 = 64;
                    break;
                case 7:
                    i18 = 5;
                    break;
                case 8:
                    i18 = 65;
                    break;
                case 9:
                    i18 = 66;
                    break;
                default:
                    i18 = 6;
                    break;
            }
        } else {
            i18 = 61;
        }
        iDKey2.SetKey(i18);
        iDKey2.SetValue(1L);
        IDKey iDKey3 = new IDKey();
        iDKey3.SetID(com.tencent.mm.plugin.appbrand.jsapi.lab.h.CTRL_INDEX);
        if (i16 == -1) {
            iDKey3.SetKey(12);
        } else if (i16 == 6) {
            iDKey3.SetKey(46);
        } else if (i16 == -2) {
            iDKey3.SetKey(13);
        } else if (i16 == 5) {
            iDKey3.SetKey(16);
        } else if (i16 == 4) {
            iDKey3.SetKey(14);
        } else if (i16 == 20) {
            iDKey3.SetKey(11);
        } else if (i16 == 21) {
            iDKey3.SetKey(47);
        } else if (i16 == 19) {
            iDKey3.SetKey(190);
        }
        iDKey3.SetValue(1L);
        ArrayList arrayList = new ArrayList();
        IDKey iDKey4 = new IDKey();
        iDKey4.SetID(com.tencent.mm.plugin.appbrand.jsapi.lab.h.CTRL_INDEX);
        iDKey4.SetValue(1L);
        if (i16 != 19 && (bVar.a() == null || !bVar.a().contains("text/html"))) {
            if (i16 == 21) {
                int i36 = rVar.f272607d;
                m2.j("MicroMsg.Music.MusicPlayIdKeyReport", "getMusicPlayerPlayErrIdKeyByMusicType, musicType:" + i36, null);
                if (i36 == 0) {
                    i28 = e0.CTRL_INDEX;
                } else if (i36 == 1) {
                    i28 = 160;
                } else if (i36 != 4) {
                    switch (i36) {
                        case 6:
                            i28 = 162;
                            break;
                        case 7:
                            i28 = 163;
                            break;
                        case 8:
                            i28 = 164;
                            break;
                        case 9:
                            i28 = 165;
                            break;
                        default:
                            i28 = 188;
                            break;
                    }
                } else {
                    i28 = 161;
                }
                iDKey4.SetKey(i28);
                arrayList.add(iDKey4);
            } else if (i16 == -1 || i16 == 6 || i16 == -2 || i16 == 5 || i16 == 4) {
                int i37 = rVar.f272607d;
                m2.j("MicroMsg.Music.MusicPlayIdKeyReport", "getMusicPlayerNetworkErrIdKeyByMusicType, musicType:" + i37, null);
                if (i37 == 0) {
                    i27 = 151;
                } else if (i37 == 1) {
                    i27 = 152;
                } else if (i37 != 4) {
                    switch (i37) {
                        case 6:
                            i27 = 154;
                            break;
                        case 7:
                            i27 = 155;
                            break;
                        case 8:
                            i27 = 156;
                            break;
                        case 9:
                            i27 = 157;
                            break;
                        default:
                            i27 = 188;
                            break;
                    }
                } else {
                    i27 = ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS;
                }
                iDKey4.SetKey(i27);
                arrayList.add(iDKey4);
            }
        }
        arrayList.add(iDKey);
        arrayList.add(iDKey2);
        arrayList.add(iDKey3);
        m2.j("MicroMsg.Music.MusicPlayerReportImpl", "hasStatForHttpErr:%b, hasStatForUrlErr:%b, hasStatForNetworkErr:%b, hasStatForHttpRangeErr:%b, hasStatDownloadExceptionErr:%b", Boolean.valueOf(bVar.f260245a), Boolean.valueOf(bVar.f260247c), Boolean.valueOf(bVar.f260250f), Boolean.valueOf(bVar.f260246b), Boolean.valueOf(bVar.f260248d));
        if (i16 == -1 && !bVar.f260245a) {
            bVar.f260245a = true;
            ba3.d dVar = bVar.f260254j;
            int i38 = dVar != null ? dVar.f13921o : 0;
            if (i38 == 403) {
                IDKey iDKey5 = new IDKey();
                iDKey5.SetID(com.tencent.mm.plugin.appbrand.jsapi.lab.h.CTRL_INDEX);
                iDKey5.SetValue(1L);
                iDKey5.SetKey(a.b(700));
                arrayList.add(iDKey5);
            }
            g0 g0Var = g0.INSTANCE;
            g0Var.j(arrayList, true, false);
            g0Var.c(14777, 0, Integer.valueOf(rVar.f272607d), 1, Integer.valueOf(i16), Integer.valueOf(i38), 0);
        }
        if (i16 == 6 && !bVar.f260246b) {
            bVar.f260246b = true;
            g0 g0Var2 = g0.INSTANCE;
            g0Var2.j(arrayList, true, false);
            g0Var2.c(14777, 0, Integer.valueOf(rVar.f272607d), 1, Integer.valueOf(i16), 0, 0);
        }
        if (i16 == -2 && !bVar.f260247c) {
            bVar.f260247c = true;
            g0 g0Var3 = g0.INSTANCE;
            g0Var3.j(arrayList, true, false);
            g0Var3.c(14777, 0, Integer.valueOf(rVar.f272607d), 1, Integer.valueOf(i16), 0, 0);
        }
        if (i16 == 5 && !bVar.f260248d) {
            bVar.f260248d = true;
            g0 g0Var4 = g0.INSTANCE;
            g0Var4.j(arrayList, true, false);
            ba3.d dVar2 = bVar.f260254j;
            g0Var4.c(14777, 0, Integer.valueOf(rVar.f272607d), 1, Integer.valueOf(i16), 0, Integer.valueOf(dVar2 != null ? dVar2.f13922p : 0));
        }
        if (i16 == 19 && !bVar.f260249e) {
            bVar.f260249e = true;
            g0 g0Var5 = g0.INSTANCE;
            g0Var5.j(arrayList, true, false);
            g0Var5.c(14777, 0, Integer.valueOf(rVar.f272607d), 1, Integer.valueOf(i16), 0, 0);
        }
        if (i16 == 4 && !bVar.f260250f) {
            bVar.f260250f = true;
            g0 g0Var6 = g0.INSTANCE;
            g0Var6.j(arrayList, true, false);
            g0Var6.c(14777, 0, Integer.valueOf(rVar.f272607d), 1, Integer.valueOf(i16), 0, 0);
        }
        if (i16 != 20 || bVar.f260251g) {
            z16 = true;
        } else {
            z16 = true;
            bVar.f260251g = true;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(iDKey3);
            g0.INSTANCE.j(arrayList2, true, false);
        }
        if (i16 == 21 && !bVar.f260252h && bVar.f260251g) {
            bVar.f260252h = z16;
            if (bVar.a() == null || !bVar.a().contains("text/html")) {
                IDKey iDKey6 = new IDKey();
                iDKey6.SetID(com.tencent.mm.plugin.appbrand.jsapi.lab.h.CTRL_INDEX);
                iDKey6.SetValue(1L);
                iDKey6.SetKey(a.b(i17));
                arrayList.add(iDKey6);
                switch (i17) {
                    case 704:
                    case 705:
                    case 706:
                        z17 = true;
                        break;
                    default:
                        z17 = false;
                        break;
                }
                if (z17) {
                    IDKey iDKey7 = new IDKey();
                    iDKey7.SetID(com.tencent.mm.plugin.appbrand.jsapi.lab.h.CTRL_INDEX);
                    iDKey7.SetValue(1L);
                    int i39 = rVar.f272607d;
                    m2.j("MicroMsg.Music.MusicPlayIdKeyReport", "getMusicPlayerDecodeErrIdKeyByMusicType, musicType:" + i39, null);
                    if (i39 == 0) {
                        i26 = 194;
                    } else if (i39 == 1) {
                        i26 = 195;
                    } else if (i39 != 4) {
                        switch (i39) {
                            case 6:
                                i26 = 197;
                                break;
                            case 7:
                                i26 = b1.CTRL_INDEX;
                                break;
                            case 8:
                                i26 = 199;
                                break;
                            case 9:
                                i26 = 200;
                                break;
                            default:
                                i26 = 188;
                                break;
                        }
                    } else {
                        i26 = 196;
                    }
                    iDKey7.SetKey(i26);
                    arrayList.add(iDKey7);
                }
                i19 = i17;
            } else {
                IDKey iDKey8 = new IDKey();
                iDKey8.SetID(com.tencent.mm.plugin.appbrand.jsapi.lab.h.CTRL_INDEX);
                iDKey8.SetValue(1L);
                i19 = 701;
                iDKey8.SetKey(a.b(701));
                arrayList.add(iDKey8);
            }
            g0 g0Var7 = g0.INSTANCE;
            g0Var7.j(arrayList, true, false);
            g0Var7.c(14777, 0, Integer.valueOf(rVar.f272607d), 0, Integer.valueOf(i16), Integer.valueOf(i19), 0);
        }
    }

    public void z() {
        b bVar = this.f260262c;
        bVar.getClass();
        m2.j("MicroMsg.Music.MusicPlayerReportImpl", "initIdKeyStatDataForMusicPlayer", null);
        bVar.f260245a = false;
        bVar.f260246b = false;
        bVar.f260247c = false;
        bVar.f260248d = false;
        bVar.f260249e = false;
        bVar.f260250f = false;
        bVar.f260251g = false;
        bVar.f260252h = false;
        bVar.f260253i = false;
    }
}
