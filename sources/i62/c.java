package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedList;
import java.util.List;
import wq4.f21;
import wq4.g21;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class c extends rb2.y {

    /* renamed from: u, reason: collision with root package name */
    public final int f267304u;

    /* renamed from: v, reason: collision with root package name */
    public final String f267305v;

    /* renamed from: w, reason: collision with root package name */
    public final String f267306w;

    /* renamed from: x, reason: collision with root package name */
    public final zb5.j0 f267307x;

    /* renamed from: y, reason: collision with root package name */
    public final f21 f267308y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f267309z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't wrap try/catch for region: R(32:110|(1:112)(1:113)|114|(1:116)(1:117)|118|(27:120|(49:122|(0)|146|242|147|(1:149)(1:151)|152|(1:156)|157|(1:164)(1:163)|165|236|166|(1:168)|169|(1:171)|172|(1:174)|175|176|238|177|(1:181)|182|(1:184)|185|(1:187)|188|(1:190)|191|(1:193)(1:194)|195|(1:197)(1:198)|199|(1:201)(1:202)|203|(1:205)(1:206)|207|(1:209)(1:210)|211|(1:213)(1:214)|215|(1:217)(1:218)|219|220|240|221|230|(1:248)(2:233|234))(1:125)|126|(2:144|145)|146|242|147|(0)(0)|152|(2:154|156)(0)|157|(2:159|164)(0)|165|236|166|(0)|169|(0)|172|(0)|175|176|238|177|(26:179|181|182|(0)|185|(0)|188|(0)|191|(0)(0)|195|(0)(0)|199|(0)(0)|203|(0)(0)|207|(0)(0)|211|(0)(0)|215|(0)(0)|219|220|240|221)(0)|230|(0)(0))(1:131)|132|(27:134|(1:137)|138|(0)(1:143)|146|242|147|(0)(0)|152|(0)(0)|157|(0)(0)|165|236|166|(0)|169|(0)|172|(0)|175|176|238|177|(0)(0)|230|(0)(0))(0)|145|146|242|147|(0)(0)|152|(0)(0)|157|(0)(0)|165|236|166|(0)|169|(0)|172|(0)|175|176|238|177|(0)(0)|230|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x082b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x082c, code lost:
    
        r1 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x082f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0830, code lost:
    
        r1 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x043f A[PHI: r41
  0x043f: PHI (r41v2 java.lang.Class) = (r41v5 java.lang.Class), (r41v7 java.lang.Class), (r41v7 java.lang.Class) binds: [B:133:0x03e9, B:127:0x03d4, B:129:0x03db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0503 A[Catch: Exception -> 0x0516, TRY_LEAVE, TryCatch #3 {Exception -> 0x0516, blocks: (B:147:0x04fb, B:149:0x0503), top: B:242:0x04fb }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x05f4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x066f A[Catch: Exception -> 0x082b, TryCatch #1 {Exception -> 0x082b, blocks: (B:177:0x064e, B:179:0x066f, B:182:0x067b, B:185:0x06bf, B:188:0x06dd, B:191:0x0707, B:195:0x0719, B:199:0x072d, B:201:0x0740, B:203:0x074a, B:207:0x0763, B:211:0x077d, B:215:0x0793, B:217:0x07d3, B:219:0x07de), top: B:238:0x064e }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0740 A[Catch: Exception -> 0x082b, TryCatch #1 {Exception -> 0x082b, blocks: (B:177:0x064e, B:179:0x066f, B:182:0x067b, B:185:0x06bf, B:188:0x06dd, B:191:0x0707, B:195:0x0719, B:199:0x072d, B:201:0x0740, B:203:0x074a, B:207:0x0763, B:211:0x077d, B:215:0x0793, B:217:0x07d3, B:219:0x07de), top: B:238:0x064e }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0762  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x077c  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0791  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x07d3 A[Catch: Exception -> 0x082b, TryCatch #1 {Exception -> 0x082b, blocks: (B:177:0x064e, B:179:0x066f, B:182:0x067b, B:185:0x06bf, B:188:0x06dd, B:191:0x0707, B:195:0x0719, B:199:0x072d, B:201:0x0740, B:203:0x074a, B:207:0x0763, B:211:0x077d, B:215:0x0793, B:217:0x07d3, B:219:0x07de), top: B:238:0x064e }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x086b  */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public c(wq4.rq0 r27, java.lang.String r28, byte[] r29, long r30, long r32, java.lang.String r34, int r35, boolean r36, int r37, wq4.lh1 r38, int r39, wq4.al2 r40, java.lang.String r41, zb5.j0 r42, java.lang.String r43, wq4.kg1 r44, wq4.a02 r45, boolean r46, wq4.nu1 r47, wq4.i12 r48, long r49, wq4.qg1 r51) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2159
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i62.c.<init>(wq4.rq0, java.lang.String, byte[], long, long, java.lang.String, int, boolean, int, wq4.lh1, int, wq4.al2, java.lang.String, zb5.j0, java.lang.String, wq4.kg1, wq4.a02, boolean, wq4.nu1, wq4.i12, long, wq4.qg1):void");
    }

    @Override // qp2.j
    public List p() {
        f21 f21Var = this.f267308y;
        return ph5.c0.i(new oh5.l("offline", String.valueOf(f21Var.getBoolean(7))), new oh5.l(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, String.valueOf(f21Var.getInteger(5))));
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        g21 resp = (g21) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        String str2 = this.f267306w;
        long j16 = this.f344078t;
        if (i16 != 0 || i17 != 0) {
            m2.j(str2, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(j16, 23L);
        } else if (this.f267309z) {
            e();
            StringBuilder sb6 = new StringBuilder("[onCgiBack] errType=");
            sb6.append(i16);
            sb6.append(" errCode=");
            sb6.append(i17);
            sb6.append(" errMsg=");
            sb6.append(str);
            sb6.append(" resp curOnlineCount:");
            sb6.append(resp.getInteger(5));
            sb6.append(" cur_participant_count:");
            sb6.append(resp.getInteger(13));
            sb6.append(" liveInfoEnableFlag:");
            sb6.append(resp.getInteger(6));
            sb6.append(" liveCloseFlag:");
            sb6.append(resp.getInteger(7));
            sb6.append(" live_ext_flag:");
            sb6.append(resp.getInteger(11));
            sb6.append(" id: ");
            jp1 jp1Var = (jp1) resp.getCustom(3);
            sb6.append(jp1Var != null ? Long.valueOf(jp1Var.getLong(0)) : null);
            sb6.append(' ');
            jp1 jp1Var2 = (jp1) resp.getCustom(3);
            sb6.append(jp1Var2 != null ? Integer.valueOf(jp1Var2.getInteger(2)) : null);
            sb6.append(" msg:");
            LinkedList list = resp.getList(2);
            sb6.append(list != null ? Integer.valueOf(list.size()) : null);
            sb6.append(",interval:");
            sb6.append(resp.getInteger(17));
            sb6.append(", uniqueId:");
            sb6.append(this.f267305v);
            sb6.append(", playTogetherInfo=null:");
            sb6.append(((FinderJumpInfo) resp.getCustom(45)) == null);
            m2.j(str2, sb6.toString(), null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(j16, 22L);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(j16, 21L);
        this.f267307x.a(i16, i17, str, resp, this.f267304u, this.f267305v);
    }
}
