package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes9.dex */
public class FinderCommonReddotSyncResponse extends f {
    private static final FinderCommonReddotSyncResponse DEFAULT_INSTANCE = new FinderCommonReddotSyncResponse();
    public BaseResponse BaseResponse = BaseResponse.getDefaultInstance();
    public int ContinueFlag = 0;
    public SKBuiltinBuffer_t KeyBuf = new SKBuiltinBuffer_t();
    public LinkedList<FinderCmdItem> CmdList = new LinkedList<>();
    public EntranceReportSwitch entrance_expose_switch = EntranceReportSwitch.getDefaultInstance();
    public g last_buffer = g.f181695b;

    public static FinderCommonReddotSyncResponse create() {
        return new FinderCommonReddotSyncResponse();
    }

    public static FinderCommonReddotSyncResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static FinderCommonReddotSyncResponse newBuilder() {
        return new FinderCommonReddotSyncResponse();
    }

    public FinderCommonReddotSyncResponse addAllElementCmdList(Collection<FinderCmdItem> collection) {
        this.CmdList.addAll(collection);
        return this;
    }

    public FinderCommonReddotSyncResponse addElementCmdList(FinderCmdItem finderCmdItem) {
        this.CmdList.add(finderCmdItem);
        return this;
    }

    public FinderCommonReddotSyncResponse build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof FinderCommonReddotSyncResponse)) {
            return false;
        }
        FinderCommonReddotSyncResponse finderCommonReddotSyncResponse = (FinderCommonReddotSyncResponse) fVar;
        return oy0.f.a(this.BaseResponse, finderCommonReddotSyncResponse.BaseResponse) && oy0.f.a(Integer.valueOf(this.ContinueFlag), Integer.valueOf(finderCommonReddotSyncResponse.ContinueFlag)) && oy0.f.a(this.KeyBuf, finderCommonReddotSyncResponse.KeyBuf) && oy0.f.a(this.CmdList, finderCommonReddotSyncResponse.CmdList) && oy0.f.a(this.entrance_expose_switch, finderCommonReddotSyncResponse.entrance_expose_switch) && oy0.f.a(this.last_buffer, finderCommonReddotSyncResponse.last_buffer);
    }

    public BaseResponse getBaseResponse() {
        return this.BaseResponse;
    }

    public LinkedList<FinderCmdItem> getCmdList() {
        return this.CmdList;
    }

    public int getContinueFlag() {
        return this.ContinueFlag;
    }

    public EntranceReportSwitch getEntranceExposeSwitch() {
        return this.entrance_expose_switch;
    }

    public EntranceReportSwitch getEntrance_expose_switch() {
        return this.entrance_expose_switch;
    }

    public SKBuiltinBuffer_t getKeyBuf() {
        return this.KeyBuf;
    }

    public g getLastBuffer() {
        return this.last_buffer;
    }

    public g getLast_buffer() {
        return this.last_buffer;
    }

    public FinderCommonReddotSyncResponse mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new FinderCommonReddotSyncResponse();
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
            aVar.e(3, this.ContinueFlag);
            SKBuiltinBuffer_t sKBuiltinBuffer_t = this.KeyBuf;
            if (sKBuiltinBuffer_t != null) {
                aVar.i(4, sKBuiltinBuffer_t.computeSize());
                this.KeyBuf.writeFields(aVar);
            }
            aVar.g(5, 8, this.CmdList);
            EntranceReportSwitch entranceReportSwitch = this.entrance_expose_switch;
            if (entranceReportSwitch != null) {
                aVar.i(6, entranceReportSwitch.computeSize());
                this.entrance_expose_switch.writeFields(aVar);
            }
            g gVar = this.last_buffer;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            BaseResponse baseResponse2 = this.BaseResponse;
            int i17 = (baseResponse2 != null ? 0 + gl5.a.i(1, baseResponse2.computeSize()) : 0) + gl5.a.e(3, this.ContinueFlag);
            SKBuiltinBuffer_t sKBuiltinBuffer_t2 = this.KeyBuf;
            if (sKBuiltinBuffer_t2 != null) {
                i17 += gl5.a.i(4, sKBuiltinBuffer_t2.computeSize());
            }
            int iG = i17 + gl5.a.g(5, 8, this.CmdList);
            EntranceReportSwitch entranceReportSwitch2 = this.entrance_expose_switch;
            if (entranceReportSwitch2 != null) {
                iG += gl5.a.i(6, entranceReportSwitch2.computeSize());
            }
            g gVar2 = this.last_buffer;
            return gVar2 != null ? iG + gl5.a.b(7, gVar2) : iG;
        }
        if (i16 == 2) {
            this.CmdList.clear();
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
        if (iIntValue == 3) {
            this.ContinueFlag = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                SKBuiltinBuffer_t sKBuiltinBuffer_t3 = new SKBuiltinBuffer_t();
                if (bArr2 != null && bArr2.length > 0) {
                    sKBuiltinBuffer_t3.parseFrom(bArr2);
                }
                this.KeyBuf = sKBuiltinBuffer_t3;
            }
            return 0;
        }
        if (iIntValue == 5) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                FinderCmdItem finderCmdItem = new FinderCmdItem();
                if (bArr3 != null && bArr3.length > 0) {
                    finderCmdItem.parseFrom(bArr3);
                }
                this.CmdList.add(finderCmdItem);
            }
            return 0;
        }
        if (iIntValue != 6) {
            if (iIntValue != 7) {
                return -1;
            }
            this.last_buffer = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            EntranceReportSwitch entranceReportSwitch3 = new EntranceReportSwitch();
            if (bArr4 != null && bArr4.length > 0) {
                entranceReportSwitch3.parseFrom(bArr4);
            }
            this.entrance_expose_switch = entranceReportSwitch3;
        }
        return 0;
    }

    public FinderCommonReddotSyncResponse setBaseResponse(BaseResponse baseResponse) {
        this.BaseResponse = baseResponse;
        return this;
    }

    public FinderCommonReddotSyncResponse setCmdList(LinkedList<FinderCmdItem> linkedList) {
        this.CmdList = linkedList;
        return this;
    }

    public FinderCommonReddotSyncResponse setContinueFlag(int i16) {
        this.ContinueFlag = i16;
        return this;
    }

    public FinderCommonReddotSyncResponse setEntranceExposeSwitch(EntranceReportSwitch entranceReportSwitch) {
        this.entrance_expose_switch = entranceReportSwitch;
        return this;
    }

    public FinderCommonReddotSyncResponse setEntrance_expose_switch(EntranceReportSwitch entranceReportSwitch) {
        this.entrance_expose_switch = entranceReportSwitch;
        return this;
    }

    public FinderCommonReddotSyncResponse setKeyBuf(SKBuiltinBuffer_t sKBuiltinBuffer_t) {
        this.KeyBuf = sKBuiltinBuffer_t;
        return this;
    }

    public FinderCommonReddotSyncResponse setLastBuffer(g gVar) {
        this.last_buffer = gVar;
        return this;
    }

    public FinderCommonReddotSyncResponse setLast_buffer(g gVar) {
        this.last_buffer = gVar;
        return this;
    }

    public FinderCommonReddotSyncResponse mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public FinderCommonReddotSyncResponse parseFrom(byte[] bArr) {
        return (FinderCommonReddotSyncResponse) super.parseFrom(bArr);
    }
}
