package pp2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.oj;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public interface w5 extends bv4.m {
    static SpannableStringBuilder G7(w5 w5Var, int i16, Spannable prefix, Context context, boolean z16, int i17, int i18, boolean z17, int i19, Object obj) throws Resources.NotFoundException {
        Drawable drawableE;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: formatRecommendDescSpannable");
        }
        if ((i19 & 16) != 0) {
            i17 = 0;
        }
        if ((i19 & 32) != 0) {
            i18 = -1;
        }
        if ((i19 & 64) != 0) {
            z17 = false;
        }
        ((jk2.m0) w5Var).getClass();
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(context, "context");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(prefix);
        spannableStringBuilder.length();
        if (z16) {
            int i26 = z17 ? R.raw.icons_filled_fire : R.raw.icons_outlined_fire;
            if (i17 == 0) {
                i17 = context.getResources().getColor(R.color.u6);
            }
            drawableE = gk.e(context, i26, i17);
            if (i18 == -1) {
                i18 = com.tencent.mm.plugin.finder.convert.w5.f99149o;
            }
            drawableE.setBounds(0, 0, i18, i18);
            spannableStringBuilder.append((CharSequence) " ");
        } else {
            drawableE = null;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        if (drawableE != null) {
            spannableStringBuilder2.setSpan(new y45.n(drawableE, 1), prefix.length(), prefix.length() + 1, 17);
        }
        return spannableStringBuilder2;
    }

    static /* synthetic */ SpannableString L2(w5 w5Var, CharSequence charSequence, int i16, boolean z16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: parseRichText");
        }
        if ((i17 & 4) != 0) {
            z16 = false;
        }
        return ((jk2.m0) w5Var).Ra(charSequence, i16, z16);
    }

    static SpannableStringBuilder ha(w5 w5Var, int i16, String prefix, Context context, boolean z16, int i17, int i18, boolean z17, int i19, Object obj) throws Resources.NotFoundException {
        Drawable drawableE;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: formatRecommendDesc");
        }
        if ((i19 & 16) != 0) {
            i17 = 0;
        }
        if ((i19 & 32) != 0) {
            i18 = -1;
        }
        if ((i19 & 64) != 0) {
            z17 = false;
        }
        ((jk2.m0) w5Var).getClass();
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(context, "context");
        StringBuilder sb6 = new StringBuilder(prefix);
        sb6.length();
        if (z16) {
            int i26 = z17 ? R.raw.icons_filled_fire : R.raw.icons_outlined_fire;
            if (i17 == 0) {
                Object obj2 = u3.j.f369215a;
                i17 = u3.f.a(context, R.color.u6);
            }
            drawableE = gk.e(context, i26, i17);
            if (i18 == -1) {
                i18 = com.tencent.mm.plugin.finder.convert.w5.f99149o;
            }
            drawableE.setBounds(0, 0, i18, i18);
            sb6.append(" ");
        } else {
            drawableE = null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb6);
        if (drawableE != null) {
            spannableStringBuilder.setSpan(new y45.n(drawableE, 1), prefix.length(), prefix.length() + 1, 17);
        }
        return spannableStringBuilder;
    }

    static SpannableString u5(w5 w5Var, CharSequence richText, int i16, boolean z16, Pattern pattern, int i17, di5.a aVar, int i18, Object obj) {
        CharSequence charSequence;
        ph5.q0 q0Var;
        Map mapC;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: parseRichTextNew");
        }
        int i19 = 0;
        boolean z17 = (i18 & 4) != 0 ? false : z16;
        Pattern pattern2 = (i18 & 8) != 0 ? null : pattern;
        int color = (i18 & 16) != 0 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.FG_0) : i17;
        di5.a aVar2 = (i18 & 32) != 0 ? null : aVar;
        jk2.m0 m0Var = (jk2.m0) w5Var;
        m0Var.getClass();
        kotlin.jvm.internal.o.g(richText, "richText");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DynamicIconResService", "parseRichTextNew: richText=" + ((Object) richText) + " textSize=" + i16, null);
        try {
            Resources resources = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
            boolean z18 = oj.C() || z17;
            int iH = wk5.n0.H(richText, '<', 0, false, 6, null);
            int iH2 = wk5.n0.H(richText, '>', 0, false, 6, null);
            try {
                if (iH < 0 || iH2 < 0 || iH2 <= iH) {
                    charSequence = richText;
                    try {
                        return new SpannableString(charSequence);
                    } catch (Exception e16) {
                        e = e16;
                        com.tencent.mm.sdk.platformtools.m2.n("Finder.DynamicIconResService", e, "parseRichTextNew", new Object[0]);
                        return new SpannableString(charSequence);
                    }
                }
                String string = richText.toString();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (pattern2 == null) {
                    pattern2 = jk2.m0.f280589g;
                }
                Matcher matcher = pattern2.matcher(string);
                int length = 0;
                while (true) {
                    boolean zFind = matcher.find();
                    q0Var = ph5.q0.f327432d;
                    if (!zFind) {
                        break;
                    }
                    String strGroup = matcher.group(i19);
                    if (strGroup == null) {
                        strGroup = "";
                    }
                    Map mapC2 = com.tencent.mm.sdk.platformtools.da.c(strGroup, "_wc_custom_link_", null);
                    if (mapC2 == null) {
                        mapC2 = q0Var;
                    }
                    String str = (String) mapC2.get("._wc_custom_link_");
                    if (str == null) {
                        str = "";
                    }
                    int iStart = matcher.start() - length;
                    Matcher matcher2 = matcher;
                    int length2 = strGroup.length() + iStart;
                    String string2 = wk5.n0.X(string, iStart, length2, str).toString();
                    linkedHashMap.put(str, new jk2.g(0, strGroup));
                    length += strGroup.length() - str.length();
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.DynamicIconResService", "parseRichTextNew, link: start:" + iStart + " end:" + length2 + " group0:" + strGroup, null);
                    matcher = matcher2;
                    string = string2;
                    i19 = 0;
                }
                Matcher matcher3 = jk2.m0.f280590h.matcher(string);
                String string3 = string;
                int i26 = 0;
                int length3 = 0;
                while (matcher3.find()) {
                    String strGroup2 = matcher3.group(0);
                    if (strGroup2 == null) {
                        strGroup2 = "";
                    }
                    int iStart2 = matcher3.start() - length3;
                    Matcher matcher4 = matcher3;
                    int length4 = strGroup2.length() + iStart2;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append('$');
                    sb6.append(i26);
                    String string4 = sb6.toString();
                    string3 = wk5.n0.X(string3, iStart2, strGroup2.length() + iStart2, string4).toString();
                    linkedHashMap.put(string4, new jk2.g(1, strGroup2));
                    length3 += strGroup2.length() - string4.length();
                    i26++;
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.DynamicIconResService", "parseRichTextNew, img: imgStart:" + iStart2 + " imgEnd:" + length4 + " index:" + i26 + " group0:" + strGroup2, null);
                    matcher3 = matcher4;
                    aVar2 = aVar2;
                    z18 = z18;
                }
                boolean z19 = z18;
                di5.a aVar3 = aVar2;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.DynamicIconResService", "parseRichTextNew: source:" + string3, null);
                SpannableString spannableString = new SpannableString(string3);
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    int I = wk5.n0.I(spannableString, (String) entry.getKey(), 0, false, 6, null);
                    int length5 = ((String) entry.getKey()).length() + I;
                    if ((I >= 0 && I < length5) && length5 <= spannableString.length()) {
                        if (((jk2.g) entry.getValue()).f280555a == 0) {
                            Map mapC3 = com.tencent.mm.sdk.platformtools.da.c(((jk2.g) entry.getValue()).f280556b, "_wc_custom_link_", null);
                            if (mapC3 == null) {
                                mapC3 = q0Var;
                            }
                            kotlin.jvm.internal.o.d(resources);
                            spannableString.setSpan(m0Var.Ia(mapC3, resources, color), I, length5, 33);
                        } else {
                            String str2 = ((jk2.g) entry.getValue()).f280556b;
                            int iH3 = wk5.n0.H(str2, '<', 0, false, 6, null);
                            int iH4 = wk5.n0.H(str2, '>', 0, false, 6, null);
                            if (iH3 < 0 || iH4 < 0 || iH4 <= iH3 || (mapC = com.tencent.mm.sdk.platformtools.da.c(str2.subSequence(iH3, iH4 + 1).toString(), "_wc_custom_img_", null)) == null) {
                                mapC = q0Var;
                            }
                            kotlin.jvm.internal.o.d(resources);
                            spannableString.setSpan(m0Var.Fa(mapC, resources, z19, i16, aVar3), I, length5, 33);
                        }
                    }
                }
                return spannableString;
            } catch (Exception e17) {
                e = e17;
                charSequence = richText;
            }
        } catch (Exception e18) {
            e = e18;
            charSequence = richText;
        }
    }
}
