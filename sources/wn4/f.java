package wn4;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;
import ph5.z;

/* loaded from: classes10.dex */
public abstract class f {
    public static final e a(String originalContent, CharSequence selectedContent, int i16, int i17) {
        o.g(originalContent, "originalContent");
        o.g(selectedContent, "selectedContent");
        if (x8.K0(originalContent) || x8.J0(selectedContent) || o.b(originalContent, selectedContent)) {
            return null;
        }
        Pattern patternCompile = Pattern.compile("^[\\r\\n]+|[\\r\\n]+$");
        o.f(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(selectedContent).replaceAll("");
        o.f(strReplaceAll, "replaceAll(...)");
        int iCharCount = 0;
        if (strReplaceAll.length() == 0) {
            return null;
        }
        e eVar = new e();
        int[] array = strReplaceAll.codePoints().toArray();
        o.d(array);
        int iZ = z.Z(array);
        int I = z.I(array);
        char[] chars = Character.toChars(I);
        o.f(chars, "toChars(...)");
        eVar.t(new String(chars));
        char[] chars2 = Character.toChars(iZ);
        o.f(chars2, "toChars(...)");
        eVar.p(new String(chars2));
        if (originalContent.length() > 0) {
            if (strReplaceAll.length() > 0) {
                int i18 = 0;
                int i19 = 0;
                while (iCharCount < i17) {
                    int iCodePointAt = originalContent.codePointAt(iCharCount);
                    if (iCodePointAt == I) {
                        if (iCharCount < i16) {
                            i19++;
                        } else if (iCharCount == i16) {
                            eVar.u(i19);
                        }
                    }
                    if (iCodePointAt == iZ) {
                        i18++;
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                eVar.r(i18 - 1);
            }
        }
        char[] cArr = z2.f182641a;
        eVar.s(z2.b(strReplaceAll.getBytes()));
        return eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final wn4.d b(java.lang.String r13, wn4.e r14) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wn4.f.b(java.lang.String, wn4.e):wn4.d");
    }
}
