package k8;

import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import j9.d0;

/* loaded from: classes15.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final int f287021a = d0.f("nam");

    /* renamed from: b, reason: collision with root package name */
    public static final int f287022b = d0.f("trk");

    /* renamed from: c, reason: collision with root package name */
    public static final int f287023c = d0.f("cmt");

    /* renamed from: d, reason: collision with root package name */
    public static final int f287024d = d0.f("day");

    /* renamed from: e, reason: collision with root package name */
    public static final int f287025e = d0.f("ART");

    /* renamed from: f, reason: collision with root package name */
    public static final int f287026f = d0.f("too");

    /* renamed from: g, reason: collision with root package name */
    public static final int f287027g = d0.f("alb");

    /* renamed from: h, reason: collision with root package name */
    public static final int f287028h = d0.f("com");

    /* renamed from: i, reason: collision with root package name */
    public static final int f287029i = d0.f("wrt");

    /* renamed from: j, reason: collision with root package name */
    public static final int f287030j = d0.f("lyr");

    /* renamed from: k, reason: collision with root package name */
    public static final int f287031k = d0.f("gen");

    /* renamed from: l, reason: collision with root package name */
    public static final int f287032l = d0.f("covr");

    /* renamed from: m, reason: collision with root package name */
    public static final int f287033m = d0.f("gnre");

    /* renamed from: n, reason: collision with root package name */
    public static final int f287034n = d0.f("grp");

    /* renamed from: o, reason: collision with root package name */
    public static final int f287035o = d0.f("disk");

    /* renamed from: p, reason: collision with root package name */
    public static final int f287036p = d0.f("trkn");

    /* renamed from: q, reason: collision with root package name */
    public static final int f287037q = d0.f("tmpo");

    /* renamed from: r, reason: collision with root package name */
    public static final int f287038r = d0.f("cpil");

    /* renamed from: s, reason: collision with root package name */
    public static final int f287039s = d0.f("aART");

    /* renamed from: t, reason: collision with root package name */
    public static final int f287040t = d0.f("sonm");

    /* renamed from: u, reason: collision with root package name */
    public static final int f287041u = d0.f("soal");

    /* renamed from: v, reason: collision with root package name */
    public static final int f287042v = d0.f("soar");

    /* renamed from: w, reason: collision with root package name */
    public static final int f287043w = d0.f("soaa");

    /* renamed from: x, reason: collision with root package name */
    public static final int f287044x = d0.f("soco");

    /* renamed from: y, reason: collision with root package name */
    public static final int f287045y = d0.f("rtng");

    /* renamed from: z, reason: collision with root package name */
    public static final int f287046z = d0.f("pgap");
    public static final int A = d0.f("sosn");
    public static final int B = d0.f("tvsh");
    public static final int C = d0.f("----");
    public static final String[] D = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Negerpunk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop"};

    public static TextInformationFrame a(int i16, String str, j9.p pVar) {
        int iC = pVar.c();
        if (pVar.c() == c.F0 && iC >= 22) {
            pVar.x(10);
            int iR = pVar.r();
            if (iR > 0) {
                String str2 = "" + iR;
                int iR2 = pVar.r();
                if (iR2 > 0) {
                    str2 = str2 + "/" + iR2;
                }
                return new TextInformationFrame(str, null, str2);
            }
        }
        c.a(i16);
        return null;
    }

    public static Id3Frame b(j9.p pVar, int i16) {
        String strJ = null;
        String strJ2 = null;
        int i17 = -1;
        int i18 = -1;
        while (true) {
            int i19 = pVar.f278622b;
            if (i19 >= i16) {
                break;
            }
            int iC = pVar.c();
            int iC2 = pVar.c();
            pVar.x(4);
            if (iC2 == c.D0) {
                strJ = pVar.j(iC - 12);
            } else if (iC2 == c.E0) {
                strJ2 = pVar.j(iC - 12);
            } else {
                if (iC2 == c.F0) {
                    i17 = i19;
                    i18 = iC;
                }
                pVar.x(iC - 12);
            }
        }
        if (!"com.apple.iTunes".equals(strJ) || !"iTunSMPB".equals(strJ2) || i17 == -1) {
            return null;
        }
        pVar.w(i17);
        pVar.x(16);
        return new CommentFrame("und", strJ2, pVar.j(i18 - 16));
    }

    public static TextInformationFrame c(int i16, String str, j9.p pVar) {
        int iC = pVar.c();
        if (pVar.c() == c.F0) {
            pVar.x(8);
            return new TextInformationFrame(str, null, pVar.j(iC - 16));
        }
        c.a(i16);
        return null;
    }

    public static Id3Frame d(int i16, String str, j9.p pVar, boolean z16, boolean z17) {
        int iMin;
        pVar.x(4);
        if (pVar.c() == c.F0) {
            pVar.x(8);
            iMin = pVar.m();
        } else {
            iMin = -1;
        }
        if (z17) {
            iMin = Math.min(1, iMin);
        }
        if (iMin >= 0) {
            return z16 ? new TextInformationFrame(str, null, Integer.toString(iMin)) : new CommentFrame("und", str, Integer.toString(iMin));
        }
        c.a(i16);
        return null;
    }
}
