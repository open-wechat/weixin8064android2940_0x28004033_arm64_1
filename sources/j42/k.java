package j42;

import android.graphics.Color;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import com.tencent.mm.feature.sight.api.ISightJNIService;
import com.tencent.mm.plugin.finder.assist.q8;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.regex.Pattern;
import nt0.w1;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class k {
    public static final void a(String logPrefix, int i16) {
        boolean z16;
        kotlin.jvm.internal.o.g(logPrefix, "logPrefix");
        boolean z17 = true;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (!z16 && !vs4.c.a()) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
        }
        if (z17) {
            throw new RuntimeException(logPrefix + " type:" + i16 + " invalid");
        }
        m2.o("FinderExt", logPrefix + " type:" + i16 + " invalid", new Object[0]);
    }

    public static final String b(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        String input = wk5.n0.q0(str).toString();
        Pattern patternCompile = Pattern.compile("(\n\n[\\s]*\n)|(\n[\\s]*\n\n)");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        kotlin.jvm.internal.o.g(input, "input");
        String strReplaceAll = patternCompile.matcher(input).replaceAll("\n\n");
        kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
        Pattern patternCompile2 = Pattern.compile("(\r\n\r\n[\\s]*\r\n)|(\r\n[\\s]*\r\n\r\n)");
        kotlin.jvm.internal.o.f(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("\r\n\r\n");
        kotlin.jvm.internal.o.f(strReplaceAll2, "replaceAll(...)");
        Pattern patternCompile3 = Pattern.compile("[ ]{11,}");
        kotlin.jvm.internal.o.f(patternCompile3, "compile(...)");
        String strReplaceAll3 = patternCompile3.matcher(strReplaceAll2).replaceAll("          ");
        kotlin.jvm.internal.o.f(strReplaceAll3, "replaceAll(...)");
        return strReplaceAll3;
    }

    public static final oh5.l c(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        String strI = w6.i(str, false);
        kotlin.jvm.internal.o.d(strI);
        q8 q8Var = new q8(new ExifInterface(strI));
        StringBuilder sb6 = new StringBuilder("[getImageLocation] longitude:");
        Float f16 = q8Var.f97021c;
        sb6.append(f16);
        sb6.append(" latitude:");
        Float f17 = q8Var.f97020b;
        sb6.append(f17);
        m2.j("FinderExt", sb6.toString(), null);
        if (f17 == null || f16 == null) {
            return null;
        }
        return new oh5.l(Double.valueOf(f17.floatValue()), Double.valueOf(f16.floatValue()));
    }

    public static final String d(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        String string = wk5.n0.q0(str).toString();
        int I = wk5.n0.I(string, "\n", 0, false, 6, null);
        return I == -1 ? string : wk5.n0.X(string, I, string.length(), "\u2026").toString();
    }

    public static final com.tencent.mm.plugin.sight.base.b e(String str) throws IOException, IllegalArgumentException {
        if (str == null || str.length() == 0) {
            return null;
        }
        ((n90.e) ((com.tencent.mm.feature.sight.api.o) bv4.n0.c(com.tencent.mm.feature.sight.api.o.class))).getClass();
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
        if (bVarC == null) {
            bVarC = new com.tencent.mm.plugin.sight.base.b();
        }
        if (bVarC.f152633d <= 0 || bVarC.f152632c <= 0) {
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(w6.i(str, false));
                bVarC.f152632c = x8.O(mediaMetadataRetriever.extractMetadata(18), 0);
                bVarC.f152633d = x8.O(mediaMetadataRetriever.extractMetadata(19), 0);
                bVarC.f152631b = x8.O(mediaMetadataRetriever.extractMetadata(20), 0);
                bVarC.f152630a = x8.O(mediaMetadataRetriever.extractMetadata(9), 0);
                mediaMetadataRetriever.release();
            } catch (Exception unused) {
            }
        }
        int mp4RotateVFS = ((ISightJNIService) bv4.n0.c(ISightJNIService.class)).getMp4RotateVFS(str);
        m2.j("FinderExt", "width %d, height %d, rotate %d", Integer.valueOf(bVarC.f152632c), Integer.valueOf(bVarC.f152633d), Integer.valueOf(mp4RotateVFS));
        if (mp4RotateVFS == 90 || mp4RotateVFS == 270) {
            int i16 = bVarC.f152633d;
            bVarC.f152633d = bVarC.f152632c;
            bVarC.f152632c = i16;
        }
        return bVarC;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0079 A[Catch: all -> 0x00c6, TryCatch #0 {all -> 0x00c6, blocks: (B:50:0x0016, B:52:0x003e, B:54:0x0054, B:60:0x0062, B:63:0x007c, B:62:0x0079, B:64:0x007f, B:66:0x0097, B:67:0x00a2), top: B:71:0x0016 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final oh5.l f(java.lang.String r12) {
        /*
            java.lang.String r0 = "substring(...)"
            java.lang.String r1 = "[getVideoLocation] locationString "
            r2 = 0
            if (r12 == 0) goto L11
            int r3 = r12.length()
            if (r3 != 0) goto Lf
            goto L11
        Lf:
            r3 = r2
            goto L12
        L11:
            r3 = 1
        L12:
            r4 = 0
            if (r3 == 0) goto L16
            return r4
        L16:
            fo.d r3 = new fo.d     // Catch: java.lang.Throwable -> Lc6
            r3.<init>()     // Catch: java.lang.Throwable -> Lc6
            r3.setDataSource(r12)     // Catch: java.lang.Throwable -> Lc6
            r12 = 23
            java.lang.String r12 = r3.extractMetadata(r12)     // Catch: java.lang.Throwable -> Lc6
            r3.release()     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r3 = "FinderExt"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc6
            r5.<init>(r1)     // Catch: java.lang.Throwable -> Lc6
            r5.append(r12)     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Throwable -> Lc6
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r4)     // Catch: java.lang.Throwable -> Lc6
            boolean r1 = android.text.TextUtils.isEmpty(r12)     // Catch: java.lang.Throwable -> Lc6
            if (r1 != 0) goto Lc6
            kotlin.jvm.internal.o.d(r12)     // Catch: java.lang.Throwable -> Lc6
            char[] r12 = r12.toCharArray()     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r1 = "toCharArray(...)"
            kotlin.jvm.internal.o.f(r12, r1)     // Catch: java.lang.Throwable -> Lc6
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc6
            r1.<init>()     // Catch: java.lang.Throwable -> Lc6
            int r3 = r12.length     // Catch: java.lang.Throwable -> Lc6
            r5 = r2
        L52:
            if (r5 >= r3) goto L7f
            char r6 = r12[r5]     // Catch: java.lang.Throwable -> Lc6
            r7 = 43
            if (r6 == r7) goto L79
            r7 = 45
            if (r6 == r7) goto L79
            r7 = 46
            if (r6 == r7) goto L79
            java.lang.String r7 = ""
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc6
            r8.<init>()     // Catch: java.lang.Throwable -> Lc6
            r8.append(r6)     // Catch: java.lang.Throwable -> Lc6
            r8.append(r7)     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r7 = r8.toString()     // Catch: java.lang.Throwable -> Lc6
            boolean r7 = android.text.TextUtils.isDigitsOnly(r7)     // Catch: java.lang.Throwable -> Lc6
            if (r7 == 0) goto L7c
        L79:
            r1.append(r6)     // Catch: java.lang.Throwable -> Lc6
        L7c:
            int r5 = r5 + 1
            goto L52
        L7f:
            java.lang.String r12 = r1.toString()     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.o.f(r12, r1)     // Catch: java.lang.Throwable -> Lc6
            r7 = 43
            r8 = 0
            r9 = 0
            r10 = 6
            r11 = 0
            r6 = r12
            int r1 = wk5.n0.L(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> Lc6
            r3 = -1
            if (r3 != r1) goto La2
            r7 = 45
            r8 = 0
            r9 = 0
            r10 = 6
            r11 = 0
            r6 = r12
            int r1 = wk5.n0.L(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> Lc6
        La2:
            java.lang.String r2 = r12.substring(r2, r1)     // Catch: java.lang.Throwable -> Lc6
            kotlin.jvm.internal.o.f(r2, r0)     // Catch: java.lang.Throwable -> Lc6
            double r2 = java.lang.Double.parseDouble(r2)     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r12 = r12.substring(r1)     // Catch: java.lang.Throwable -> Lc6
            kotlin.jvm.internal.o.f(r12, r0)     // Catch: java.lang.Throwable -> Lc6
            double r0 = java.lang.Double.parseDouble(r12)     // Catch: java.lang.Throwable -> Lc6
            oh5.l r12 = new oh5.l     // Catch: java.lang.Throwable -> Lc6
            java.lang.Double r2 = java.lang.Double.valueOf(r2)     // Catch: java.lang.Throwable -> Lc6
            java.lang.Double r0 = java.lang.Double.valueOf(r0)     // Catch: java.lang.Throwable -> Lc6
            r12.<init>(r2, r0)     // Catch: java.lang.Throwable -> Lc6
            return r12
        Lc6:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: j42.k.f(java.lang.String):oh5.l");
    }

    public static final boolean g(String str) {
        String strA = k12.b.f285577e.A();
        if (str == null || str.length() == 0) {
            return false;
        }
        return (strA.length() > 0) && kotlin.jvm.internal.o.b(str, strA);
    }

    public static final boolean h(String str) {
        JSONObject jSONObjectOptJSONObject;
        if (str == null) {
            return false;
        }
        try {
            if ((str.length() > 0 ? str : null) == null || (jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("sns_ad")) == null) {
                return false;
            }
            return jSONObjectOptJSONObject.has("uxinfo");
        } catch (Exception e16) {
            m2.e("FinderExt", "isJsapiFromAd " + e16.getMessage(), null);
            return false;
        }
    }

    public static final boolean i(String str) {
        return x8.D0(str, w1.s());
    }

    public static final String j(String str, String name) {
        kotlin.jvm.internal.o.g(str, "<this>");
        kotlin.jvm.internal.o.g(name, "name");
        String pattern = "&?" + name + "=[^&]*";
        kotlin.jvm.internal.o.g(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(str).replaceAll("");
        kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public static final String k(String str) {
        String strB;
        if (str != null) {
            char[] cArr = z2.f182641a;
            strB = z2.b(str.getBytes());
        } else {
            strB = null;
        }
        return strB == null ? "" : strB;
    }

    public static final int l(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        try {
            return Color.parseColor(str);
        } catch (Throwable unused) {
            return -1;
        }
    }
}
