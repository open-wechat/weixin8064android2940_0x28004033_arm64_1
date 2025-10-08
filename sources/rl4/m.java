package rl4;

import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.TypefaceSpan;
import com.tencent.mm.plugin.wenote.model.nativenote.spans.BoldSpan;
import com.tencent.mm.plugin.wenote.model.nativenote.spans.HighlightSpan;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Locale;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.XMLReader;
import vl4.n;
import vl4.s;

/* loaded from: classes13.dex */
public class m implements Html.TagHandler {

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f346864c = Pattern.compile("\\d+");

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f346865d = Pattern.compile("#[a-f0-9]+");

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f346866e;

    /* renamed from: a, reason: collision with root package name */
    public final Stack f346867a = new Stack();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f346868b = new HashMap();

    static {
        HashMap map = new HashMap();
        f346866e = map;
        map.put("aqua", 65535);
        map.put("black", 0);
        map.put("blue", 255);
        map.put("fuchsia", 16711935);
        map.put("green", 32768);
        map.put("grey", 8421504);
        map.put("lime", 65280);
        map.put("maroon", 8388608);
        map.put("navy", 128);
        map.put("olive", 8421376);
        map.put("purple", 8388736);
        map.put("red", 16711680);
        map.put("silver", 12632256);
        map.put("teal", 32896);
        map.put("white", 16777215);
        map.put("yellow", 16776960);
    }

