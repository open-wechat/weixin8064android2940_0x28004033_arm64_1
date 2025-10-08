package tp1;

import android.text.Editable;
import android.text.Html;
import java.util.HashMap;
import java.util.Stack;
import java.util.regex.Pattern;
import xp1.p;

/* loaded from: classes13.dex */
public class k implements Html.TagHandler {

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f366465c = Pattern.compile("\\d+");

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f366466d = Pattern.compile("#[a-f0-9]+");

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f366467e;

    /* renamed from: a, reason: collision with root package name */
    public final Stack f366468a = new Stack();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f366469b = new HashMap();

    static {
        HashMap map = new HashMap();
        f366467e = map;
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
        Integer num = (Integer) f366467e.get(str.toLowerCase());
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

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(boolean r7) {
        /*
            r6 = this;
            java.util.Stack r0 = r6.f366468a
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L4b
            java.lang.Object r1 = r0.peek()
            xp1.a r1 = (xp1.a) r1
            xp1.p r2 = r1.f425790a
            r3 = 0
            r4 = 1
            if (r7 == 0) goto L20
            r2.getClass()
            xp1.p r5 = xp1.p.NOTEOL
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
            xp1.p r5 = xp1.p.NOTEUL
            if (r2 != r5) goto L2a
            r3 = r4
        L2a:
            if (r3 != 0) goto L34
        L2c:
            if (r7 != 0) goto L45
            boolean r2 = r2.h()
            if (r2 == 0) goto L45
        L34:
            int r7 = r1.f425792c
            if (r7 <= r4) goto L41
            int r7 = r7 - r4
            r1.f425792c = r7
            int r7 = r1.f425791b
            int r7 = r7 - r4
            r1.f425791b = r7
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
        throw new UnsupportedOperationException("Method not decompiled: tp1.k.a(boolean):void");
    }

    public final Object c(Editable editable, Class cls) {
        Object[] spans = editable.getSpans(0, editable.length(), cls);
        if (spans.length == 0) {
            return null;
        }
        return spans[spans.length - 1];
    }

    public final void d(boolean z16, p pVar) {
        if (z16) {
            pVar = p.NOTEOL;
        }
        Stack stack = this.f366468a;
        xp1.a aVar = stack.isEmpty() ? null : (xp1.a) stack.peek();
        if (aVar == null) {
            stack.push(new xp1.a(pVar, 1, 1));
        } else if (aVar.f425790a != pVar) {
            stack.push(new xp1.a(pVar, aVar.f425791b + 1, 1));
        } else {
            aVar.f425791b++;
            aVar.f425792c++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0308  */
    @Override // android.text.Html.TagHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void handleTag(boolean r23, java.lang.String r24, android.text.Editable r25, org.xml.sax.XMLReader r26) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 1016
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tp1.k.handleTag(boolean, java.lang.String, android.text.Editable, org.xml.sax.XMLReader):void");
    }
}
