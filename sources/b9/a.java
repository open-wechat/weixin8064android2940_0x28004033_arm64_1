package b9;

import j9.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import y8.d;

/* loaded from: classes15.dex */
public final class a extends y8.b {

    /* renamed from: r */
    public static final Pattern f13084r = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)(?::|\\.)(\\d+)");

    /* renamed from: m */
    public final boolean f13085m;

    /* renamed from: n */
    public int f13086n;

    /* renamed from: o */
    public int f13087o;

    /* renamed from: p */
    public int f13088p;

    /* renamed from: q */
    public int f13089q;

    public a(List list) {
        String strD;
        super("SsaDecoder");
        if (list == null) {
            this.f13085m = false;
            return;
        }
        this.f13085m = true;
        String str = new String((byte[]) list.get(0));
        j9.a.a(str.startsWith("Format: "));
        g(str);
        p pVar = new p((byte[]) list.get(1));
        do {
            strD = pVar.d();
            if (strD == null) {
                return;
            }
        } while (!strD.startsWith("[Events]"));
    }

    public static long h(String str) {
        Matcher matcher = f13084r.matcher(str);
        if (matcher.matches()) {
            return (Long.parseLong(matcher.group(1)) * 60 * 60 * 1000000) + (Long.parseLong(matcher.group(2)) * 60 * 1000000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * 10000);
        }
        return -9223372036854775807L;
    }

    @Override // y8.b
    public d f(byte[] bArr, int i16, boolean z16) {
        long jH;
        String strD;
        ArrayList arrayList = new ArrayList();
        long[] jArrCopyOf = new long[32];
        p pVar = new p(bArr, i16);
        boolean z17 = this.f13085m;
        if (!z17) {
            do {
                strD = pVar.d();
                if (strD == null) {
                    break;
                }
            } while (!strD.startsWith("[Events]"));
        }
        int i17 = 0;
        while (true) {
            String strD2 = pVar.d();
            if (strD2 == null) {
                y8.a[] aVarArr = new y8.a[arrayList.size()];
                arrayList.toArray(aVarArr);
                return new b(aVarArr, Arrays.copyOf(jArrCopyOf, i17));
            }
            if (!z17 && strD2.startsWith("Format: ")) {
                g(strD2);
            } else if (strD2.startsWith("Dialogue: ") && this.f13086n != 0) {
                String[] strArrSplit = strD2.substring(10).split(",", this.f13086n);
                long jH2 = h(strArrSplit[this.f13087o]);
                if (jH2 != -9223372036854775807L) {
                    String str = strArrSplit[this.f13088p];
                    if (str.trim().isEmpty()) {
                        jH = -9223372036854775807L;
                    } else {
                        jH = h(str);
                        if (jH == -9223372036854775807L) {
                        }
                    }
                    arrayList.add(new y8.a(strArrSplit[this.f13089q].replaceAll("\\{.*?\\}", "").replaceAll("\\\\N", "\n").replaceAll("\\\\n", "\n")));
                    if (i17 == jArrCopyOf.length) {
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i17 * 2);
                    }
                    int i18 = i17 + 1;
                    jArrCopyOf[i17] = jH2;
                    if (jH != -9223372036854775807L) {
                        arrayList.add(null);
                        if (i18 == jArrCopyOf.length) {
                            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i18 * 2);
                        }
                        i17 = i18 + 1;
                        jArrCopyOf[i18] = jH;
                    } else {
                        i17 = i18;
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 8
            java.lang.String r6 = r6.substring(r0)
            java.lang.String r0 = ","
            java.lang.String[] r6 = android.text.TextUtils.split(r6, r0)
            int r0 = r6.length
            r5.f13086n = r0
            r0 = -1
            r5.f13087o = r0
            r5.f13088p = r0
            r5.f13089q = r0
            r1 = 0
            r2 = r1
        L18:
            int r3 = r5.f13086n
            if (r2 >= r3) goto L61
            r3 = r6[r2]
            java.lang.String r3 = r3.trim()
            java.lang.String r3 = j9.d0.k(r3)
            r3.getClass()
            int r4 = r3.hashCode()
            switch(r4) {
                case 100571: goto L48;
                case 3556653: goto L3d;
                case 109757538: goto L32;
                default: goto L30;
            }
        L30:
            r3 = r0
            goto L52
        L32:
            java.lang.String r4 = "start"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L3b
            goto L30
        L3b:
            r3 = 2
            goto L52
        L3d:
            java.lang.String r4 = "text"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L46
            goto L30
        L46:
            r3 = 1
            goto L52
        L48:
            java.lang.String r4 = "end"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L51
            goto L30
        L51:
            r3 = r1
        L52:
            switch(r3) {
                case 0: goto L5c;
                case 1: goto L59;
                case 2: goto L56;
                default: goto L55;
            }
        L55:
            goto L5e
        L56:
            r5.f13087o = r2
            goto L5e
        L59:
            r5.f13089q = r2
            goto L5e
        L5c:
            r5.f13088p = r2
        L5e:
            int r2 = r2 + 1
            goto L18
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b9.a.g(java.lang.String):void");
    }
}
