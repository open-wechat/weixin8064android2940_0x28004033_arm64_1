package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.b3;
import wq4.c3;
import wq4.z2;

/* loaded from: classes4.dex */
public class l0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f306724d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f306725e;

    /* renamed from: f */
    public final int f306726f;

    public l0(String str, int i16, int i17, int i18, z2 z2Var, c3 c3Var, int i19, String str2, int i26, int i27, int i28, int i29, int i36, com.tencent.mm.protobuf.g gVar, com.tencent.mm.protobuf.g gVar2, String str3) {
        this(str, i16, i17, i18, z2Var, c3Var, i19, str2, i26, i27, i28, i29, i36, gVar, gVar2, str3, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public final int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.ad.model.NetSceneAdExposure");
        this.f306725e = u0Var;
        int iDispatch = dispatch(sVar, this.f306724d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.ad.model.NetSceneAdExposure");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.ad.model.NetSceneAdExposure");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.ad.model.NetSceneAdExposure");
        return 1231;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.ad.model.NetSceneAdExposure");
        int i19 = this.f306726f;
        if (i17 != 0 || i18 != 0) {
            if (i19 == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2044, 2);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2044, 4);
            }
        }
        b3 b3Var = (b3) this.f306724d.f66621b.f66604a;
        m2.j("MicroMsg.NetSceneAdExposure", "netId=" + i16 + ", errType=" + i17 + ", errCode=" + i18 + ", errMsg=" + str + ", reportExposureType=" + i19 + ", resp=" + b3Var.f395263d + ", msg=" + b3Var.f395264e, null);
        this.f306725e.onSceneEnd(i17, i18, str, this);
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.ad.model.NetSceneAdExposure");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0284 A[Catch: all -> 0x0441, TryCatch #0 {all -> 0x0441, blocks: (B:179:0x027d, B:181:0x0284, B:183:0x0290, B:187:0x0305, B:191:0x0317, B:195:0x03a6, B:199:0x03bf, B:203:0x0406, B:202:0x0402, B:198:0x03b9, B:194:0x03a0, B:190:0x0314, B:186:0x0302, B:182:0x028a), top: B:213:0x027d }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x028a A[Catch: all -> 0x0441, TryCatch #0 {all -> 0x0441, blocks: (B:179:0x027d, B:181:0x0284, B:183:0x0290, B:187:0x0305, B:191:0x0317, B:195:0x03a6, B:199:0x03bf, B:203:0x0406, B:202:0x0402, B:198:0x03b9, B:194:0x03a0, B:190:0x0314, B:186:0x0302, B:182:0x028a), top: B:213:0x027d }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0302 A[Catch: all -> 0x0441, TryCatch #0 {all -> 0x0441, blocks: (B:179:0x027d, B:181:0x0284, B:183:0x0290, B:187:0x0305, B:191:0x0317, B:195:0x03a6, B:199:0x03bf, B:203:0x0406, B:202:0x0402, B:198:0x03b9, B:194:0x03a0, B:190:0x0314, B:186:0x0302, B:182:0x028a), top: B:213:0x027d }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0314 A[Catch: all -> 0x0441, TryCatch #0 {all -> 0x0441, blocks: (B:179:0x027d, B:181:0x0284, B:183:0x0290, B:187:0x0305, B:191:0x0317, B:195:0x03a6, B:199:0x03bf, B:203:0x0406, B:202:0x0402, B:198:0x03b9, B:194:0x03a0, B:190:0x0314, B:186:0x0302, B:182:0x028a), top: B:213:0x027d }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03a0 A[Catch: all -> 0x0441, TryCatch #0 {all -> 0x0441, blocks: (B:179:0x027d, B:181:0x0284, B:183:0x0290, B:187:0x0305, B:191:0x0317, B:195:0x03a6, B:199:0x03bf, B:203:0x0406, B:202:0x0402, B:198:0x03b9, B:194:0x03a0, B:190:0x0314, B:186:0x0302, B:182:0x028a), top: B:213:0x027d }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03b9 A[Catch: all -> 0x0441, TryCatch #0 {all -> 0x0441, blocks: (B:179:0x027d, B:181:0x0284, B:183:0x0290, B:187:0x0305, B:191:0x0317, B:195:0x03a6, B:199:0x03bf, B:203:0x0406, B:202:0x0402, B:198:0x03b9, B:194:0x03a0, B:190:0x0314, B:186:0x0302, B:182:0x028a), top: B:213:0x027d }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0402 A[Catch: all -> 0x0441, TryCatch #0 {all -> 0x0441, blocks: (B:179:0x027d, B:181:0x0284, B:183:0x0290, B:187:0x0305, B:191:0x0317, B:195:0x03a6, B:199:0x03bf, B:203:0x0406, B:202:0x0402, B:198:0x03b9, B:194:0x03a0, B:190:0x0314, B:186:0x0302, B:182:0x028a), top: B:213:0x027d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public l0(java.lang.String r23, int r24, int r25, int r26, wq4.z2 r27, wq4.c3 r28, int r29, java.lang.String r30, int r31, int r32, int r33, int r34, int r35, com.tencent.mm.protobuf.g r36, com.tencent.mm.protobuf.g r37, java.lang.String r38, mt3.v r39) {
        /*
            Method dump skipped, instructions count: 1101
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mt3.l0.<init>(java.lang.String, int, int, int, wq4.z2, wq4.c3, int, java.lang.String, int, int, int, int, int, com.tencent.mm.protobuf.g, com.tencent.mm.protobuf.g, java.lang.String, mt3.v):void");
    }
}
