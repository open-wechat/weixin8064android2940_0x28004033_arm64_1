package k8;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import j9.d0;

/* loaded from: classes15.dex */
public abstract class c {
    public static final int A0;
    public static final int B0;
    public static final int C0;
    public static final int D0;
    public static final int E0;
    public static final int F0;
    public static final int G0;
    public static final int H0;
    public static final int I0;
    public static final int J0;
    public static final int K0;
    public static final int L0;
    public static final int M0;
    public static final int N0;
    public static final int O0;

    /* renamed from: l0, reason: collision with root package name */
    public static final int f286928l0;

    /* renamed from: m0, reason: collision with root package name */
    public static final int f286930m0;

    /* renamed from: n0, reason: collision with root package name */
    public static final int f286932n0;

    /* renamed from: o0, reason: collision with root package name */
    public static final int f286934o0;

    /* renamed from: p0, reason: collision with root package name */
    public static final int f286936p0;

    /* renamed from: q0, reason: collision with root package name */
    public static final int f286938q0;

    /* renamed from: r0, reason: collision with root package name */
    public static final int f286940r0;

    /* renamed from: s0, reason: collision with root package name */
    public static final int f286942s0;

    /* renamed from: t0, reason: collision with root package name */
    public static final int f286944t0;

    /* renamed from: u0, reason: collision with root package name */
    public static final int f286946u0;

    /* renamed from: v0, reason: collision with root package name */
    public static final int f286948v0;

    /* renamed from: w0, reason: collision with root package name */
    public static final int f286950w0;

    /* renamed from: x0, reason: collision with root package name */
    public static final int f286952x0;

    /* renamed from: y0, reason: collision with root package name */
    public static final int f286954y0;

    /* renamed from: z0, reason: collision with root package name */
    public static final int f286956z0;

    /* renamed from: a, reason: collision with root package name */
    public final int f286957a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f286907b = d0.f("ftyp");

    /* renamed from: c, reason: collision with root package name */
    public static final int f286909c = d0.f("avc1");

    /* renamed from: d, reason: collision with root package name */
    public static final int f286911d = d0.f("avc3");

    /* renamed from: e, reason: collision with root package name */
    public static final int f286913e = d0.f("hvc1");

    /* renamed from: f, reason: collision with root package name */
    public static final int f286915f = d0.f("hev1");

    /* renamed from: g, reason: collision with root package name */
    public static final int f286917g = d0.f("s263");

    /* renamed from: h, reason: collision with root package name */
    public static final int f286919h = d0.f("d263");

    /* renamed from: i, reason: collision with root package name */
    public static final int f286921i = d0.f("mdat");

    /* renamed from: j, reason: collision with root package name */
    public static final int f286923j = d0.f("mp4a");

    /* renamed from: k, reason: collision with root package name */
    public static final int f286925k = d0.f(".mp3");

    /* renamed from: l, reason: collision with root package name */
    public static final int f286927l = d0.f("wave");

    /* renamed from: m, reason: collision with root package name */
    public static final int f286929m = d0.f("lpcm");

    /* renamed from: n, reason: collision with root package name */
    public static final int f286931n = d0.f("sowt");

    /* renamed from: o, reason: collision with root package name */
    public static final int f286933o = d0.f("ac-3");

    /* renamed from: p, reason: collision with root package name */
    public static final int f286935p = d0.f("dac3");

    /* renamed from: q, reason: collision with root package name */
    public static final int f286937q = d0.f("ec-3");

    /* renamed from: r, reason: collision with root package name */
    public static final int f286939r = d0.f("dec3");

    /* renamed from: s, reason: collision with root package name */
    public static final int f286941s = d0.f("dtsc");

    /* renamed from: t, reason: collision with root package name */
    public static final int f286943t = d0.f("dtsh");

    /* renamed from: u, reason: collision with root package name */
    public static final int f286945u = d0.f("dtsl");

    /* renamed from: v, reason: collision with root package name */
    public static final int f286947v = d0.f("dtse");

    /* renamed from: w, reason: collision with root package name */
    public static final int f286949w = d0.f("ddts");

    /* renamed from: x, reason: collision with root package name */
    public static final int f286951x = d0.f("tfdt");

