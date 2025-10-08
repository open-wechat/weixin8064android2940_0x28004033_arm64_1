package d9;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* loaded from: classes12.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f209114a;

    /* renamed from: b, reason: collision with root package name */
    public final String f209115b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f209116c;

    /* renamed from: d, reason: collision with root package name */
    public final long f209117d;

    /* renamed from: e, reason: collision with root package name */
    public final long f209118e;

    /* renamed from: f, reason: collision with root package name */
    public final e f209119f;

    /* renamed from: g, reason: collision with root package name */
    public final String f209120g;

    /* renamed from: h, reason: collision with root package name */
    public final String[] f209121h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f209122i;

    /* renamed from: j, reason: collision with root package name */
    public final HashMap f209123j;

    /* renamed from: k, reason: collision with root package name */
    public List f209124k;

    public c(String str, String str2, long j16, long j17, e eVar, String[] strArr, String str3) {
        this.f209114a = str;
        this.f209115b = str2;
        this.f209119f = eVar;
        this.f209121h = strArr;
        this.f209116c = str2 != null;
        this.f209117d = j16;
        this.f209118e = j17;
        str3.getClass();
        this.f209120g = str3;
        this.f209122i = new HashMap();
        this.f209123j = new HashMap();
    }

    public static c a(String str) {
        return new c(null, str.replaceAll(APLogFileUtil.SEPARATOR_LINE, "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "");
    }

    public static SpannableStringBuilder c(String str, Map map) {
        if (!map.containsKey(str)) {
            map.put(str, new SpannableStringBuilder());
        }
        return (SpannableStringBuilder) map.get(str);
    }

    public final void b(TreeSet treeSet, boolean z16) {
        boolean zEquals = "p".equals(this.f209114a);
        if (z16 || zEquals) {
            long j16 = this.f209117d;
            if (j16 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j16));
            }
            long j17 = this.f209118e;
            if (j17 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j17));
            }
        }
        if (this.f209124k == null) {
            return;
        }
        for (int i16 = 0; i16 < ((ArrayList) this.f209124k).size(); i16++) {
            ((c) ((ArrayList) this.f209124k).get(i16)).b(treeSet, z16 || zEquals);
        }
    }

    public final void d(Map map, Map map2) {
        for (Map.Entry entry : this.f209123j.entrySet()) {
            String str = (String) entry.getKey();
            HashMap map3 = this.f209122i;
            int iIntValue = map3.containsKey(str) ? ((Integer) map3.get(str)).intValue() : 0;
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) map2.get(str);
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if (iIntValue != iIntValue2) {
                e eVar = this.f209119f;
                String[] strArr = this.f209121h;
                if (eVar == null && strArr == null) {
                    eVar = null;
                } else if (eVar == null && strArr.length == 1) {
                    eVar = (e) map.get(strArr[0]);
                } else if (eVar == null && strArr.length > 1) {
                    eVar = new e();
                    for (String str2 : strArr) {
                        eVar.a((e) map.get(str2));
                    }
                } else if (eVar != null && strArr != null && strArr.length == 1) {
                    eVar.a((e) map.get(strArr[0]));
                } else if (eVar != null && strArr != null && strArr.length > 1) {
                    for (String str3 : strArr) {
                        eVar.a((e) map.get(str3));
                    }
                }
                if (eVar != null) {
                    int i16 = eVar.f209138h;
                    if (((i16 == -1 && eVar.f209139i == -1) ? -1 : (i16 == 1 ? (char) 1 : (char) 0) | (eVar.f209139i == 1 ? (char) 2 : (char) 0)) != -1) {
                        int i17 = eVar.f209138h;
                        spannableStringBuilder.setSpan(new StyleSpan((i17 == -1 && eVar.f209139i == -1) ? -1 : (i17 == 1 ? 1 : 0) | (eVar.f209139i == 1 ? 2 : 0)), iIntValue, iIntValue2, 33);
                    }
                    if (eVar.f209136f == 1) {
                        spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, 33);
                    }
                    if (eVar.f209137g == 1) {
                        spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, 33);
                    }
                    if (eVar.f209133c) {
                        if (!eVar.f209133c) {
                            throw new IllegalStateException("Font color has not been defined.");
                        }
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(eVar.f209132b), iIntValue, iIntValue2, 33);
                    }
                    if (eVar.f209135e) {
                        if (!eVar.f209135e) {
                            throw new IllegalStateException("Background color has not been defined.");
                        }
                        spannableStringBuilder.setSpan(new BackgroundColorSpan(eVar.f209134d), iIntValue, iIntValue2, 33);
                    }
                    if (eVar.f209131a != null) {
                        spannableStringBuilder.setSpan(new TypefaceSpan(eVar.f209131a), iIntValue, iIntValue2, 33);
                    }
                    if (eVar.f209143m != null) {
                        spannableStringBuilder.setSpan(new AlignmentSpan.Standard(eVar.f209143m), iIntValue, iIntValue2, 33);
                    }
                    int i18 = eVar.f209140j;
                    if (i18 == 1) {
                        spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) eVar.f209141k, true), iIntValue, iIntValue2, 33);
                    } else if (i18 == 2) {
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(eVar.f209141k), iIntValue, iIntValue2, 33);
                    } else if (i18 == 3) {
                        spannableStringBuilder.setSpan(new RelativeSizeSpan(eVar.f209141k / 100.0f), iIntValue, iIntValue2, 33);
                    }
                }
            }
            int i19 = 0;
            while (true) {
                List list = this.f209124k;
                if (i19 < (list == null ? 0 : ((ArrayList) list).size())) {
                    List list2 = this.f209124k;
                    if (list2 == null) {
                        throw new IndexOutOfBoundsException();
                    }
                    ((c) ((ArrayList) list2).get(i19)).d(map, map2);
                    i19++;
                }
            }
        }
    }

    public final void e(long j16, boolean z16, String str, Map map) {
        HashMap map2 = this.f209122i;
        map2.clear();
        HashMap map3 = this.f209123j;
        map3.clear();
        String str2 = this.f209120g;
        String str3 = "".equals(str2) ? str : str2;
        if (this.f209116c && z16) {
            c(str3, map).append((CharSequence) this.f209115b);
            return;
        }
        String str4 = this.f209114a;
        if ("br".equals(str4) && z16) {
            c(str3, map).append('\n');
            return;
        }
        if ("metadata".equals(str4)) {
            return;
        }
        long j17 = this.f209117d;
        long j18 = this.f209118e;
        if (!((j17 == -9223372036854775807L && j18 == -9223372036854775807L) || (j17 <= j16 && j18 == -9223372036854775807L) || ((j17 == -9223372036854775807L && j16 < j18) || (j17 <= j16 && j16 < j18)))) {
            return;
        }
        boolean zEquals = "p".equals(str4);
        for (Map.Entry entry : map.entrySet()) {
            map2.put(entry.getKey(), Integer.valueOf(((SpannableStringBuilder) entry.getValue()).length()));
        }
        int i16 = 0;
        while (true) {
            List list = this.f209124k;
            if (i16 >= (list == null ? 0 : ((ArrayList) list).size())) {
                if (zEquals) {
                    SpannableStringBuilder spannableStringBuilderC = c(str3, map);
                    int length = spannableStringBuilderC.length();
                    do {
                        length--;
                        if (length < 0) {
                            break;
                        }
                    } while (spannableStringBuilderC.charAt(length) == ' ');
                    if (length >= 0 && spannableStringBuilderC.charAt(length) != '\n') {
                        spannableStringBuilderC.append('\n');
                    }
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    map3.put(entry2.getKey(), Integer.valueOf(((SpannableStringBuilder) entry2.getValue()).length()));
                }
                return;
            }
            List list2 = this.f209124k;
            if (list2 == null) {
                throw new IndexOutOfBoundsException();
            }
            ((c) ((ArrayList) list2).get(i16)).e(j16, z16 || zEquals, str3, map);
            i16++;
        }
    }
}
