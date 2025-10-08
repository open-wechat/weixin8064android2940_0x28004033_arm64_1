package com.tencent.mm.plugin.report.kvdata;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes11.dex */
public class HeavyDetailInfo extends f {
    public long chatroom_;
    public long contact_;
    public long conversation_;
    public long dbSize_;
    public long favDbSize_;
    public long flag_;
    public long message_;
    public long sdFileRatio_;
    public long sdFileSize_;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof HeavyDetailInfo)) {
            return false;
        }
        HeavyDetailInfo heavyDetailInfo = (HeavyDetailInfo) fVar;
        return oy0.f.a(Long.valueOf(this.flag_), Long.valueOf(heavyDetailInfo.flag_)) && oy0.f.a(Long.valueOf(this.sdFileSize_), Long.valueOf(heavyDetailInfo.sdFileSize_)) && oy0.f.a(Long.valueOf(this.sdFileRatio_), Long.valueOf(heavyDetailInfo.sdFileRatio_)) && oy0.f.a(Long.valueOf(this.dbSize_), Long.valueOf(heavyDetailInfo.dbSize_)) && oy0.f.a(Long.valueOf(this.message_), Long.valueOf(heavyDetailInfo.message_)) && oy0.f.a(Long.valueOf(this.conversation_), Long.valueOf(heavyDetailInfo.conversation_)) && oy0.f.a(Long.valueOf(this.contact_), Long.valueOf(heavyDetailInfo.contact_)) && oy0.f.a(Long.valueOf(this.chatroom_), Long.valueOf(heavyDetailInfo.chatroom_)) && oy0.f.a(Long.valueOf(this.favDbSize_), Long.valueOf(heavyDetailInfo.favDbSize_));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.h(1, this.flag_);
            aVar.h(2, this.sdFileSize_);
            aVar.h(3, this.sdFileRatio_);
            aVar.h(4, this.dbSize_);
            aVar.h(5, this.message_);
            aVar.h(6, this.conversation_);
            aVar.h(7, this.contact_);
            aVar.h(8, this.chatroom_);
            aVar.h(9, this.favDbSize_);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.flag_) + 0 + gl5.a.h(2, this.sdFileSize_) + gl5.a.h(3, this.sdFileRatio_) + gl5.a.h(4, this.dbSize_) + gl5.a.h(5, this.message_) + gl5.a.h(6, this.conversation_) + gl5.a.h(7, this.contact_) + gl5.a.h(8, this.chatroom_) + gl5.a.h(9, this.favDbSize_);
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
        HeavyDetailInfo heavyDetailInfo = (HeavyDetailInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                heavyDetailInfo.flag_ = aVar3.i(iIntValue);
                return 0;
            case 2:
                heavyDetailInfo.sdFileSize_ = aVar3.i(iIntValue);
                return 0;
            case 3:
                heavyDetailInfo.sdFileRatio_ = aVar3.i(iIntValue);
                return 0;
            case 4:
                heavyDetailInfo.dbSize_ = aVar3.i(iIntValue);
                return 0;
            case 5:
                heavyDetailInfo.message_ = aVar3.i(iIntValue);
                return 0;
            case 6:
                heavyDetailInfo.conversation_ = aVar3.i(iIntValue);
                return 0;
            case 7:
                heavyDetailInfo.contact_ = aVar3.i(iIntValue);
                return 0;
            case 8:
                heavyDetailInfo.chatroom_ = aVar3.i(iIntValue);
                return 0;
            case 9:
                heavyDetailInfo.favDbSize_ = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
