package c9;

import android.text.Html;
import android.text.TextUtils;
import j9.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import y8.d;

/* loaded from: classes15.dex */
public final class a extends y8.b {

    /* renamed from: n */
    public static final Pattern f20919n = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))?\\s*");

    /* renamed from: m */
    public final StringBuilder f20920m;

    public a() {
        super("SubripDecoder");
        this.f20920m = new StringBuilder();
    }

    public static long g(Matcher matcher, int i16) {
        return ((Long.parseLong(matcher.group(i16 + 1)) * 60 * 60 * 1000) + (Long.parseLong(matcher.group(i16 + 2)) * 60 * 1000) + (Long.parseLong(matcher.group(i16 + 3)) * 1000) + Long.parseLong(matcher.group(i16 + 4))) * 1000;
    }

    @Override // y8.b
    public d f(byte[] bArr, int i16, boolean z16) throws NumberFormatException {
        ArrayList arrayList = new ArrayList();
        long[] jArrCopyOf = new long[32];
        p pVar = new p(bArr, i16);
        int i17 = 0;
        while (true) {
            String strD = pVar.d();
            if (strD == null) {
                break;
            }
            if (strD.length() != 0) {
                try {
                    Integer.parseInt(strD);
                    String strD2 = pVar.d();
                    if (strD2 == null) {
                        break;
                    }
                    Matcher matcher = f20919n.matcher(strD2);
                    if (matcher.matches()) {
                        boolean z17 = true;
                        long jG = g(matcher, 1);
                        if (i17 == jArrCopyOf.length) {
                            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i17 * 2);
                        }
                        int i18 = i17 + 1;
                        jArrCopyOf[i17] = jG;
                        if (TextUtils.isEmpty(matcher.group(6))) {
                            z17 = false;
                            i17 = i18;
                        } else {
                            long jG2 = g(matcher, 6);
                            if (i18 == jArrCopyOf.length) {
                                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i18 * 2);
                            }
                            i17 = i18 + 1;
                            jArrCopyOf[i18] = jG2;
                        }
                        StringBuilder sb6 = this.f20920m;
                        sb6.setLength(0);
                        while (true) {
                            String strD3 = pVar.d();
                            if (TextUtils.isEmpty(strD3)) {
                                break;
                            }
                            if (sb6.length() > 0) {
                                sb6.append("<br>");
                            }
                            sb6.append(strD3.trim());
                        }
                        arrayList.add(new y8.a(Html.fromHtml(sb6.toString())));
                        if (z17) {
                            arrayList.add(null);
                        }
                    }
                } catch (NumberFormatException unused) {
                    continue;
                }
            }
        }
        y8.a[] aVarArr = new y8.a[arrayList.size()];
        arrayList.toArray(aVarArr);
        return new b(aVarArr, Arrays.copyOf(jArrCopyOf, i17));
    }
}
