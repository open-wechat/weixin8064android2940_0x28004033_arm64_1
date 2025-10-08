package tv;

import android.content.Context;
import android.util.Base64;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.d8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import iw1.e0;
import nt0.u6;
import r53.i3;
import rg0.j1;
import uv.f0;
import wq4.ad0;

@cv4.b
/* loaded from: classes7.dex */
public final class y extends bv4.w implements f0 {
    public void aa() {
        m2.j("MicroMsg.MsgTraceHelper", "clearScene() called", null);
        rl1.a.f346848c = 2;
    }

    public String da(long j16, i8 i8Var) {
        if (i8Var == null) {
            return "";
        }
        String strC = zu4.o.c(i8Var);
        String strB = zu4.o.b(i8Var);
        long createTime = i8Var.getCreateTime();
        ad0 ad0Var = new ad0();
        ad0Var.set(2, ah0.v.t(j16));
        if (strC == null) {
            strC = "";
        }
        ad0Var.set(0, strC);
        ad0Var.set(1, strB != null ? strB : "");
        ad0Var.set(3, Long.valueOf(createTime / 1000));
        String strEncodeToString = Base64.encodeToString(ad0Var.toByteArray(), 2);
        kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public void db(int i16) {
        m2.j("MicroMsg.MsgTraceHelper", "setScene() called with: scene = " + i16, null);
        rl1.a.f346848c = i16;
    }

    public String fa(String str, String str2, String str3) {
        if (!(str2 == null || str2.length() == 0)) {
            if (!(str3 == null || str3.length() == 0)) {
                m2.j("MicroMsg.MsgTracerService", "tryInsertMessageTracebackInfo() called with: msgSource = " + str + ", svrMsgId = " + str2 + ", talkerUsername = " + str3, null);
                rl1.a aVar = rl1.a.f346846a;
                u6 u6Var = new u6();
                i8 i8VarH2 = ((u1) ((i3) j1.s(i3.class))).Ka().H2(str3, d8.b(str2));
                u6Var.f314487b = i8VarH2.getMsgId();
                u6Var.f314488c = i8VarH2.V0();
                return aVar.b(str, u6Var);
            }
        }
        m2.j("MicroMsg.MsgTracerService", "tryInsertMessageTracebackInfo() called with: msgSource = " + str + ", svrMsgId = " + str2 + ", talkerUsername = " + str3, null);
        return str == null ? "" : str;
    }

    public String ga(String str, u6 u6Var) {
        return rl1.a.f346846a.b(str, u6Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:47|(1:49)|50|(2:241|51)|(8:(1:53)(16:54|55|(13:237|72|(1:74)(1:75)|76|(1:78)(1:79)|80|81|235|82|(2:84|(2:86|(2:88|(4:115|(1:117)(1:118)|(1:120)(1:121)|122)(2:92|(4:107|(1:109)(1:110)|(1:112)(1:113)|114)(2:94|(2:96|(1:98)(0))(4:99|(1:101)(1:102)|(1:104)(1:105)|106))))(4:123|(1:125)(1:126)|(1:128)(1:129)|130))(4:131|(1:133)(1:134)|(1:136)(1:137)|138))(3:139|(1:141)(1:142)|143)|(1:149)(1:148)|(1:151)|152)|160|243|161|(6:166|(1:168)(1:169)|(1:171)(1:172)|173|(1:179)(1:178)|(1:181))|185|239|186|(1:188)|189|(1:191)|192|(1:197)(1:196)|(5:199|(1:204)(1:203)|205|(3:208|(1:210)(1:211)|212)(1:207)|213))|239|186|(0)|189|(0)|192|(3:194|197|(0))(0))|71|160|243|161|(1:163)(6:164|166|(0)(0)|(0)(0)|173|(4:175|177|179|(0))(0))|185) */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x031d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x031e, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgTraceHelper", r0, r4, new java.lang.Object[0]);
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0230 A[Catch: all -> 0x02c5, TryCatch #1 {all -> 0x02c5, blocks: (B:82:0x01a3, B:145:0x02b3, B:151:0x02bf, B:99:0x0214, B:101:0x021e, B:106:0x0229, B:105:0x0225, B:107:0x0230, B:109:0x023a, B:114:0x0246, B:113:0x0241, B:115:0x024d, B:117:0x0257, B:122:0x0263, B:121:0x025e, B:123:0x0269, B:125:0x0273, B:130:0x027f, B:129:0x027a, B:131:0x0285, B:133:0x028d, B:138:0x0299, B:137:0x0294, B:139:0x029f, B:143:0x02ac, B:142:0x02aa), top: B:235:0x01a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02ea A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02eb A[Catch: all -> 0x031d, TryCatch #5 {all -> 0x031d, blocks: (B:161:0x02e0, B:164:0x02eb, B:166:0x02f1, B:168:0x02f9, B:173:0x0307, B:175:0x030d, B:181:0x0319, B:172:0x0301), top: B:243:0x02e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02f9 A[Catch: all -> 0x031d, TryCatch #5 {all -> 0x031d, blocks: (B:161:0x02e0, B:164:0x02eb, B:166:0x02f1, B:168:0x02f9, B:173:0x0307, B:175:0x030d, B:181:0x0319, B:172:0x0301), top: B:243:0x02e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0301 A[Catch: all -> 0x031d, TryCatch #5 {all -> 0x031d, blocks: (B:161:0x02e0, B:164:0x02eb, B:166:0x02f1, B:168:0x02f9, B:173:0x0307, B:175:0x030d, B:181:0x0319, B:172:0x0301), top: B:243:0x02e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0319 A[Catch: all -> 0x031d, TRY_LEAVE, TryCatch #5 {all -> 0x031d, blocks: (B:161:0x02e0, B:164:0x02eb, B:166:0x02f1, B:168:0x02f9, B:173:0x0307, B:175:0x030d, B:181:0x0319, B:172:0x0301), top: B:243:0x02e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x034a A[Catch: Exception -> 0x03b6, TryCatch #3 {Exception -> 0x03b6, blocks: (B:186:0x0326, B:189:0x0332, B:192:0x0341, B:194:0x034a, B:196:0x0356, B:199:0x035e, B:201:0x0369, B:203:0x0375, B:205:0x037f, B:213:0x03ae, B:208:0x0391, B:210:0x0397, B:212:0x03a7), top: B:239:0x0326 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x035e A[Catch: Exception -> 0x03b6, TryCatch #3 {Exception -> 0x03b6, blocks: (B:186:0x0326, B:189:0x0332, B:192:0x0341, B:194:0x034a, B:196:0x0356, B:199:0x035e, B:201:0x0369, B:203:0x0375, B:205:0x037f, B:213:0x03ae, B:208:0x0391, B:210:0x0397, B:212:0x03a7), top: B:239:0x0326 }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [dm.g, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ma(com.tencent.mm.storage.i8 r25, nt0.u6 r26) {
        /*
            Method dump skipped, instructions count: 1058
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tv.y.ma(com.tencent.mm.storage.i8, nt0.u6):void");
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        if (((oy1.e) ((e0) n0.c(e0.class))).sa(iw1.c0.clicfg_msgtrace_tmpnode_enable, 0) == 1) {
            rl1.a.f346847b = true;
        }
    }
}
