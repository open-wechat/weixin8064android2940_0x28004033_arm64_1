package lm;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import java.util.regex.Pattern;
import r53.a4;
import r53.i3;
import rg0.j1;
import x90.x;

/* loaded from: classes7.dex */
public class s implements a4 {

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f298733d = Pattern.compile("\\$\\{(.+)\\}");

    public static CharSequence b(String str, String str2, boolean z16) {
        String strI0;
        j1.i();
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str2, true);
        if (!z16 || x8.K0(d3VarN.F0())) {
            String strH1 = d3VarN.h1();
            e2 e2VarG0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(str);
            strI0 = e2VarG0 == null ? null : e2VarG0.I0(strH1);
        } else {
            strI0 = d3VarN.F0();
        }
        if (x8.K0(strI0)) {
            strI0 = d3VarN.F0();
        }
        if (x8.K0(strI0)) {
            strI0 = d3VarN.k2();
        }
        if (x8.K0(strI0)) {
            strI0 = d3VarN.h1();
        }
        x xVar = (x) n0.c(x.class);
        Context context = a3.f181960a;
        ((w90.e) xVar).getClass();
        return a0.i(context, strI0);
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x04a0 A[Catch: Exception -> 0x01a2, TryCatch #0 {Exception -> 0x01a2, blocks: (B:9:0x0022, B:11:0x0028, B:14:0x0037, B:17:0x0044, B:20:0x0066, B:23:0x0071, B:26:0x007c, B:29:0x0086, B:32:0x00b9, B:35:0x00c4, B:39:0x00db, B:41:0x011e, B:43:0x0122, B:46:0x0139, B:48:0x013f, B:50:0x0155, B:52:0x015f, B:54:0x017d, B:56:0x019b, B:62:0x01aa, B:65:0x01b6, B:67:0x01bc, B:69:0x01c2, B:71:0x0233, B:74:0x0240, B:76:0x0246, B:78:0x024c, B:137:0x0468, B:139:0x046e, B:141:0x0474, B:143:0x0480, B:149:0x049a, B:151:0x04a0, B:155:0x04ab, B:161:0x04c8, B:163:0x04e0, B:167:0x04e9, B:169:0x04ef, B:171:0x04f9, B:188:0x056e, B:172:0x0503, B:174:0x0509, B:176:0x0513, B:178:0x051d, B:179:0x0527, B:180:0x053b, B:182:0x0547, B:184:0x0552, B:186:0x0559, B:84:0x025f, B:87:0x028b, B:90:0x0298, B:93:0x02a5, B:96:0x02b2, B:98:0x02d7, B:101:0x02e2, B:106:0x0305, B:108:0x030f, B:111:0x0317, B:113:0x031c, B:115:0x0321, B:116:0x0343, B:118:0x0349, B:121:0x0376, B:126:0x03ed, B:127:0x03f4, B:124:0x039d, B:130:0x040e, B:132:0x0423, B:133:0x042a, B:134:0x0430, B:136:0x0436, B:107:0x030a, B:97:0x02c0, B:189:0x05ae), top: B:194:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x04e0 A[Catch: Exception -> 0x01a2, TryCatch #0 {Exception -> 0x01a2, blocks: (B:9:0x0022, B:11:0x0028, B:14:0x0037, B:17:0x0044, B:20:0x0066, B:23:0x0071, B:26:0x007c, B:29:0x0086, B:32:0x00b9, B:35:0x00c4, B:39:0x00db, B:41:0x011e, B:43:0x0122, B:46:0x0139, B:48:0x013f, B:50:0x0155, B:52:0x015f, B:54:0x017d, B:56:0x019b, B:62:0x01aa, B:65:0x01b6, B:67:0x01bc, B:69:0x01c2, B:71:0x0233, B:74:0x0240, B:76:0x0246, B:78:0x024c, B:137:0x0468, B:139:0x046e, B:141:0x0474, B:143:0x0480, B:149:0x049a, B:151:0x04a0, B:155:0x04ab, B:161:0x04c8, B:163:0x04e0, B:167:0x04e9, B:169:0x04ef, B:171:0x04f9, B:188:0x056e, B:172:0x0503, B:174:0x0509, B:176:0x0513, B:178:0x051d, B:179:0x0527, B:180:0x053b, B:182:0x0547, B:184:0x0552, B:186:0x0559, B:84:0x025f, B:87:0x028b, B:90:0x0298, B:93:0x02a5, B:96:0x02b2, B:98:0x02d7, B:101:0x02e2, B:106:0x0305, B:108:0x030f, B:111:0x0317, B:113:0x031c, B:115:0x0321, B:116:0x0343, B:118:0x0349, B:121:0x0376, B:126:0x03ed, B:127:0x03f4, B:124:0x039d, B:130:0x040e, B:132:0x0423, B:133:0x042a, B:134:0x0430, B:136:0x0436, B:107:0x030a, B:97:0x02c0, B:189:0x05ae), top: B:194:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04e9 A[Catch: Exception -> 0x01a2, TryCatch #0 {Exception -> 0x01a2, blocks: (B:9:0x0022, B:11:0x0028, B:14:0x0037, B:17:0x0044, B:20:0x0066, B:23:0x0071, B:26:0x007c, B:29:0x0086, B:32:0x00b9, B:35:0x00c4, B:39:0x00db, B:41:0x011e, B:43:0x0122, B:46:0x0139, B:48:0x013f, B:50:0x0155, B:52:0x015f, B:54:0x017d, B:56:0x019b, B:62:0x01aa, B:65:0x01b6, B:67:0x01bc, B:69:0x01c2, B:71:0x0233, B:74:0x0240, B:76:0x0246, B:78:0x024c, B:137:0x0468, B:139:0x046e, B:141:0x0474, B:143:0x0480, B:149:0x049a, B:151:0x04a0, B:155:0x04ab, B:161:0x04c8, B:163:0x04e0, B:167:0x04e9, B:169:0x04ef, B:171:0x04f9, B:188:0x056e, B:172:0x0503, B:174:0x0509, B:176:0x0513, B:178:0x051d, B:179:0x0527, B:180:0x053b, B:182:0x0547, B:184:0x0552, B:186:0x0559, B:84:0x025f, B:87:0x028b, B:90:0x0298, B:93:0x02a5, B:96:0x02b2, B:98:0x02d7, B:101:0x02e2, B:106:0x0305, B:108:0x030f, B:111:0x0317, B:113:0x031c, B:115:0x0321, B:116:0x0343, B:118:0x0349, B:121:0x0376, B:126:0x03ed, B:127:0x03f4, B:124:0x039d, B:130:0x040e, B:132:0x0423, B:133:0x042a, B:134:0x0430, B:136:0x0436, B:107:0x030a, B:97:0x02c0, B:189:0x05ae), top: B:194:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:202:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01a5  */
    @Override // r53.a4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.modelbase.q0 B6(java.lang.String r38, java.util.Map r39, com.tencent.mm.modelbase.p0 r40) {
        /*
            Method dump skipped, instructions count: 1484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lm.s.B6(java.lang.String, java.util.Map, com.tencent.mm.modelbase.p0):com.tencent.mm.modelbase.q0");
    }
}
