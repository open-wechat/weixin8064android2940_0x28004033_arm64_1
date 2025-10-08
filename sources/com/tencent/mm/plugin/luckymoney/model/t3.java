package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.iz;
import wq4.uf5;

/* loaded from: classes8.dex */
public class t3 extends com.tencent.mm.sdk.event.n implements com.tencent.mm.modelbase.j1 {

    /* renamed from: d */
    public static final String f136910d = vj0.b.e() + "luckymoney/";

    public t3() {
        super(0);
    }

    public static String b(int i16) {
        return f136910d + "" + i16 + "/";
    }

    public static String f(int i16) {
        return b(i16) + "story/";
    }

    public static String l(int i16, int i17) {
        return f(i16) + "detail_video_" + i17 + ".mp4";
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    @Override // com.tencent.mm.sdk.event.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean callback(com.tencent.mm.sdk.event.IEvent r8) {
        /*
            r7 = this;
            com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent r8 = (com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent) r8
            boolean r0 = rg0.j1.a()
            r1 = 0
            if (r0 != 0) goto Lb
            goto L85
        Lb:
            dl.s2 r0 = r8.f51400g
            int r2 = r0.f214046a
            r3 = 58
            r4 = 991(0x3df, float:1.389E-42)
            java.lang.String r5 = "MicroMsg.LuckyMoneyEnvelopeResUpdateListener"
            if (r2 != r3) goto L59
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r0.f214047b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r6 = r0.f214048c
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r6}
            java.lang.String r3 = "luckyMoney resource file update, type: %s, subType: %s, filePath: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r3, r2)
            boolean r2 = rg0.j1.j()
            if (r2 != 0) goto L4a
            int r8 = r0.f214046a
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            int r2 = r0.f214047b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r0 = r0.f214048c
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r2, r0}
            java.lang.String r0 = "[-] kernel extension was not invoked, skip this time. type: %s, subType: %s, filePath: %s"
            com.tencent.mm.sdk.platformtools.m2.e(r5, r0, r8)
            goto L85
        L4a:
            com.tencent.mm.plugin.report.service.g0 r2 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r2.y(r4, r1)
            com.tencent.mm.plugin.luckymoney.model.q3 r2 = new com.tencent.mm.plugin.luckymoney.model.q3
            r2.<init>(r7, r8)
            java.lang.String r3 = "lucky_money_envelope_resource_checker"
            ot4.d.b(r2, r3)
        L59:
            int r2 = r0.f214046a
            r3 = 104(0x68, float:1.46E-43)
            if (r2 != r3) goto L85
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r0.f214047b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r0 = r0.f214048c
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r3, r0}
            java.lang.String r2 = "luckyMoney new year resource file update, type: %s, subType: %s, filePath: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r2, r0)
            com.tencent.mm.plugin.report.service.g0 r0 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r2 = 21
            r0.y(r4, r2)
            com.tencent.mm.plugin.luckymoney.model.r3 r0 = new com.tencent.mm.plugin.luckymoney.model.r3
            r0.<init>(r7, r8)
            java.lang.String r8 = "lucky_money_new_year_resource_checker"
            ot4.d.b(r0, r8)
        L85:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.model.t3.callback(com.tencent.mm.sdk.event.IEvent):boolean");
    }

    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeResUpdateListener", "resourceType.errType:%s\uff0cerrCode\uff1a%s", Integer.valueOf(i16), Integer.valueOf(i17));
        if ((n1Var instanceof com.tencent.mm.pluginsdk.res.downloader.checkresupdate.j0) && i16 == 0 && i17 == 0) {
            iz izVar = (iz) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
            if (x8.L0(izVar.f401981d)) {
                return;
            }
            for (uf5 uf5Var : izVar.f401981d) {
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(uf5Var.f411580d);
                LinkedList linkedList = uf5Var.f411581e;
                objArr[1] = x8.L0(linkedList) ? "null" : String.valueOf(linkedList.size());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeResUpdateListener", "resType\uff1a%d\uff0cresponses.size()\uff1a%s", objArr);
                if (uf5Var.f411580d == 58 && !x8.L0(linkedList)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeResUpdateListener", "real donwload envelope resource", null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(991, 16);
                }
                if (uf5Var.f411580d == 104 && !x8.L0(linkedList)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeResUpdateListener", "real donwload pag resource", null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(991, 20);
                }
            }
        }
    }
}
