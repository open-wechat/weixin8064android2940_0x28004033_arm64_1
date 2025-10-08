package com.tencent.wechat.aff.status;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes2.dex */
public class StatusGetSelfHistoryResp extends f {
    private static final StatusGetSelfHistoryResp DEFAULT_INSTANCE = new StatusGetSelfHistoryResp();
    public BaseResponse BaseResponse = BaseResponse.getDefaultInstance();
    public LinkedList<StatusHistory> histories = new LinkedList<>();
    public g context = g.f181695b;
    public boolean continue_flag = false;

    public static StatusGetSelfHistoryResp create() {
        return new StatusGetSelfHistoryResp();
    }

    public static StatusGetSelfHistoryResp getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static StatusGetSelfHistoryResp newBuilder() {
        return new StatusGetSelfHistoryResp();
    }

    public StatusGetSelfHistoryResp addAllElementHistories(Collection<StatusHistory> collection) {
        this.histories.addAll(collection);
        return this;
    }

    public StatusGetSelfHistoryResp addElementHistories(StatusHistory statusHistory) {
        this.histories.add(statusHistory);
        return this;
    }

    public StatusGetSelfHistoryResp build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof StatusGetSelfHistoryResp)) {
            return false;
        }
        StatusGetSelfHistoryResp statusGetSelfHistoryResp = (StatusGetSelfHistoryResp) fVar;
        return oy0.f.a(this.BaseResponse, statusGetSelfHistoryResp.BaseResponse) && oy0.f.a(this.histories, statusGetSelfHistoryResp.histories) && oy0.f.a(this.context, statusGetSelfHistoryResp.context) && oy0.f.a(Boolean.valueOf(this.continue_flag), Boolean.valueOf(statusGetSelfHistoryResp.continue_flag));
    }

    public BaseResponse getBaseResponse() {
        return this.BaseResponse;
    }

    public g getContext() {
        return this.context;
    }

    public boolean getContinueFlag() {
        return this.continue_flag;
    }

    public boolean getContinue_flag() {
        return this.continue_flag;
    }

    public LinkedList<StatusHistory> getHistories() {
        return this.histories;
    }

    public StatusGetSelfHistoryResp mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new StatusGetSelfHistoryResp();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            BaseResponse baseResponse = this.BaseResponse;
            if (baseResponse != null) {
                aVar.i(1, baseResponse.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, this.histories);
            g gVar = this.context;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.a(4, this.continue_flag);
            return 0;
        }
        if (i16 == 1) {
            BaseResponse baseResponse2 = this.BaseResponse;
            int i17 = (baseResponse2 != null ? 0 + gl5.a.i(1, baseResponse2.computeSize()) : 0) + gl5.a.g(2, 8, this.histories);
            g gVar2 = this.context;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            return i17 + gl5.a.a(4, this.continue_flag);
        }
        if (i16 == 2) {
            this.histories.clear();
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                BaseResponse baseResponse3 = new BaseResponse();
                if (bArr != null && bArr.length > 0) {
                    baseResponse3.parseFrom(bArr);
                }
                this.BaseResponse = baseResponse3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.context = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.continue_flag = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            StatusHistory statusHistory = new StatusHistory();
            if (bArr2 != null && bArr2.length > 0) {
                statusHistory.parseFrom(bArr2);
            }
            this.histories.add(statusHistory);
        }
        return 0;
    }

    public StatusGetSelfHistoryResp setBaseResponse(BaseResponse baseResponse) {
        this.BaseResponse = baseResponse;
        return this;
    }

    public StatusGetSelfHistoryResp setContext(g gVar) {
        this.context = gVar;
        return this;
    }

    public StatusGetSelfHistoryResp setContinueFlag(boolean z16) {
        this.continue_flag = z16;
        return this;
    }

    public StatusGetSelfHistoryResp setContinue_flag(boolean z16) {
        this.continue_flag = z16;
        return this;
    }

    public StatusGetSelfHistoryResp setHistories(LinkedList<StatusHistory> linkedList) {
        this.histories = linkedList;
        return this;
    }

    public StatusGetSelfHistoryResp mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public StatusGetSelfHistoryResp parseFrom(byte[] bArr) {
        return (StatusGetSelfHistoryResp) super.parseFrom(bArr);
    }
}
