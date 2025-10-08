package da3;

import android.content.Context;
import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public class h1 implements g1 {

    /* renamed from: d */
    public long f209468d;

    /* renamed from: b */
    public final LinkedList f209466b = new LinkedList();

    /* renamed from: a */
    public final ArrayList f209465a = new ArrayList();

    /* renamed from: c */
    public int f209467c = 0;

    public static int b(String str, int i16) {
        if (str == null) {
            return i16;
        }
        try {
            return str.length() <= 0 ? i16 : Integer.valueOf(str).intValue();
        } catch (NumberFormatException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Music.LyricObj", e16, "getInt", new Object[0]);
            return i16;
        }
    }

    public static String c(String str, String str2) {
        return (x8.K0(str) || x8.K0(str2)) ? str : str2.length() >= str.length() + (-1) ? "" : str.substring(str2.length(), str.length() - 1);
    }

    public static h1 f(String str, String str2, String str3, boolean z16, String str4, boolean z17, boolean z18) {
        String str5;
        String str6;
        long j16;
        int iB;
        int iB2;
        h1 h1Var = new h1();
        boolean z19 = x8.f182599a;
        SystemClock.elapsedRealtime();
        boolean zK0 = x8.K0(str);
        int i16 = 0;
        String str7 = "MicroMsg.Music.LyricObj";
        Object[] objArr = null;
        int i17 = 1;
        long j17 = 0;
        ArrayList arrayList = h1Var.f209465a;
        if (zK0) {
            str5 = "MicroMsg.Music.LyricObj";
            f1 f1Var = new f1();
            f1Var.f209456a = 0L;
            if (z17) {
                f1Var.f209457b = str4;
            } else if (z16) {
                f1Var.f209457b = "";
            } else {
                f1Var.f209457b = a3.f181960a.getString(R.string.h_0);
            }
            if (f1Var.f209457b != null) {
                arrayList.add(f1Var);
            }
        } else {
            if (str != null) {
                Matcher matcher = Pattern.compile("(\\[((\\d{2}:\\d{2}(\\.\\d{2}){0,1}\\])|(al:|ar:|by:|offset:|re:|ti:|ve:))[^\\[]*)").matcher(str.replaceAll("\n", " ").replaceAll("\r", " "));
                while (matcher.find()) {
                    String strGroup = matcher.group();
                    matcher.start();
                    matcher.end();
                    if (strGroup == null) {
                        com.tencent.mm.sdk.platformtools.m2.s(str7, "parserLine fail: lrcMgr or str is null", objArr);
                    } else {
                        if (strGroup.startsWith("[ti:")) {
                            c(strGroup, "[ti:");
                        } else if (strGroup.startsWith("[ar:")) {
                            c(strGroup, "[ar:");
                        } else if (strGroup.startsWith("[al:")) {
                            c(strGroup, "[al:");
                        } else if (strGroup.startsWith("[by:")) {
                            c(strGroup, "[by:");
                        } else if (strGroup.startsWith("[offset:")) {
                            h1Var.f209468d = x8.U(c(strGroup, "[offset:"), j17);
                        } else if (strGroup.startsWith("[re:")) {
                            c(strGroup, "[re:");
                        } else if (strGroup.startsWith("[ve:")) {
                            c(strGroup, "[ve:");
                        } else {
                            Pattern patternCompile = Pattern.compile("\\[(\\d{2}:\\d{2}(\\.\\d{2}){0,1})\\]");
                            Matcher matcher2 = patternCompile.matcher(strGroup);
                            f1 f1Var2 = new f1();
                            while (matcher2.find()) {
                                if (matcher2.groupCount() > 0) {
                                    try {
                                        String[] strArrSplit = matcher2.group(i17).split(":");
                                        int iB3 = b(strArrSplit[i16], i16);
                                        if (strArrSplit.length > i17) {
                                            String[] strArrSplit2 = strArrSplit[i17].split("\\.");
                                            iB2 = b(strArrSplit2[i16], i16);
                                            iB = strArrSplit2.length > i17 ? b(strArrSplit2[i17], 0) : 0;
                                        } else {
                                            iB = 0;
                                            iB2 = 0;
                                        }
                                        j16 = (iB * 10) + (iB3 * 60 * 1000) + (iB2 * 1000);
                                        str6 = str7;
                                    } catch (Exception e16) {
                                        str6 = str7;
                                        com.tencent.mm.sdk.platformtools.m2.n(str6, e16, "", new Object[0]);
                                        com.tencent.mm.sdk.platformtools.m2.s(str6, "strToLong error: %s", e16.getLocalizedMessage());
                                        j16 = 0;
                                    }
                                    f1Var2.f209456a = j16;
                                } else {
                                    str6 = str7;
                                }
                                String[] strArrSplit3 = patternCompile.split(strGroup);
                                LinkedList linkedList = h1Var.f209466b;
                                if (strArrSplit3 == null || strArrSplit3.length <= 0) {
                                    linkedList.add(Long.valueOf(f1Var2.f209456a));
                                    break;
                                }
                                String strTrim = strArrSplit3[strArrSplit3.length - 1];
                                if (strTrim != null) {
                                    strTrim = strTrim.trim();
                                }
                                if (x8.K0(strTrim)) {
                                    strTrim = " ";
                                }
                                f1Var2.f209457b = strTrim;
                                for (int i18 = 0; i18 < linkedList.size(); i18++) {
                                    ((Long) linkedList.get(i18)).longValue();
                                }
                                linkedList.clear();
                                if (!f1Var2.a()) {
                                    int size = arrayList.size();
                                    while (true) {
                                        size--;
                                        if (size < 0 || ((f1) arrayList.get(size)).f209456a == f1Var2.f209456a) {
                                            break;
                                        }
                                        if (((f1) arrayList.get(size)).f209456a < f1Var2.f209456a) {
                                            arrayList.add(size + 1, f1Var2);
                                            break;
                                        }
                                    }
                                    if (size < 0) {
                                        arrayList.add(0, f1Var2);
                                    }
                                }
                                str7 = str6;
                                i16 = 0;
                                i17 = 1;
                            }
                        }
                        str6 = str7;
                        str7 = str6;
                        i16 = 0;
                        objArr = null;
                        i17 = 1;
                        j17 = 0;
                    }
                }
                str5 = str7;
                if (h1Var.f209468d != 0) {
                    for (int i19 = 0; i19 < arrayList.size(); i19++) {
                        ((f1) arrayList.get(i19)).f209456a += h1Var.f209468d;
                    }
                    h1Var.f209468d = 0L;
                }
                for (int i26 = 0; i26 < arrayList.size() - 1; i26++) {
                    ((f1) arrayList.get(i26)).getClass();
                }
            } else {
                str5 = "MicroMsg.Music.LyricObj";
                com.tencent.mm.sdk.platformtools.m2.s(str5, "parserLrc: but lrc or lrcMgr is null", null);
            }
            arrayList.size();
        }
        if (z18) {
            if (x8.K0(str3)) {
                com.tencent.mm.sdk.platformtools.m2.s(str5, "add lyric prefix: but prefix is empty, return", null);
            } else {
                f1 f1Var3 = new f1();
                f1Var3.f209456a = 0L;
                Context context = a3.f181960a;
                ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                f1Var3.f209457b = context.getString(R.string.k57, nt0.x1.c(str3));
                if (arrayList.isEmpty()) {
                    arrayList.add(f1Var3);
                } else if (arrayList.size() == 1) {
                    arrayList.add(0, f1Var3);
                    ((f1) arrayList.get(1)).f209456a = 5000L;
                } else {
                    arrayList.add(0, f1Var3);
                    ((f1) arrayList.get(1)).f209456a = (((f1) arrayList.get(2)).f209456a >> 2) * 3;
                }
            }
        }
        if (!x8.K0(str) && z18) {
            if (x8.K0(str2)) {
                com.tencent.mm.sdk.platformtools.m2.s(str5, "add lyric prefix: but prefix is empty, return", null);
            } else {
                f1 f1Var4 = new f1();
                f1Var4.f209456a = 0L;
                f1Var4.f209457b = str2;
                if (arrayList.isEmpty()) {
                    arrayList.add(f1Var4);
                } else if (arrayList.size() == 1) {
                    arrayList.add(0, f1Var4);
                    ((f1) arrayList.get(1)).f209456a = 5000L;
                } else {
                    arrayList.add(0, f1Var4);
                    ((f1) arrayList.get(1)).f209456a = (((f1) arrayList.get(2)).f209456a >> 2) * 3;
                }
            }
        }
        SystemClock.elapsedRealtime();
        return h1Var;
    }

    public int a(long j16) {
        ArrayList arrayList = this.f209465a;
        if (arrayList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Music.LyricObj", "getCurIndex: but sentence list is empty", null);
            return -1;
        }
        if (((f1) arrayList.get(this.f209467c)).f209456a <= j16) {
            int size = arrayList.size() - 1;
            for (int i16 = this.f209467c; i16 < size; i16++) {
                if (((f1) arrayList.get(i16)).f209456a <= j16 && j16 < ((f1) arrayList.get(i16 + 1)).f209456a) {
                    this.f209467c = i16;
                    return i16;
                }
            }
            this.f209467c = size;
        } else {
            for (int i17 = this.f209467c; i17 > 0; i17--) {
                if (((f1) arrayList.get(i17)).f209456a >= j16) {
                    int i18 = i17 - 1;
                    if (j16 > ((f1) arrayList.get(i18)).f209456a) {
                        this.f209467c = i18;
                        return i18;
                    }
                }
            }
            this.f209467c = 0;
        }
        return this.f209467c;
    }

    public f1 d(int i16) {
        if (i16 < 0) {
            return null;
        }
        ArrayList arrayList = this.f209465a;
        if (i16 >= arrayList.size()) {
            return null;
        }
        return (f1) arrayList.get(i16);
    }

    public int e() {
        return this.f209465a.size();
    }
}
