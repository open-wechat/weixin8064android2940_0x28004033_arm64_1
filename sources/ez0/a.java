package ez0;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes10.dex */
public class a {

    /* renamed from: e */
    public static final int f224611e = c.d("ftyp");

    /* renamed from: f */
    public static final int f224612f;

    /* renamed from: g */
    public static final int f224613g;

    /* renamed from: h */
    public static final int f224614h;

    /* renamed from: i */
    public static final int f224615i;

    /* renamed from: j */
    public static final int f224616j;

    /* renamed from: k */
    public static final int f224617k;

    /* renamed from: l */
    public static final int f224618l;

    /* renamed from: m */
    public static final int f224619m;

    /* renamed from: n */
    public static final int f224620n;

    /* renamed from: o */
    public static final int f224621o;

    /* renamed from: p */
    public static final int f224622p;

    /* renamed from: q */
    public static final int f224623q;

    /* renamed from: r */
    public static final int f224624r;

    /* renamed from: s */
    public static final int f224625s;

    /* renamed from: t */
    public static final int f224626t;

    /* renamed from: u */
    public static final int f224627u;

    /* renamed from: v */
    public static final int f224628v;

    /* renamed from: a */
    public final int f224629a;

    /* renamed from: b */
    public final long f224630b;

    /* renamed from: c */
    public final int f224631c;

    /* renamed from: d */
    public final long f224632d;

    static {
        c.d("avc1");
        c.d("avc3");
        c.d("hvc1");
        c.d("hev1");
        c.d("s263");
        c.d("d263");
        c.d("mdat");
        c.d("mp4a");
        c.d("wave");
        c.d("ac-3");
        c.d("dac3");
        c.d("ec-3");
        c.d("dec3");
        c.d("dtsc");
        c.d("dtsh");
        c.d("dtsl");
        c.d("dtse");
        c.d("ddts");
        c.d("tfdt");
        c.d("tfhd");
        c.d("trex");
        c.d("trun");
        c.d("sidx");
        f224612f = c.d("moov");
        f224613g = c.d("mvhd");
        f224614h = c.d("trak");
        f224615i = c.d("mdia");
        f224616j = c.d("minf");
        f224617k = c.d("stbl");
        c.d("avcC");
        c.d("hvcC");
        c.d("esds");
        c.d("moof");
        c.d("traf");
        c.d("mvex");
        c.d("tkhd");
        f224618l = c.d("edts");
        f224619m = c.d("elst");
        f224620n = c.d("mdhd");
        f224621o = c.d("hdlr");
        c.d("stsd");
        c.d("pssh");
        c.d("sinf");
        c.d("schm");
        c.d("schi");
        c.d("tenc");
        c.d("encv");
        c.d("enca");
        c.d("frma");
        c.d("saiz");
        c.d("saio");
        c.d("uuid");
        c.d("senc");
        c.d("pasp");
        c.d("TTML");
        c.d("vmhd");
        c.d("mp4v");
        f224622p = c.d("stts");
        f224623q = c.d("stss");
        c.d("ctts");
        f224624r = c.d("stsc");
        f224625s = c.d("stsz");
        f224626t = c.d("stco");
        f224627u = c.d("co64");
        c.d("tx3g");
        c.d("wvtt");
        c.d("stpp");
        c.d("samr");
        c.d("sawb");
        f224628v = c.d("udta");
        c.d("meta");
        c.d("ilst");
        c.d("mean");
        c.d(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        c.d("data");
        c.d("----");
    }

    public a(int i16, long j16, int i17, long j17) {
        this.f224629a = i16;
        this.f224632d = j16;
        this.f224631c = i17;
        this.f224630b = j17;
    }

    public long a() {
        long j16 = this.f224630b;
        return j16 > 0 ? j16 : this.f224629a;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("Atom{atomSize=");
        sb6.append(this.f224629a);
        sb6.append(", atomLargeSize=");
        sb6.append(this.f224630b);
        sb6.append(", type=");
        int i16 = this.f224631c;
        sb6.append(new String(new byte[]{(byte) ((i16 >> 24) & 255), (byte) ((i16 >> 16) & 255), (byte) ((i16 >> 8) & 255), (byte) (i16 & 255)}));
        sb6.append(", beginPos=");
        sb6.append(this.f224632d);
        sb6.append('}');
        return sb6.toString();
    }
}
