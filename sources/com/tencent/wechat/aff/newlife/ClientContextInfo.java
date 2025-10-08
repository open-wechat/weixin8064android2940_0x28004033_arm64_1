package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class ClientContextInfo extends f {
    private static final ClientContextInfo DEFAULT_INSTANCE = new ClientContextInfo();
    public String context_id = "";
    public String click_tab_context_id = "";
    public String client_report_buff = "";

    public static ClientContextInfo create() {
        return new ClientContextInfo();
    }

    public static ClientContextInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static ClientContextInfo newBuilder() {
        return new ClientContextInfo();
    }

    public ClientContextInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ClientContextInfo)) {
            return false;
        }
        ClientContextInfo clientContextInfo = (ClientContextInfo) fVar;
        return oy0.f.a(this.context_id, clientContextInfo.context_id) && oy0.f.a(this.click_tab_context_id, clientContextInfo.click_tab_context_id) && oy0.f.a(this.client_report_buff, clientContextInfo.client_report_buff);
    }

    public String getClickTabContextId() {
        return this.click_tab_context_id;
    }

    public String getClick_tab_context_id() {
        return this.click_tab_context_id;
    }

    public String getClientReportBuff() {
        return this.client_report_buff;
    }

    public String getClient_report_buff() {
        return this.client_report_buff;
    }

    public String getContextId() {
        return this.context_id;
    }

    public String getContext_id() {
        return this.context_id;
    }

    public ClientContextInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new ClientContextInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.context_id;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.click_tab_context_id;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.client_report_buff;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.context_id;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.click_tab_context_id;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.client_report_buff;
            return str6 != null ? iJ + gl5.a.j(3, str6) : iJ;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.context_id = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.click_tab_context_id = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.client_report_buff = aVar3.k(iIntValue);
        return 0;
    }

    public ClientContextInfo setClickTabContextId(String str) {
        this.click_tab_context_id = str;
        return this;
    }

    public ClientContextInfo setClick_tab_context_id(String str) {
        this.click_tab_context_id = str;
        return this;
    }

    public ClientContextInfo setClientReportBuff(String str) {
        this.client_report_buff = str;
        return this;
    }

    public ClientContextInfo setClient_report_buff(String str) {
        this.client_report_buff = str;
        return this;
    }

    public ClientContextInfo setContextId(String str) {
        this.context_id = str;
        return this;
    }

    public ClientContextInfo setContext_id(String str) {
        this.context_id = str;
        return this;
    }

    public ClientContextInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public ClientContextInfo parseFrom(byte[] bArr) {
        return (ClientContextInfo) super.parseFrom(bArr);
    }
}