    public static int b(String str) {
        int i16;
        int i17;
        Integer num = (Integer) f346866e.get(str.toLowerCase());
        if (num != null) {
            return num.intValue();
        }
        try {
            String string = str.toString();
            int length = string.length();
            if ('-' == string.charAt(0)) {
                i17 = -1;
                i16 = 1;
            } else {
                i16 = 0;
                i17 = 1;
            }
            int i18 = 16;
            if ('0' == string.charAt(i16)) {
                if (i16 == length - 1) {
                    return 0;
                }
                int i19 = i16 + 1;
                char cCharAt = string.charAt(i19);
                if ('x' == cCharAt || 'X' == cCharAt) {
                    i16 += 2;
                } else {
                    i18 = 8;
                    i16 = i19;
                }
            } else if ('#' == string.charAt(i16)) {
                i16++;
            } else {
                i18 = 10;
            }
            return Integer.parseInt(string.substring(i16), i18) * i17;
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public static void d(Editable editable) {
        int length = editable.length();
        if ((length < 1 || editable.charAt(length - 1) != '\n') && length != 0) {
            editable.append("\n");
            editable.setSpan(f.f346857a, editable.length() - 1, editable.length(), 33);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(boolean r7) {
        /*
            r6 = this;
            java.util.Stack r0 = r6.f346867a
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L4b
            java.lang.Object r1 = r0.peek()
            vl4.a r1 = (vl4.a) r1
            vl4.s r2 = r1.f384364a
            r3 = 0
            r4 = 1
            if (r7 == 0) goto L20
            r2.getClass()
            vl4.s r5 = vl4.s.NOTEOL
            if (r2 != r5) goto L1d
            r5 = r4
            goto L1e
        L1d:
            r5 = r3
        L1e:
            if (r5 != 0) goto L34
        L20:
            if (r7 != 0) goto L2c
            r2.getClass()
            vl4.s r5 = vl4.s.NOTEUL
            if (r2 != r5) goto L2a
            r3 = r4
        L2a:
            if (r3 != 0) goto L34
        L2c:
            if (r7 != 0) goto L45
            boolean r2 = r2.h()
            if (r2 == 0) goto L45
        L34:
            int r7 = r1.f384366c
            if (r7 <= r4) goto L41
            int r7 = r7 - r4
            r1.f384366c = r7
            int r7 = r1.f384365b
            int r7 = r7 - r4
            r1.f384365b = r7
            goto L4b
        L41:
            r0.pop()
            goto L4b
        L45:
            r0.pop()
            r6.a(r7)
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rl4.m.a(boolean):void");
    }

    public final Object c(Editable editable, Class cls) {
        Object[] spans = editable.getSpans(0, editable.length(), cls);
        if (spans.length == 0) {
            return null;
        }
        return spans[spans.length - 1];
    }

    public final void e(boolean z16, s sVar) {
        if (z16) {
            sVar = s.NOTEOL;
        }
        Stack stack = this.f346867a;
        vl4.a aVar = stack.isEmpty() ? null : (vl4.a) stack.peek();
        if (aVar == null) {
            stack.push(new vl4.a(sVar, 1, 1));
        } else if (aVar.f384364a != sVar) {
            stack.push(new vl4.a(sVar, aVar.f384365b + 1, 1));
        } else {
            aVar.f384365b++;
            aVar.f384366c++;
        }
    }

    @Override // android.text.Html.TagHandler
    public void handleTag(boolean z16, String str, Editable editable, XMLReader xMLReader) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int iB;
        int iB2;
        String strSubstring;
        String strSubstring2;
        HashMap map = this.f346868b;
        map.clear();
        try {
            Field declaredField = xMLReader.getClass().getDeclaredField("theNewElement");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(xMLReader);
            Field declaredField2 = obj.getClass().getDeclaredField("theAtts");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            Field declaredField3 = obj2.getClass().getDeclaredField("data");
            declaredField3.setAccessible(true);
            String[] strArr = (String[]) declaredField3.get(obj2);
            Field declaredField4 = obj2.getClass().getDeclaredField("length");
            declaredField4.setAccessible(true);
            int iIntValue = ((Integer) declaredField4.get(obj2)).intValue();
            for (int i16 = 0; i16 < iIntValue; i16++) {
                int i17 = i16 * 5;
                map.put(strArr[i17 + 1], strArr[i17 + 4]);
            }
        } catch (Exception unused) {
        }
        if (z16) {
            boolean zEqualsIgnoreCase = str.equalsIgnoreCase("wx-ul");
            s sVar = s.NOTEUL;
            if (zEqualsIgnoreCase) {
                e(false, sVar);
            } else {
                boolean zEqualsIgnoreCase2 = str.equalsIgnoreCase("wx-ol");
                s sVar2 = s.NOTEOL;
                if (zEqualsIgnoreCase2) {
                    e(true, sVar2);
                } else {
                    boolean zEqualsIgnoreCase3 = str.equalsIgnoreCase("wn-todo");
                    Stack stack = this.f346867a;
                    if (zEqualsIgnoreCase3) {
                        stack.push(new vl4.a(s.NOTETODO, 1, 1));
                        String str2 = (String) map.get("checked");
                        Object kVar = new k(((vl4.a) stack.peek()).f384365b, false, !x8.K0(str2) && str2.equals("1"));
                        int length = editable.length();
                        editable.setSpan(kVar, length, length, 17);
                    } else {
                        Object lVar = null;
                        if (str.equalsIgnoreCase("wx-li")) {
                            String str3 = (String) map.get("done");
                            boolean z17 = !x8.K0(str3) && str3.equals("true");
                            if (stack.isEmpty()) {
                                lVar = new l(0, false);
                            } else {
                                vl4.a aVar = (vl4.a) stack.peek();
                                s sVar3 = aVar.f384364a;
                                int i18 = aVar.f384365b;
                                sVar3.getClass();
                                if (sVar3 == sVar2) {
                                    lVar = new j(i18, false);
                                } else if (sVar3 == sVar) {
                                    lVar = new l(i18, false);
                                } else if (sVar3.h()) {
                                    lVar = new k(i18, false, z17);
                                }
                            }
                            if (lVar != null) {
                                int length2 = editable.length();
                                editable.setSpan(lVar, length2, length2, 17);
                            }
                        } else if (str.equalsIgnoreCase("wx-font") || str.equalsIgnoreCase("span")) {
                            String str4 = (String) map.get("style");
                            int i19 = Integer.MIN_VALUE;
                            if (str4 != null) {
                                strSubstring = null;
                                strSubstring2 = null;
                                for (String str5 : str4.toLowerCase(Locale.ENGLISH).split(";")) {
                                    if (str5.startsWith("font-size")) {
                                        Matcher matcher = f346864c.matcher(str5);
                                        if (matcher.find(0)) {
                                            try {
                                                i19 = Integer.parseInt(str5.substring(matcher.start(), matcher.end()));
                                            } catch (NumberFormatException unused2) {
                                            }
                                        }
                                    } else {
                                        boolean zStartsWith = str5.startsWith("color");
                                        Pattern pattern = f346865d;
                                        if (zStartsWith) {
                                            Matcher matcher2 = pattern.matcher(str5);
                                            if (matcher2.find(0)) {
                                                strSubstring = str5.substring(matcher2.start(), matcher2.end());
                                            }
                                        } else if (str5.startsWith("background-color")) {
                                            Matcher matcher3 = pattern.matcher(str5);
                                            if (matcher3.find(0)) {
                                                strSubstring2 = str5.substring(matcher3.start(), matcher3.end());
                                            }
                                        }
                                    }
                                }
                            } else {
                                strSubstring = null;
                                strSubstring2 = null;
                            }
                            String str6 = (String) map.get("face");
                            int length3 = editable.length();
                            g gVar = new g(null);
                            gVar.f346858a = i19;
                            gVar.f346859b = strSubstring;
                            gVar.f346860c = strSubstring2;
                            gVar.f346861d = str6;
                            editable.setSpan(gVar, length3, length3, 17);
                        } else if (str.equalsIgnoreCase("wx-b")) {
                            Object eVar = new e(null);
                            int length4 = editable.length();
                            editable.setSpan(eVar, length4, length4, 17);
                        } else if (str.equalsIgnoreCase("wx-mark")) {
                            Object hVar = new h(null);
                            int length5 = editable.length();
                            editable.setSpan(hVar, length5, length5, 17);
                        } else if (str.equalsIgnoreCase("wx-p") || str.equalsIgnoreCase("wx-div")) {
                            d(editable);
                        }
                    }
                }
            }
        } else {
            if (str.equalsIgnoreCase("wx-ul")) {
                a(false);
            } else if (str.equalsIgnoreCase("wx-ol")) {
                a(true);
            } else if (str.equalsIgnoreCase("wn-todo")) {
                i iVar = (i) c(editable, i.class);
                if (iVar != null) {
                    if (editable.length() == 0 || editable.charAt(editable.length() - 1) != '\n') {
                        editable.append('\n');
                    }
                    int spanStart = editable.getSpanStart(iVar);
                    int length6 = editable.length();
                    if (!iVar.f346862a) {
                        editable.setSpan(new vl4.l(((k) iVar).f346863b, tl4.b.b(), spanStart == length6, false, false), spanStart, length6, 33);
                    }
                    editable.removeSpan(iVar);
                }
            } else if (str.equalsIgnoreCase("wx-li")) {
                i iVar2 = (i) c(editable, i.class);
                if (iVar2 != null) {
                    if (editable.length() == 0 || editable.charAt(editable.length() - 1) != '\n') {
                        editable.append('\n');
                    }
                    int spanStart2 = editable.getSpanStart(iVar2);
                    int length7 = editable.length();
                    if (!iVar2.f346862a) {
                        int iB3 = tl4.b.b();
                        editable.setSpan(iVar2 instanceof j ? new n(1, iB3, spanStart2 == length7, false, false) : new vl4.d(iB3, spanStart2 == length7, false, false), spanStart2, length7, 33);
                    }
                    editable.removeSpan(iVar2);
                }
            } else if (str.equalsIgnoreCase("wx-font") || str.equalsIgnoreCase("span")) {
                int length8 = editable.length();
                Object objC = c(editable, g.class);
                if (objC != null) {
                    int spanStart3 = editable.getSpanStart(objC);
                    editable.removeSpan(objC);
                    if (spanStart3 != length8) {
                        g gVar2 = (g) objC;
                        if (!TextUtils.isEmpty(gVar2.f346861d)) {
                            editable.setSpan(new TypefaceSpan(gVar2.f346861d), spanStart3, length8, 33);
                        }
                        int i26 = gVar2.f346858a;
                        if (i26 > 0) {
                            editable.setSpan(new AbsoluteSizeSpan(Math.round(i26 * tl4.b.a())), spanStart3, length8, 33);
                        }
                        if ((!TextUtils.isEmpty(gVar2.f346859b)) && (iB2 = b(gVar2.f346859b)) != -1) {
                            editable.setSpan(new ForegroundColorSpan(iB2 | (-16777216)), spanStart3, length8, 33);
                        }
                        if ((!TextUtils.isEmpty(gVar2.f346860c)) && (iB = b(gVar2.f346860c)) != -1) {
                            editable.setSpan(new BackgroundColorSpan(iB | (-16777216)), spanStart3, length8, 33);
                        }
                    }
                }
            } else if (str.equalsIgnoreCase("wx-b")) {
                Object boldSpan = new BoldSpan();
                int length9 = editable.length();
                Object objC2 = c(editable, e.class);
                int spanStart4 = editable.getSpanStart(objC2);
                editable.removeSpan(objC2);
                if (spanStart4 != length9) {
                    editable.setSpan(boldSpan, spanStart4, length9, 33);
                }
            } else if (str.equalsIgnoreCase("wx-mark")) {
                Object highlightSpan = new HighlightSpan();
                int length10 = editable.length();
                Object objC3 = c(editable, h.class);
                int spanStart5 = editable.getSpanStart(objC3);
                editable.removeSpan(objC3);
                if (spanStart5 != length10) {
                    editable.setSpan(highlightSpan, spanStart5, length10, 33);
                }
            } else if (str.equalsIgnoreCase("wx-p")) {
                d(editable);
            } else {
                str.equalsIgnoreCase("wx-div");
            }
            map.clear();
        }
        a.f346855b = editable;
    }
}