    /* renamed from: y, reason: collision with root package name */
    public static final int f286953y = d0.f("tfhd");

    /* renamed from: z, reason: collision with root package name */
    public static final int f286955z = d0.f("trex");
    public static final int A = d0.f("trun");
    public static final int B = d0.f("sidx");
    public static final int C = d0.f("moov");
    public static final int D = d0.f("mvhd");
    public static final int E = d0.f("trak");
    public static final int F = d0.f("mdia");
    public static final int G = d0.f("minf");
    public static final int H = d0.f("stbl");
    public static final int I = d0.f("avcC");

    /* renamed from: J, reason: collision with root package name */
    public static final int f286905J = d0.f("hvcC");
    public static final int K = d0.f("esds");
    public static final int L = d0.f("moof");
    public static final int M = d0.f("traf");
    public static final int N = d0.f("mvex");
    public static final int O = d0.f("mehd");
    public static final int P = d0.f("tkhd");
    public static final int Q = d0.f("edts");
    public static final int R = d0.f("elst");
    public static final int S = d0.f("mdhd");
    public static final int T = d0.f("hdlr");
    public static final int U = d0.f("stsd");
    public static final int V = d0.f("pssh");
    public static final int W = d0.f("sinf");
    public static final int X = d0.f("schm");
    public static final int Y = d0.f("schi");
    public static final int Z = d0.f("tenc");

    /* renamed from: a0, reason: collision with root package name */
    public static final int f286906a0 = d0.f("encv");

    /* renamed from: b0, reason: collision with root package name */
    public static final int f286908b0 = d0.f("enca");

    /* renamed from: c0, reason: collision with root package name */
    public static final int f286910c0 = d0.f("frma");

    /* renamed from: d0, reason: collision with root package name */
    public static final int f286912d0 = d0.f("saiz");

    /* renamed from: e0, reason: collision with root package name */
    public static final int f286914e0 = d0.f("saio");

    /* renamed from: f0, reason: collision with root package name */
    public static final int f286916f0 = d0.f("sbgp");

    /* renamed from: g0, reason: collision with root package name */
    public static final int f286918g0 = d0.f("sgpd");

    /* renamed from: h0, reason: collision with root package name */
    public static final int f286920h0 = d0.f("uuid");

    /* renamed from: i0, reason: collision with root package name */
    public static final int f286922i0 = d0.f("senc");

    /* renamed from: j0, reason: collision with root package name */
    public static final int f286924j0 = d0.f("pasp");

    /* renamed from: k0, reason: collision with root package name */
    public static final int f286926k0 = d0.f("TTML");

    static {
        d0.f("vmhd");
        f286928l0 = d0.f("mp4v");
        f286930m0 = d0.f("stts");
        f286932n0 = d0.f("stss");
        f286934o0 = d0.f("ctts");
        f286936p0 = d0.f("stsc");
        f286938q0 = d0.f("stsz");
        f286940r0 = d0.f("stz2");
        f286942s0 = d0.f("stco");
        f286944t0 = d0.f("co64");
        f286946u0 = d0.f("tx3g");
        f286948v0 = d0.f("wvtt");
        f286950w0 = d0.f("stpp");
        f286952x0 = d0.f("c608");
        f286954y0 = d0.f("samr");
        f286956z0 = d0.f("sawb");
        A0 = d0.f("udta");
        B0 = d0.f("meta");
        C0 = d0.f("ilst");
        D0 = d0.f("mean");
        E0 = d0.f(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        F0 = d0.f("data");
        G0 = d0.f("emsg");
        H0 = d0.f("st3d");
        I0 = d0.f("sv3d");
        J0 = d0.f("proj");
        K0 = d0.f("vp08");
        L0 = d0.f("vp09");
        M0 = d0.f("vpcC");
        N0 = d0.f("camm");
        O0 = d0.f("alac");
    }

    public c(int i16) {
        this.f286957a = i16;
    }

    public static String a(int i16) {
        return "" + ((char) ((i16 >> 24) & 255)) + ((char) ((i16 >> 16) & 255)) + ((char) ((i16 >> 8) & 255)) + ((char) (i16 & 255));
    }

    public String toString() {
        return a(this.f286957a);
    }
}
