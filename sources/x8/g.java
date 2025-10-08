package x8;

import android.text.TextUtils;
import c8.x;
import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import h9.j0;
import j9.d0;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public final class g implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f421395a = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f421396b = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f421397c = Pattern.compile("CODECS=\"(.+?)\"");

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f421398d = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f421399e = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: f, reason: collision with root package name */
    public static final Pattern f421400f = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: g, reason: collision with root package name */
    public static final Pattern f421401g = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: h, reason: collision with root package name */
    public static final Pattern f421402h = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: i, reason: collision with root package name */
    public static final Pattern f421403i = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");

    /* renamed from: j, reason: collision with root package name */
    public static final Pattern f421404j = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: k, reason: collision with root package name */
    public static final Pattern f421405k = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: l, reason: collision with root package name */
    public static final Pattern f421406l = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: m, reason: collision with root package name */
    public static final Pattern f421407m = Pattern.compile("METHOD=(NONE|AES-128)");

    /* renamed from: n, reason: collision with root package name */
    public static final Pattern f421408n = Pattern.compile("URI=\"(.+?)\"");

    /* renamed from: o, reason: collision with root package name */
    public static final Pattern f421409o = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: p, reason: collision with root package name */
    public static final Pattern f421410p = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");

    /* renamed from: q, reason: collision with root package name */
    public static final Pattern f421411q = Pattern.compile("LANGUAGE=\"(.+?)\"");

    /* renamed from: r, reason: collision with root package name */
    public static final Pattern f421412r = Pattern.compile("NAME=\"(.+?)\"");

    /* renamed from: s, reason: collision with root package name */
    public static final Pattern f421413s = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: t, reason: collision with root package name */
    public static final Pattern f421414t = a("AUTOSELECT");

    /* renamed from: u, reason: collision with root package name */
    public static final Pattern f421415u = a(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN);

    /* renamed from: v, reason: collision with root package name */
    public static final Pattern f421416v = a("FORCED");

    public static Pattern a(String str) {
        return Pattern.compile(str + "=(NO|YES)");
    }

    public static boolean c(String str, Pattern pattern, boolean z16) {
        Matcher matcher = pattern.matcher(str);
        return matcher.find() ? matcher.group(1).equals("YES") : z16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static x8.b d(x8.f r74, java.lang.String r75) throws c8.x, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.g.d(x8.f, java.lang.String):x8.b");
    }

    public static d e(f fVar, String str) throws x, NumberFormatException {
        String str2;
        int i16;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i17 = 0;
        String str3 = null;
        boolean z16 = false;
        int i18 = 0;
        int i19 = 0;
        boolean z17 = false;
        boolean z18 = false;
        int i26 = 0;
        boolean zEquals = false;
        int i27 = 1;
        long j16 = -9223372036854775807L;
        long j17 = -9223372036854775807L;
        c cVar = null;
        String strF = null;
        String strG = null;
        long jA = 0;
        long j18 = 0;
        long j19 = -1;
        long j26 = 0;
        long j27 = 0;
        int i28 = 0;
        int i29 = 0;
        while (fVar.a()) {
            if (fVar.a()) {
                str2 = fVar.f421394c;
                fVar.f421394c = str3;
            } else {
                str2 = str3;
            }
            if (str2.startsWith("#EXT")) {
                arrayList2.add(str2);
            }
            if (str2.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String strG2 = g(str2, f421401g);
                if ("VOD".equals(strG2)) {
                    i28 = 1;
                } else if ("EVENT".equals(strG2)) {
                    i28 = 2;
                }
            } else if (str2.startsWith("#EXT-X-START")) {
                j16 = (long) (Double.parseDouble(g(str2, f421404j)) * 1000000.0d);
            } else {
                boolean zStartsWith = str2.startsWith("#EXT-X-MAP");
                Pattern pattern = f421408n;
                if (zStartsWith) {
                    String strG3 = g(str2, pattern);
                    String strF2 = f(str2, f421406l);
                    if (strF2 != null) {
                        String[] strArrSplit = strF2.split("@");
                        j19 = Long.parseLong(strArrSplit[i17]);
                        if (strArrSplit.length > 1) {
                            j18 = Long.parseLong(strArrSplit[1]);
                        }
                    }
                    cVar = new c(strG3, 0L, -1, -9223372036854775807L, false, null, null, j18, j19);
                    str3 = null;
                    j18 = 0;
                    j19 = -1;
                } else if (str2.startsWith("#EXT-X-TARGETDURATION")) {
                    j17 = Integer.parseInt(g(str2, f421399e)) * 1000000;
                } else if (str2.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                    i26 = Integer.parseInt(g(str2, f421402h));
                    i19 = i26;
                } else if (str2.startsWith("#EXT-X-VERSION")) {
                    i27 = Integer.parseInt(g(str2, f421400f));
                } else if (str2.startsWith("#EXTINF")) {
                    j27 = (long) (Double.parseDouble(g(str2, f421403i)) * 1000000.0d);
                } else if (str2.startsWith("#EXT-X-KEY")) {
                    zEquals = "AES-128".equals(g(str2, f421407m));
                    if (zEquals) {
                        strG = g(str2, pattern);
                        strF = f(str2, f421409o);
                    } else {
                        str3 = null;
                        strF = null;
                        strG = null;
                    }
                } else if (str2.startsWith("#EXT-X-BYTERANGE")) {
                    String[] strArrSplit2 = g(str2, f421405k).split("@");
                    j19 = Long.parseLong(strArrSplit2[i17]);
                    if (strArrSplit2.length > 1) {
                        j18 = Long.parseLong(strArrSplit2[1]);
                    }
                } else if (str2.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                    i18 = Integer.parseInt(str2.substring(str2.indexOf(58) + 1));
                    z16 = true;
                } else if (str2.equals("#EXT-X-DISCONTINUITY")) {
                    i29++;
                } else {
                    if (str2.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                        if (jA == 0) {
                            String strSubstring = str2.substring(str2.indexOf(58) + 1);
                            Matcher matcher = d0.f278583e.matcher(strSubstring);
                            if (!matcher.matches()) {
                                throw new x("Invalid date/time format: " + strSubstring);
                            }
                            if (matcher.group(9) == null || matcher.group(9).equalsIgnoreCase("Z")) {
                                i16 = i17;
                            } else {
                                i16 = (Integer.parseInt(matcher.group(12)) * 60) + Integer.parseInt(matcher.group(13));
                                if (matcher.group(11).equals("-")) {
                                    i16 *= -1;
                                }
                            }
                            GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
                            gregorianCalendar.clear();
                            gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
                            if (!TextUtils.isEmpty(matcher.group(8))) {
                                gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
                            }
                            long timeInMillis = gregorianCalendar.getTimeInMillis();
                            if (i16 != 0) {
                                timeInMillis -= i16 * CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
                            }
                            jA = c8.b.a(timeInMillis) - j26;
                        }
                    } else if (!str2.startsWith("#")) {
                        String hexString = !zEquals ? null : strF != null ? strF : Integer.toHexString(i26);
                        int i36 = i26 + 1;
                        if (j19 == -1) {
                            j18 = 0;
                        }
                        arrayList.add(new c(str2, j27, i29, j26, zEquals, strG, hexString, j18, j19));
                        j26 += j27;
                        if (j19 != -1) {
                            j18 += j19;
                        }
                        i26 = i36;
                        j19 = -1;
                        i17 = 0;
                        str3 = null;
                        j27 = 0;
                    } else if (str2.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                        z17 = true;
                    } else if (str2.equals("#EXT-X-ENDLIST")) {
                        z18 = true;
                    }
                    i17 = 0;
                }
            }
            str3 = null;
        }
        return new d(i28, str, arrayList2, j16, jA, z16, i18, i19, i27, j17, z17, z18, jA != 0, cVar, arrayList);
    }

    public static String f(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    public static String g(String str, Pattern pattern) throws x {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find() && matcher.groupCount() == 1) {
            return matcher.group(1);
        }
        throw new x("Couldn't match " + pattern.pattern() + " in " + str);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003f A[Catch: all -> 0x0112, TryCatch #0 {all -> 0x0112, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:40:0x0076, B:42:0x007c, B:45:0x0087, B:47:0x008f, B:48:0x00a0, B:50:0x00a8, B:52:0x00b0, B:54:0x00b8, B:56:0x00c0, B:58:0x00c8, B:60:0x00d0, B:62:0x00d8, B:65:0x00e1, B:66:0x00e5, B:71:0x0104, B:72:0x0111, B:13:0x0030, B:15:0x0036, B:19:0x003f, B:22:0x0048, B:25:0x0056, B:27:0x005c, B:34:0x0068, B:35:0x006d), top: B:76:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x004f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(android.net.Uri r9, java.io.InputStream r10) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x8.g.b(android.net.Uri, java.io.InputStream):java.lang.Object");
    }
}
