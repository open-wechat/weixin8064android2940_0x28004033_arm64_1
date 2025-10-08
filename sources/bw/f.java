package bw;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.f6;
import wq4.td4;

/* loaded from: classes7.dex */
public final class f implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public static final f f18468d = new f();

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        boolean z16 = i17 != 0;
        if (!z16 && i16 != 0) {
            z16 = true;
        }
        if (!z16 && oVar == null) {
            z16 = true;
        }
        boolean z17 = (z16 || oVar.f66621b.f66604a != null) ? z16 : true;
        com.tencent.mm.protobuf.f fVar = oVar.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ModServiceAgreementReq");
        td4 td4Var = (td4) fVar;
        LinkedList<f6> agreement_info = td4Var.f410689e;
        kotlin.jvm.internal.o.f(agreement_info, "agreement_info");
        ArrayList arrayList = new ArrayList(ph5.d0.q(agreement_info, 10));
        for (f6 f6Var : agreement_info) {
            arrayList.add(new oh5.l(Integer.valueOf(f6Var.f398810d), Integer.valueOf(f6Var.f398811e)));
        }
        if (z17) {
            m2.e("MicroMsg.ChatBotAgreementService", "[-] modserviceagreement cgi fail, errCode: " + i17 + ", errType: " + i16 + ", errMsg: " + str + ". op: " + td4Var.f410688d + ", rec: " + arrayList + ", resp: " + oVar.f66621b.f66604a, null);
        } else {
            m2.j("MicroMsg.ChatBotAgreementService", "[+] modserviceagreement cgi success, op: " + td4Var.f410688d + ", rec: " + arrayList, null);
        }
        return 0;
    }
}
