package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes2.dex */
public class EntranceExposeContent extends f {
    private static final EntranceExposeContent DEFAULT_INSTANCE = new EntranceExposeContent();
    public ExposeRecord friend_record = ExposeRecord.getDefaultInstance();
    public ExposeRecord finder_record = ExposeRecord.getDefaultInstance();
    public ExposeRecord live_record = ExposeRecord.getDefaultInstance();
    public int report_time = 0;

    public static EntranceExposeContent create() {
        return new EntranceExposeContent();
    }

    public static EntranceExposeContent getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static EntranceExposeContent newBuilder() {
        return new EntranceExposeContent();
    }

    public EntranceExposeContent build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof EntranceExposeContent)) {
            return false;
        }
        EntranceExposeContent entranceExposeContent = (EntranceExposeContent) fVar;
        return oy0.f.a(this.friend_record, entranceExposeContent.friend_record) && oy0.f.a(this.finder_record, entranceExposeContent.finder_record) && oy0.f.a(this.live_record, entranceExposeContent.live_record) && oy0.f.a(Integer.valueOf(this.report_time), Integer.valueOf(entranceExposeContent.report_time));
    }

    public ExposeRecord getFinderRecord() {
        return this.finder_record;
    }

    public ExposeRecord getFinder_record() {
        return this.finder_record;
    }

    public ExposeRecord getFriendRecord() {
        return this.friend_record;
    }

    public ExposeRecord getFriend_record() {
        return this.friend_record;
    }

    public ExposeRecord getLiveRecord() {
        return this.live_record;
    }

    public ExposeRecord getLive_record() {
        return this.live_record;
    }

    public int getReportTime() {
        return this.report_time;
    }

    public int getReport_time() {
        return this.report_time;
    }

    public EntranceExposeContent mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new EntranceExposeContent();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            ExposeRecord exposeRecord = this.friend_record;
            if (exposeRecord != null) {
                aVar.i(1, exposeRecord.computeSize());
                this.friend_record.writeFields(aVar);
            }
            ExposeRecord exposeRecord2 = this.finder_record;
            if (exposeRecord2 != null) {
                aVar.i(2, exposeRecord2.computeSize());
                this.finder_record.writeFields(aVar);
            }
            ExposeRecord exposeRecord3 = this.live_record;
            if (exposeRecord3 != null) {
                aVar.i(3, exposeRecord3.computeSize());
                this.live_record.writeFields(aVar);
            }
            aVar.e(4, this.report_time);
            return 0;
        }
        if (i16 == 1) {
            ExposeRecord exposeRecord4 = this.friend_record;
            int i17 = exposeRecord4 != null ? 0 + gl5.a.i(1, exposeRecord4.computeSize()) : 0;
            ExposeRecord exposeRecord5 = this.finder_record;
            if (exposeRecord5 != null) {
                i17 += gl5.a.i(2, exposeRecord5.computeSize());
            }
            ExposeRecord exposeRecord6 = this.live_record;
            if (exposeRecord6 != null) {
                i17 += gl5.a.i(3, exposeRecord6.computeSize());
            }
            return i17 + gl5.a.e(4, this.report_time);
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                ExposeRecord exposeRecord7 = new ExposeRecord();
                if (bArr != null && bArr.length > 0) {
                    exposeRecord7.parseFrom(bArr);
                }
                this.friend_record = exposeRecord7;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                ExposeRecord exposeRecord8 = new ExposeRecord();
                if (bArr2 != null && bArr2.length > 0) {
                    exposeRecord8.parseFrom(bArr2);
                }
                this.finder_record = exposeRecord8;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            this.report_time = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            ExposeRecord exposeRecord9 = new ExposeRecord();
            if (bArr3 != null && bArr3.length > 0) {
                exposeRecord9.parseFrom(bArr3);
            }
            this.live_record = exposeRecord9;
        }
        return 0;
    }

    public EntranceExposeContent setFinderRecord(ExposeRecord exposeRecord) {
        this.finder_record = exposeRecord;
        return this;
    }

    public EntranceExposeContent setFinder_record(ExposeRecord exposeRecord) {
        this.finder_record = exposeRecord;
        return this;
    }

    public EntranceExposeContent setFriendRecord(ExposeRecord exposeRecord) {
        this.friend_record = exposeRecord;
        return this;
    }

    public EntranceExposeContent setFriend_record(ExposeRecord exposeRecord) {
        this.friend_record = exposeRecord;
        return this;
    }

    public EntranceExposeContent setLiveRecord(ExposeRecord exposeRecord) {
        this.live_record = exposeRecord;
        return this;
    }

    public EntranceExposeContent setLive_record(ExposeRecord exposeRecord) {
        this.live_record = exposeRecord;
        return this;
    }

    public EntranceExposeContent setReportTime(int i16) {
        this.report_time = i16;
        return this;
    }

    public EntranceExposeContent setReport_time(int i16) {
        this.report_time = i16;
        return this;
    }

    public EntranceExposeContent mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public EntranceExposeContent parseFrom(byte[] bArr) {
        return (EntranceExposeContent) super.parseFrom(bArr);
    }
}
