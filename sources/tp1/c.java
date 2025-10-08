package tp1;

import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.tencent.mm.plugin.component.editor.model.nativenote.spans.BoldSpan;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.SortedSet;
import java.util.Stack;
import vp1.q;
import xp1.p;

/* loaded from: classes13.dex */
public abstract class c {
    /* JADX WARN: Removed duplicated region for block: B:181:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(android.text.Spanned r18) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tp1.c.a(android.text.Spanned):java.lang.String");
    }

    public static void b(Spanned spanned, StringBuilder sb6, int i16, int i17, SortedSet sortedSet) {
        while (i16 < i17) {
            CharacterStyle characterStyle = sortedSet.isEmpty() ? null : (CharacterStyle) sortedSet.first();
            int spanStart = characterStyle == null ? Integer.MAX_VALUE : spanned.getSpanStart(characterStyle);
            int spanEnd = characterStyle != null ? spanned.getSpanEnd(characterStyle) : Integer.MAX_VALUE;
            if (i16 < spanStart) {
                c(spanned, sb6, i16, Math.min(i17, spanStart));
                i16 = spanStart;
            } else {
                sortedSet.remove(characterStyle);
                boolean z16 = characterStyle instanceof BoldSpan;
                if (z16) {
                    sb6.append("<wx-b>");
                } else {
                    boolean z17 = characterStyle instanceof StyleSpan;
                    if (z17 && ((StyleSpan) characterStyle).getStyle() == 1) {
                        sb6.append("<wx-b>");
                    } else if (z17 && ((StyleSpan) characterStyle).getStyle() == 2) {
                        sb6.append("<i>");
                    } else if (characterStyle instanceof UnderlineSpan) {
                        sb6.append("<u>");
                    } else if (characterStyle instanceof RelativeSizeSpan) {
                        sb6.append("<wx-font style=\"font-size:");
                        sb6.append(Math.round(((int) (((RelativeSizeSpan) characterStyle).getSizeChange() * q.f385350d)) / q.a()));
                        sb6.append("px\">");
                    } else if (characterStyle instanceof AbsoluteSizeSpan) {
                        sb6.append("<wx-font style=\"font-size:");
                        sb6.append(Math.round(((AbsoluteSizeSpan) characterStyle).getSize() / q.a()));
                        sb6.append("px\">");
                    } else if (characterStyle instanceof ForegroundColorSpan) {
                        sb6.append("<wx-font style=\"color:#");
                        String hexString = Integer.toHexString(((ForegroundColorSpan) characterStyle).getForegroundColor() + TPMediaCodecProfileLevel.HEVCMainTierLevel62);
                        while (hexString.length() < 6) {
                            hexString = "0".concat(hexString);
                        }
                        sb6.append(hexString);
                        sb6.append("\">");
                    } else if (characterStyle instanceof BackgroundColorSpan) {
                        sb6.append("<wx-font style=\"background-color:#");
                        String hexString2 = Integer.toHexString(((BackgroundColorSpan) characterStyle).getBackgroundColor() + TPMediaCodecProfileLevel.HEVCMainTierLevel62);
                        while (hexString2.length() < 6) {
                            hexString2 = "0".concat(hexString2);
                        }
                        sb6.append(hexString2);
                        sb6.append("\">");
                    }
                }
                b(spanned, sb6, Math.max(spanStart, i16), Math.min(spanEnd, i17), sortedSet);
                if ((characterStyle instanceof ForegroundColorSpan) || (characterStyle instanceof BackgroundColorSpan) || (characterStyle instanceof AbsoluteSizeSpan)) {
                    sb6.append("</wx-font>");
                } else if (characterStyle instanceof UnderlineSpan) {
                    sb6.append("</u>");
                } else if (z16) {
                    sb6.append("</wx-b>");
                } else {
                    boolean z18 = characterStyle instanceof StyleSpan;
                    if (z18 && ((StyleSpan) characterStyle).getStyle() == 2) {
                        sb6.append("</i>");
                    } else if (z18 && ((StyleSpan) characterStyle).getStyle() == 1) {
                        sb6.append("</wx-b>");
                    } else if (characterStyle instanceof RelativeSizeSpan) {
                        sb6.append("</wx-font>");
                    }
                }
                i16 = spanEnd;
            }
        }
    }

    public static void c(CharSequence charSequence, StringBuilder sb6, int i16, int i17) {
        while (i16 < i17) {
            char cCharAt = charSequence.charAt(i16);
            if (cCharAt == '\n') {
                sb6.append("<br/>");
            } else if (cCharAt == '<') {
                sb6.append("&lt;");
            } else if (cCharAt == '>') {
                sb6.append("&gt;");
            } else if (cCharAt == '&') {
                sb6.append("&amp;");
            } else if (cCharAt == ' ') {
                while (true) {
                    int i18 = i16 + 1;
                    if (i18 >= i17 || charSequence.charAt(i18) != ' ') {
                        break;
                    }
                    sb6.append("&nbsp;");
                    i16 = i18;
                }
                sb6.append(' ');
            } else if (cCharAt < ' ') {
                sb6.append("&#" + ((int) cCharAt) + ";");
            } else {
                sb6.append(cCharAt);
            }
            i16++;
        }
    }

    public static void d(Stack stack, StringBuilder sb6, xp1.a aVar) {
        int i16;
        p pVar = p.NONE;
        int i17 = 0;
        if (stack.isEmpty()) {
            i16 = 0;
        } else {
            xp1.a aVar2 = (xp1.a) stack.peek();
            i16 = aVar2.f425791b;
            pVar = aVar2.f425790a;
        }
        int i18 = aVar.f425791b;
        p pVar2 = aVar.f425790a;
        if (i18 > i16) {
            int i19 = i18 - i16;
            aVar.f425792c = i19;
            String str = pVar2.f425815d;
            while (i17 < i19) {
                sb6.append(str);
                i17++;
            }
            stack.push(aVar);
            return;
        }
        if (i18 < i16) {
            e(stack, sb6);
            d(stack, sb6, aVar);
        } else if (pVar2 != pVar) {
            int iE = e(stack, sb6);
            aVar.f425792c = iE;
            String str2 = pVar2.f425815d;
            while (i17 < iE) {
                sb6.append(str2);
                i17++;
            }
            stack.push(aVar);
        }
    }

    public static int e(Stack stack, StringBuilder sb6) {
        if (stack.isEmpty()) {
            return 0;
        }
        xp1.a aVar = (xp1.a) stack.pop();
        String str = aVar.f425790a.f425816e;
        int i16 = aVar.f425792c;
        for (int i17 = 0; i17 < i16; i17++) {
            sb6.append(str);
        }
        return aVar.f425792c;
    }
}
