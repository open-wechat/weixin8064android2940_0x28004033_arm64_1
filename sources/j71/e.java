package j71;

import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public class e {

    /* renamed from: h */
    public static final Pattern f278072h = Pattern.compile("[R,r]ange:\\s*bytes=(\\d*)\\s*-\\s*(\\d*)");

    /* renamed from: i */
    public static final HashMap f278073i = new HashMap();

    /* renamed from: a */
    public final BufferedReader f278074a;

    /* renamed from: b */
    public LinkedHashMap f278075b = new LinkedHashMap();

    /* renamed from: c */
    public LinkedHashMap f278076c = new LinkedHashMap();

    /* renamed from: d */
    public final int[] f278077d = new int[2];

    /* renamed from: e */
    public final ArrayList f278078e = new ArrayList();

    /* renamed from: f */
    public String f278079f;

    /* renamed from: g */
    public final String f278080g;

    public e(InputStream inputStream, String str) {
        this.f278074a = new BufferedReader(new InputStreamReader(inputStream));
        this.f278080g = str + "HttpParser";
        try {
            e();
        } catch (IOException e16) {
            g.p(6, this.f278080g, "error parsing request " + g.h(e16, false), null);
        }
    }

    public static String a(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            for (int i16 = 0; i16 < list.size(); i16++) {
                if (str != null) {
                    linkedHashMap.put(str.toLowerCase().trim(), (String) list.get(i16));
                } else {
                    linkedHashMap.put(str, (String) list.get(i16));
                }
            }
        }
        String str2 = "";
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            if (entry2.getKey() != null) {
                str2 = (str2 + ((String) entry2.getKey())) + ": ";
            }
            str2 = (str2 + ((String) entry2.getValue())) + APLogFileUtil.SEPARATOR_LINE;
        }
        return str2;
    }

    public static long[] c(String str) throws NumberFormatException {
        long j16;
        if (!TextUtils.isEmpty(str)) {
            Matcher matcher = f278072h.matcher(str);
            if (matcher.find()) {
                String strGroup = matcher.group(1);
                String strGroup2 = matcher.group(2);
                try {
                    j16 = Long.parseLong(strGroup);
                } catch (NumberFormatException unused) {
                    j16 = 0;
                }
                try {
                    return new long[]{j16, Long.parseLong(strGroup2)};
                } catch (NumberFormatException unused2) {
                    return new long[]{j16, -2};
                }
            }
        }
        return new long[]{-1, -1};
    }

    public static String d(long j16, long j17, long j18, String str, boolean z16) {
        long j19;
        String str2;
        long jMin = j17;
        boolean z17 = j16 != -1;
        boolean z18 = !TextUtils.isEmpty(str);
        boolean z19 = j18 >= 0;
        if (!z17) {
            j19 = j18;
        } else if (jMin == -2) {
            j19 = j18 - j16;
        } else {
            long j26 = j18 - 1;
            if (jMin > j26) {
                g.p(5, "HttpParser", "fix rangeEnd. max=" + j26 + " current=" + jMin, null);
            }
            jMin = Math.min(jMin, j26);
            j19 = (jMin - j16) + 1;
        }
        String str3 = (z17 ? "HTTP/1.1 206 PARTIAL CONTENT\r\n" : "HTTP/1.1 200 OK\r\n") + "Connection: close\r\n";
        if (z19 && z17) {
            if (jMin == -2) {
                str3 = str3 + String.format(Locale.US, "Content-Range: bytes %d-%d/%d\r\n", Long.valueOf(j16), Long.valueOf(j18 - 1), Long.valueOf(j18));
            } else {
                str3 = str3 + String.format(Locale.US, "Content-Range: bytes %d-%d/%d\r\n", Long.valueOf(j16), Long.valueOf(jMin), Long.valueOf(j18));
            }
        }
        if (z16) {
            str2 = str3 + String.format(Locale.US, "Cache-Control: max-age=%d\r\n", 10800);
        } else {
            str2 = str3 + "Cache-Control: no-cache\r\n";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str2);
        Locale locale = Locale.ENGLISH;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss", locale);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        sb6.append("Date: " + simpleDateFormat.format(new Date()) + " GMT");
        sb6.append(APLogFileUtil.SEPARATOR_LINE);
        String string = sb6.toString();
        if (z16) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(string);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss", locale);
            simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("GMT"));
            sb7.append("Expires: " + simpleDateFormat2.format(new Date(System.currentTimeMillis() + 10800000)) + " GMT");
            sb7.append(APLogFileUtil.SEPARATOR_LINE);
            string = sb7.toString();
        }
        StringBuilder sb8 = new StringBuilder();
        sb8.append(string);
        sb8.append(z19 ? String.format(Locale.US, "Content-Length: %d\r\n", Long.valueOf(j19)) : "");
        String str4 = sb8.toString() + "Accept-Ranges: bytes\r\n";
        StringBuilder sb9 = new StringBuilder();
        sb9.append(str4);
        sb9.append(z18 ? String.format("Content-Type: %s\r\n", str) : "");
        String str5 = (sb9.toString() + String.format("X-Server: %s\r\n", "VideoProxy 1.4.1")) + APLogFileUtil.SEPARATOR_LINE;
        if (!z17 && z18 && str.equalsIgnoreCase(MimeTypes.VIDEO_MP4)) {
            ((bf1.c) e71.a.a().f219505n).getClass();
            g0.INSTANCE.idkeyStat(1234L, 37L, j18, false);
        }
        return str5;
    }

    public String b(String str) {
        return (String) this.f278076c.get(str);
    }

    public void e() throws IOException {
        int[] iArr = this.f278077d;
        BufferedReader bufferedReader = this.f278074a;
        String line = bufferedReader.readLine();
        String str = this.f278080g;
        g.p(4, str, "parseRequest:" + line, null);
        if (line == null || line.length() == 0) {
            g.p(6, str, "initial is not valid", null);
            return;
        }
        if (Character.isWhitespace(line.charAt(0))) {
            g.p(6, str, "character first char is whitespace", null);
            return;
        }
        String[] strArrSplit = line.split("\\s");
        if (strArrSplit.length != 3) {
            g.p(6, str, "cmd.length is not 3", null);
            return;
        }
        ArrayList arrayList = this.f278078e;
        arrayList.add(line);
        this.f278079f = strArrSplit[0];
        String str2 = (strArrSplit[2].indexOf("HTTP/") != 0 || strArrSplit[2].indexOf(46) <= 5) ? (strArrSplit[0].indexOf("HTTP/") != 0 || strArrSplit[0].indexOf(46) <= 5) ? null : strArrSplit[0] : strArrSplit[2];
        if (str2 != null) {
            String[] strArrSplit2 = str2.substring(5).split("\\.");
            try {
                iArr[0] = Integer.parseInt(strArrSplit2[0]);
                iArr[1] = Integer.parseInt(strArrSplit2[1]);
            } catch (NumberFormatException e16) {
                g.p(6, str, "error parsing request NumberFormatException:" + g.h(e16, false), null);
                return;
            }
        }
        if (strArrSplit[0].equals("GET") || strArrSplit[0].equals("HEAD")) {
            int iIndexOf = strArrSplit[1].indexOf(63);
            if (iIndexOf >= 0) {
                String[] strArrSplit3 = strArrSplit[1].substring(iIndexOf + 1).split("&");
                this.f278076c = new LinkedHashMap();
                for (int i16 = 0; i16 < strArrSplit3.length; i16++) {
                    String[] strArrSplit4 = strArrSplit3[i16].split("=");
                    if (strArrSplit4.length == 2) {
                        this.f278076c.put(URLDecoder.decode(strArrSplit4[0], rv.f32703b), URLDecoder.decode(strArrSplit4[1], rv.f32703b));
                    } else if (strArrSplit4.length == 1 && strArrSplit3[i16].indexOf(61) == strArrSplit3[i16].length() - 1) {
                        this.f278076c.put(URLDecoder.decode(strArrSplit4[0], rv.f32703b), "");
                    }
                }
            }
        } else if (!strArrSplit[0].equals("POST") && !strArrSplit[0].equals("OPTIONS") && !strArrSplit[0].equals("PUT") && !strArrSplit[0].equals("DELETE") && !strArrSplit[0].equals("TRACE")) {
            strArrSplit[0].equals("CONNECT");
        }
        StringBuilder sb6 = new StringBuilder();
        String line2 = bufferedReader.readLine();
        sb6.append(line2);
        sb6.append("|");
        while (true) {
            if (line2.equals("")) {
                break;
            }
            int iIndexOf2 = line2.indexOf(58);
            if (iIndexOf2 < 0) {
                this.f278075b = null;
                break;
            }
            this.f278075b.put(line2.substring(0, iIndexOf2).toLowerCase().trim(), line2.substring(iIndexOf2 + 1).trim());
            arrayList.add(line2);
            line2 = bufferedReader.readLine();
            sb6.append(line2);
            sb6.append("|");
        }
        g.p(4, str, "parseHeaders:" + sb6.toString(), null);
    }
}
