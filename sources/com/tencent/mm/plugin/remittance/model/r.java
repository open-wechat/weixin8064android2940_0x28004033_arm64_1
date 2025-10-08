package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.hn;
import wq4.in;
import wq4.z5;

/* loaded from: classes8.dex */
public class r extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f147675d;

    /* renamed from: e, reason: collision with root package name */
    public in f147676e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f147677f;

    public r(z5 z5Var, String str, int i16, int i17, long j16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new hn();
        lVar.f66575b = new in();
        lVar.f66577d = 2504;
        lVar.f66576c = "/cgi-bin/mmpay-bin/busif2fsucpage";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f147675d = oVarA;
        hn hnVar = (hn) oVarA.f66620a.f66594a;
        hnVar.f400905d = z5Var;
        hnVar.f400906e = str;
        hnVar.f400907f = i16;
        if (i16 == 1) {
            hnVar.f400908g = i17;
            hnVar.f400909h = j16;
        }
        m2.j("MicroMsg.NetSceneBusiF2fSucpage", "NetSceneBusiF2fSucpage suc_page_extend %s req %s fault_flag %s fault_retry_cnt %s fault_retry_client_time %s", str, a.b(z5Var), Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(j16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f147677f = u0Var;
        return dispatch(sVar, this.f147675d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2504;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneBusiF2fSucpage", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f147676e = (in) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        StringBuffer stringBuffer = new StringBuffer();
        if (this.f147676e.f401731g != null) {
            stringBuffer.append("response: " + this.f147676e.f401732h);
            stringBuffer.append("is_show_btn: " + this.f147676e.f401731g.f231572g);
            if (this.f147676e.f401731g.f231569d != null) {
                stringBuffer.append("single_exposure_info_list " + this.f147676e.f401731g.f231569d.size());
            }
        }
        m2.j("MicroMsg.NetSceneBusiF2fSucpage", "ret_code: %s, ret_msg: %s %s", Integer.valueOf(this.f147676e.f401728d), this.f147676e.f401729e, stringBuffer.toString());
        com.tencent.mm.modelbase.u0 u0Var = this.f147677f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
