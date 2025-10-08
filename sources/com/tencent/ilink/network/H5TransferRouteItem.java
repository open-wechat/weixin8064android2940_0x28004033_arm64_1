package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes8.dex */
public class H5TransferRouteItem extends f {
    private static final H5TransferRouteItem DEFAULT_INSTANCE = new H5TransferRouteItem();
    private int biz_cgi_cmdid;
    private String biz_cgi_url;
    private final boolean[] hasSetFields = new boolean[6];
    private int transfer_cgi_cmdid;
    private String transfer_cgi_url;
    private H5TransferReqType transfer_req_type;

    public static H5TransferRouteItem create() {
        return new H5TransferRouteItem();
    }

    public static H5TransferRouteItem getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static H5TransferRouteItem newBuilder() {
        return new H5TransferRouteItem();
    }

    public H5TransferRouteItem build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof H5TransferRouteItem)) {
            return false;
        }
        H5TransferRouteItem h5TransferRouteItem = (H5TransferRouteItem) fVar;
        return oy0.f.a(this.biz_cgi_url, h5TransferRouteItem.biz_cgi_url) && oy0.f.a(Integer.valueOf(this.biz_cgi_cmdid), Integer.valueOf(h5TransferRouteItem.biz_cgi_cmdid)) && oy0.f.a(this.transfer_cgi_url, h5TransferRouteItem.transfer_cgi_url) && oy0.f.a(Integer.valueOf(this.transfer_cgi_cmdid), Integer.valueOf(h5TransferRouteItem.transfer_cgi_cmdid)) && oy0.f.a(this.transfer_req_type, h5TransferRouteItem.transfer_req_type);
    }

    public int getBizCgiCmdid() {
        return this.biz_cgi_cmdid;
    }

    public String getBizCgiUrl() {
        return this.hasSetFields[1] ? this.biz_cgi_url : "";
    }

    public int getTransferCgiCmdid() {
        return this.transfer_cgi_cmdid;
    }

    public String getTransferCgiUrl() {
        return this.hasSetFields[3] ? this.transfer_cgi_url : "";
    }

    public H5TransferReqType getTransferReqType() {
        return this.hasSetFields[5] ? this.transfer_req_type : H5TransferReqType.kH5TransferReqType_UnKnown;
    }

    public boolean hasBizCgiCmdid() {
        return hasFieldNumber(2);
    }

    public boolean hasBizCgiUrl() {
        return hasFieldNumber(1);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasTransferCgiCmdid() {
        return hasFieldNumber(4);
    }

    public boolean hasTransferCgiUrl() {
        return hasFieldNumber(3);
    }

    public boolean hasTransferReqType() {
        return hasFieldNumber(5);
    }

    public H5TransferRouteItem mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new H5TransferRouteItem();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.biz_cgi_url;
            if (str != null && this.hasSetFields[1]) {
                aVar.j(1, str);
            }
            if (this.hasSetFields[2]) {
                aVar.e(2, this.biz_cgi_cmdid);
            }
            String str2 = this.transfer_cgi_url;
            if (str2 != null && this.hasSetFields[3]) {
                aVar.j(3, str2);
            }
            if (this.hasSetFields[4]) {
                aVar.e(4, this.transfer_cgi_cmdid);
            }
            if (this.hasSetFields[5]) {
                aVar.e(5, this.transfer_req_type.value);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.biz_cgi_url;
            if (str3 != null && this.hasSetFields[1]) {
                iE = 0 + gl5.a.j(1, str3);
            }
            if (this.hasSetFields[2]) {
                iE += gl5.a.e(2, this.biz_cgi_cmdid);
            }
            String str4 = this.transfer_cgi_url;
            if (str4 != null && this.hasSetFields[3]) {
                iE += gl5.a.j(3, str4);
            }
            if (this.hasSetFields[4]) {
                iE += gl5.a.e(4, this.transfer_cgi_cmdid);
            }
            return this.hasSetFields[5] ? iE + gl5.a.e(5, this.transfer_req_type.value) : iE;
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
            this.biz_cgi_url = aVar3.k(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.biz_cgi_cmdid = aVar3.g(iIntValue);
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.transfer_cgi_url = aVar3.k(iIntValue);
            this.hasSetFields[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.transfer_cgi_cmdid = aVar3.g(iIntValue);
            this.hasSetFields[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.transfer_req_type = H5TransferReqType.forNumber(aVar3.g(iIntValue));
        this.hasSetFields[5] = true;
        return 0;
    }

    public H5TransferRouteItem setBizCgiCmdid(int i16) {
        this.biz_cgi_cmdid = i16;
        this.hasSetFields[2] = true;
        return this;
    }

    public H5TransferRouteItem setBizCgiUrl(String str) {
        this.biz_cgi_url = str;
        this.hasSetFields[1] = true;
        return this;
    }

    public H5TransferRouteItem setTransferCgiCmdid(int i16) {
        this.transfer_cgi_cmdid = i16;
        this.hasSetFields[4] = true;
        return this;
    }

    public H5TransferRouteItem setTransferCgiUrl(String str) {
        this.transfer_cgi_url = str;
        this.hasSetFields[3] = true;
        return this;
    }

    public H5TransferRouteItem setTransferReqType(H5TransferReqType h5TransferReqType) {
        this.transfer_req_type = h5TransferReqType;
        this.hasSetFields[5] = true;
        return this;
    }

    public H5TransferRouteItem mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public H5TransferRouteItem parseFrom(byte[] bArr) {
        return (H5TransferRouteItem) super.parseFrom(bArr);
    }
}
