package to2;

/* loaded from: classes2.dex */
public final class c2 {
    public c2(kotlin.jvm.internal.i iVar) {
    }

    public static /* synthetic */ String b(c2 c2Var, long j16, String str, String str2, int i16, int i17, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            j16 = 0;
        }
        return c2Var.a(j16, (i18 & 2) != 0 ? null : str, (i18 & 4) != 0 ? null : str2, (i18 & 8) != 0 ? 0 : i16, (i18 & 16) != 0 ? 0 : i17);
    }

    public final String a(long j16, String str, String str2, int i16, int i17) {
        if (j16 != 0) {
            str = ah0.v.t(j16);
        } else if (str == null) {
            str = "0";
        }
        String str3 = str + '_' + i16 + '_' + i17;
        if (str2 == null || str2.length() == 0) {
            return str3;
        }
        return str3 + '_' + str2;
    }
}
