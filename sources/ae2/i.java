package ae2;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.trtc.TXChorusMusicPlayer;
import java.util.regex.Pattern;
import wq4.my3;
import wq4.nz3;
import wq4.oz3;
import wq4.pz3;
import wq4.sq1;
import wq4.uq1;
import wq4.vq1;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final sq1 f2627a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2628b;

    /* renamed from: c, reason: collision with root package name */
    public final pz3 f2629c;

    /* renamed from: d, reason: collision with root package name */
    public final oz3 f2630d;

    /* renamed from: e, reason: collision with root package name */
    public final nz3 f2631e;

    /* renamed from: f, reason: collision with root package name */
    public final String f2632f;

    /* renamed from: g, reason: collision with root package name */
    public int f2633g;

    /* renamed from: h, reason: collision with root package name */
    public int f2634h;

    /* renamed from: i, reason: collision with root package name */
    public int f2635i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f2636j;

    /* renamed from: k, reason: collision with root package name */
    public h f2637k;

    /* renamed from: l, reason: collision with root package name */
    public final zd2.a f2638l;

    /* renamed from: m, reason: collision with root package name */
    public final zd2.a f2639m;

    /* renamed from: n, reason: collision with root package name */
    public final zd2.a f2640n;

    /* renamed from: o, reason: collision with root package name */
    public final zd2.a f2641o;

    /* renamed from: p, reason: collision with root package name */
    public final zd2.a f2642p;

    public i(sq1 songInfo, int i16, pz3 ktvState, oz3 ktvProgress, nz3 ktvNote, String actUniqueId, TXChorusMusicPlayer.TXChorusRole tXChorusRole) {
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        kotlin.jvm.internal.o.g(ktvState, "ktvState");
        kotlin.jvm.internal.o.g(ktvProgress, "ktvProgress");
        kotlin.jvm.internal.o.g(ktvNote, "ktvNote");
        kotlin.jvm.internal.o.g(actUniqueId, "actUniqueId");
        this.f2627a = songInfo;
        this.f2628b = i16;
        this.f2629c = ktvState;
        this.f2630d = ktvProgress;
        this.f2631e = ktvNote;
        this.f2632f = actUniqueId;
        this.f2638l = new zd2.a("bluetoothDuration");
        this.f2639m = new zd2.a("wiredDuration");
        this.f2640n = new zd2.a("soundcardDuration");
        this.f2641o = new zd2.a("speakerphoneDuration");
        this.f2642p = new zd2.a("eapiceDuration");
    }

    public final void a(sq1 sq1Var) {
        uq1 uq1Var;
        String str;
        String str2;
        uq1 uq1Var2;
        pz3 pz3Var = this.f2629c;
        String str3 = "";
        if (!kotlin.jvm.internal.o.b(pz3Var != null ? pz3Var.f407818e : null, sq1Var != null ? sq1Var.f410093e : null)) {
            String str4 = pz3Var != null ? pz3Var.f407819f : null;
            if (str4 == null) {
                str4 = "";
            }
            String str5 = pz3Var != null ? pz3Var.f407818e : null;
            if (str5 == null) {
                str5 = "";
            }
            String str6 = pz3Var != null ? pz3Var.f407817d : null;
            if (str6 == null) {
                str6 = "";
            }
            String str7 = pz3Var != null ? pz3Var.f407820g : null;
            if (str7 == null) {
                str7 = "";
            }
            this.f2637k = new h(str4, str5, str6, str7);
        }
        if (sq1Var != null) {
            if (pz3Var != null) {
                String str8 = sq1Var.f410103r;
                if (str8 == null) {
                    str8 = "";
                }
                pz3Var.f407819f = str8;
            }
            if (pz3Var != null) {
                String str9 = sq1Var.f410093e;
                if (str9 == null) {
                    str9 = "";
                }
                pz3Var.f407818e = str9;
            }
            if (pz3Var != null) {
                vq1 vq1Var = sq1Var.f410100o;
                if (vq1Var == null || (uq1Var2 = vq1Var.f412736d) == null || (str2 = uq1Var2.f411870d) == null) {
                    str2 = "";
                }
                pz3Var.f407817d = str2;
            }
            if (pz3Var == null) {
                return;
            }
            vq1 vq1Var2 = sq1Var.f410100o;
            if (vq1Var2 != null && (uq1Var = vq1Var2.f412736d) != null && (str = uq1Var.f411871e) != null) {
                str3 = str;
            }
            pz3Var.f407820g = str3;
        }
    }

    public final String b() {
        String str;
        synchronized (this.f2629c) {
            pz3 pz3Var = this.f2629c;
            str = pz3Var != null ? pz3Var.f407818e : null;
            if (str == null) {
                str = "";
            }
        }
        return str;
    }

    public final String c() {
        String str;
        synchronized (this.f2629c) {
            pz3 pz3Var = this.f2629c;
            str = pz3Var != null ? pz3Var.f407819f : null;
            if (str == null) {
                str = "";
            }
        }
        return str;
    }

    public final void d() {
        synchronized (this.f2629c) {
            pz3 pz3Var = this.f2629c;
            if (pz3Var != null) {
                pz3Var.f407825o = true;
            }
        }
        f();
    }

    public final void e(int i16) {
        g(i16);
        synchronized (this.f2629c) {
            pz3 pz3Var = this.f2629c;
            if (pz3Var != null) {
                pz3Var.f407825o = false;
            }
        }
    }

    public final void f() {
        zd2.a.b(this.f2641o, false, 1, null);
        zd2.a.b(this.f2642p, false, 1, null);
        zd2.a.b(this.f2639m, false, 1, null);
        zd2.a.b(this.f2638l, false, 1, null);
        zd2.a.b(this.f2640n, false, 1, null);
    }

    public final void g(int i16) {
        System.currentTimeMillis();
        if (i16 == 0) {
            this.f2641o.c();
            return;
        }
        if (i16 == 1) {
            this.f2642p.c();
            return;
        }
        if (i16 == 2) {
            this.f2639m.c();
        } else if (i16 == 3) {
            this.f2638l.c();
        } else {
            if (i16 != 4) {
                return;
            }
            this.f2640n.c();
        }
    }

    public final String h(pz3 pz3Var) {
        if (pz3Var == null) {
            return "";
        }
        int i16 = pz3Var.f407823m;
        Integer numValueOf = Integer.valueOf(pz3Var.f407829s);
        if (!(numValueOf.intValue() > 0)) {
            numValueOf = null;
        }
        int iIntValue = i16 / (numValueOf != null ? numValueOf.intValue() : 1);
        return iIntValue >= 95 ? "SSS" : iIntValue >= 90 ? "SS" : iIntValue >= 85 ? ExifInterface.LATITUDE_SOUTH : iIntValue >= 65 ? ExifInterface.GPS_MEASUREMENT_IN_PROGRESS : iIntValue >= 45 ? "B" : "C";
    }

    public final void i(my3 state, sq1 sq1Var) {
        String str;
        vq1 vq1Var;
        uq1 uq1Var;
        kotlin.jvm.internal.o.g(state, "state");
        synchronized (this.f2629c) {
            m2.j("LiveKTVSingerSEIData", "updateSingState " + state.ordinal() + " nextSongInfo: " + sq1Var, null);
            my3 my3Var = my3.LIVE_KTV_SING_STATE_ADVANCE;
            if (state != my3Var || sq1Var != null) {
                pz3 pz3Var = this.f2629c;
                if (pz3Var != null) {
                    pz3Var.f407822i = state.ordinal();
                }
                if (state == my3.LIVE_KTV_SING_STATE_END) {
                    pz3 pz3Var2 = this.f2629c;
                    if (pz3Var2 != null) {
                        pz3Var2.f407824n = h(pz3Var2);
                    }
                    pz3 pz3Var3 = this.f2629c;
                    if (pz3Var3 != null) {
                        if (sq1Var == null || (vq1Var = sq1Var.f410100o) == null || (uq1Var = vq1Var.f412736d) == null || (str = uq1Var.f411871e) == null) {
                            str = "";
                        }
                        pz3Var3.f407828r = str;
                    }
                }
                if (state == my3Var) {
                    a(sq1Var);
                }
            }
        }
    }

    public final void j(int i16, int i17, float f16, int i18) {
        synchronized (this.f2629c) {
            pz3 pz3Var = this.f2629c;
            if (pz3Var != null) {
                pz3Var.f407823m = i17;
            }
            if (pz3Var != null) {
                pz3Var.f407827q = i16;
            }
            if (pz3Var != null) {
                pz3Var.f407829s = i18;
            }
            boolean z16 = false;
            if (pz3Var != null && pz3Var.f407822i == 3) {
                z16 = true;
            }
            if (z16 && pz3Var != null) {
                pz3Var.f407824n = h(pz3Var);
            }
        }
    }

    public final void k(boolean z16) {
        int i16;
        synchronized (this.f2629c) {
            pz3 pz3Var = this.f2629c;
            if (pz3Var != null) {
                if (z16) {
                    int i17 = pz3Var.f407831u;
                    Pattern pattern = ah0.v.f3296a;
                    i16 = i17 | 1;
                } else {
                    int i18 = pz3Var.f407831u;
                    Pattern pattern2 = ah0.v.f3296a;
                    i16 = i18 & (-2);
                }
                pz3Var.f407831u = i16;
            }
        }
    }
}
