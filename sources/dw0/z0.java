package dw0;

import com.tencent.mm.modelbase.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.fa;
import com.tencent.mm.storage.i8;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes7.dex */
public class z0 implements i1 {

    /* renamed from: d, reason: collision with root package name */
    public static final Set f216768d = Collections.synchronizedSet(new HashSet());

    @Override // com.tencent.mm.modelbase.t0
    public void S6(com.tencent.mm.modelbase.r0 r0Var) {
        i8 i8Var = r0Var.f66658a;
        String strDa = ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).da(i8Var);
        m2.j("MicroMsg.VoiceMsgExtension", "onPreDelMessage " + strDa + " " + i8Var.V0(), null);
        if (!d3.y4(i8Var.V0())) {
            x0.e(i8Var, strDa);
            fa faVarDa = r0.da();
            faVarDa.getClass();
            if (!x8.K0(strDa)) {
                if (faVarDa.f183399d.delete("VoiceTransText", "cmsgId=?", new String[]{strDa}) <= 0) {
                    m2.e("MicroMsg.VoiceTransTextStorage", "deleteByClientMsgId failed (or no transText) , cmsgId = %s", strDa);
                } else {
                    m2.j("MicroMsg.VoiceTransTextStorage", "deleteByClientMsgId success, cmsgId = %s", strDa);
                }
            }
        }
        m2.j("MicroMsg.VoiceMsgExtension", "delete voice quote msg by msgId: %s, ret: %b", Long.valueOf(i8Var.getMsgId()), Boolean.valueOf(((j73.e) ((o50.e) bv4.n0.c(o50.e.class))).aa(i8Var.V0(), i8Var.getMsgId())));
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x034e, code lost:
    
        if (r7 != false) goto L92;
     */
    @Override // com.tencent.mm.modelbase.t0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.modelbase.q0 v5(com.tencent.mm.modelbase.p0 r42) {
        /*
            Method dump skipped, instructions count: 1251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dw0.z0.v5(com.tencent.mm.modelbase.p0):com.tencent.mm.modelbase.q0");
    }
}
