package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes8.dex */
public class IlinkAddMsgCmd extends f {
    private static final IlinkAddMsgCmd DEFAULT_INSTANCE = new IlinkAddMsgCmd();
    private String Content;
    private long CreateTime;
    private String FromUsername;
    private long Id;
    private int MsgType;
    private String PushContent;
    private String RoomName;
    private long Seq;
    private long Status;
    private String ToUsername;
    private final boolean[] hasSetFields = new boolean[11];

    public static IlinkAddMsgCmd create() {
        return new IlinkAddMsgCmd();
    }

    public static IlinkAddMsgCmd getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkAddMsgCmd newBuilder() {
        return new IlinkAddMsgCmd();
    }

    public IlinkAddMsgCmd build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof IlinkAddMsgCmd)) {
            return false;
        }
        IlinkAddMsgCmd ilinkAddMsgCmd = (IlinkAddMsgCmd) fVar;
        return oy0.f.a(Long.valueOf(this.Id), Long.valueOf(ilinkAddMsgCmd.Id)) && oy0.f.a(this.FromUsername, ilinkAddMsgCmd.FromUsername) && oy0.f.a(this.ToUsername, ilinkAddMsgCmd.ToUsername) && oy0.f.a(this.RoomName, ilinkAddMsgCmd.RoomName) && oy0.f.a(Integer.valueOf(this.MsgType), Integer.valueOf(ilinkAddMsgCmd.MsgType)) && oy0.f.a(this.Content, ilinkAddMsgCmd.Content) && oy0.f.a(this.PushContent, ilinkAddMsgCmd.PushContent) && oy0.f.a(Long.valueOf(this.Seq), Long.valueOf(ilinkAddMsgCmd.Seq)) && oy0.f.a(Long.valueOf(this.CreateTime), Long.valueOf(ilinkAddMsgCmd.CreateTime)) && oy0.f.a(Long.valueOf(this.Status), Long.valueOf(ilinkAddMsgCmd.Status));
    }

    public String getContent() {
        return this.hasSetFields[6] ? this.Content : "";
    }

    public long getCreateTime() {
        return this.CreateTime;
    }

    public String getFromUsername() {
        return this.hasSetFields[2] ? this.FromUsername : "";
    }

    public long getId() {
        return this.Id;
    }

    public int getMsgType() {
        return this.MsgType;
    }

    public String getPushContent() {
        return this.hasSetFields[7] ? this.PushContent : "";
    }

    public String getRoomName() {
        return this.hasSetFields[4] ? this.RoomName : "";
    }

    public long getSeq() {
        return this.Seq;
    }

    public long getStatus() {
        return this.Status;
    }

    public String getToUsername() {
        return this.hasSetFields[3] ? this.ToUsername : "";
    }

    public boolean hasContent() {
        return hasFieldNumber(6);
    }

    public boolean hasCreateTime() {
        return hasFieldNumber(9);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasFromUsername() {
        return hasFieldNumber(2);
    }

    public boolean hasId() {
        return hasFieldNumber(1);
    }

    public boolean hasMsgType() {
        return hasFieldNumber(5);
    }

    public boolean hasPushContent() {
        return hasFieldNumber(7);
    }

    public boolean hasRoomName() {
        return hasFieldNumber(4);
    }

    public boolean hasSeq() {
        return hasFieldNumber(8);
    }

    public boolean hasStatus() {
        return hasFieldNumber(10);
    }

    public boolean hasToUsername() {
        return hasFieldNumber(3);
    }

    public IlinkAddMsgCmd mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkAddMsgCmd();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            if (this.hasSetFields[1]) {
                aVar.h(1, this.Id);
            }
            String str = this.FromUsername;
            if (str != null && this.hasSetFields[2]) {
                aVar.j(2, str);
            }
            String str2 = this.ToUsername;
            if (str2 != null && this.hasSetFields[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.RoomName;
            if (str3 != null && this.hasSetFields[4]) {
                aVar.j(4, str3);
            }
            if (this.hasSetFields[5]) {
                aVar.e(5, this.MsgType);
            }
            String str4 = this.Content;
            if (str4 != null && this.hasSetFields[6]) {
                aVar.j(6, str4);
            }
            String str5 = this.PushContent;
            if (str5 != null && this.hasSetFields[7]) {
                aVar.j(7, str5);
            }
            if (this.hasSetFields[8]) {
                aVar.h(8, this.Seq);
            }
            if (this.hasSetFields[9]) {
                aVar.h(9, this.CreateTime);
            }
            if (this.hasSetFields[10]) {
                aVar.h(10, this.Status);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = this.hasSetFields[1] ? 0 + gl5.a.h(1, this.Id) : 0;
            String str6 = this.FromUsername;
            if (str6 != null && this.hasSetFields[2]) {
                iH += gl5.a.j(2, str6);
            }
            String str7 = this.ToUsername;
            if (str7 != null && this.hasSetFields[3]) {
                iH += gl5.a.j(3, str7);
            }
            String str8 = this.RoomName;
            if (str8 != null && this.hasSetFields[4]) {
                iH += gl5.a.j(4, str8);
            }
            if (this.hasSetFields[5]) {
                iH += gl5.a.e(5, this.MsgType);
            }
            String str9 = this.Content;
            if (str9 != null && this.hasSetFields[6]) {
                iH += gl5.a.j(6, str9);
            }
            String str10 = this.PushContent;
            if (str10 != null && this.hasSetFields[7]) {
                iH += gl5.a.j(7, str10);
            }
            if (this.hasSetFields[8]) {
                iH += gl5.a.h(8, this.Seq);
            }
            if (this.hasSetFields[9]) {
                iH += gl5.a.h(9, this.CreateTime);
            }
            return this.hasSetFields[10] ? iH + gl5.a.h(10, this.Status) : iH;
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
        switch (iIntValue) {
            case 1:
                this.Id = aVar3.i(iIntValue);
                this.hasSetFields[1] = true;
                return 0;
            case 2:
                this.FromUsername = aVar3.k(iIntValue);
                this.hasSetFields[2] = true;
                return 0;
            case 3:
                this.ToUsername = aVar3.k(iIntValue);
                this.hasSetFields[3] = true;
                return 0;
            case 4:
                this.RoomName = aVar3.k(iIntValue);
                this.hasSetFields[4] = true;
                return 0;
            case 5:
                this.MsgType = aVar3.g(iIntValue);
                this.hasSetFields[5] = true;
                return 0;
            case 6:
                this.Content = aVar3.k(iIntValue);
                this.hasSetFields[6] = true;
                return 0;
            case 7:
                this.PushContent = aVar3.k(iIntValue);
                this.hasSetFields[7] = true;
                return 0;
            case 8:
                this.Seq = aVar3.i(iIntValue);
                this.hasSetFields[8] = true;
                return 0;
            case 9:
                this.CreateTime = aVar3.i(iIntValue);
                this.hasSetFields[9] = true;
                return 0;
            case 10:
                this.Status = aVar3.i(iIntValue);
                this.hasSetFields[10] = true;
                return 0;
            default:
                return -1;
        }
    }

    public IlinkAddMsgCmd setContent(String str) {
        this.Content = str;
        this.hasSetFields[6] = true;
        return this;
    }

    public IlinkAddMsgCmd setCreateTime(long j16) {
        this.CreateTime = j16;
        this.hasSetFields[9] = true;
        return this;
    }

    public IlinkAddMsgCmd setFromUsername(String str) {
        this.FromUsername = str;
        this.hasSetFields[2] = true;
        return this;
    }

    public IlinkAddMsgCmd setId(long j16) {
        this.Id = j16;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkAddMsgCmd setMsgType(int i16) {
        this.MsgType = i16;
        this.hasSetFields[5] = true;
        return this;
    }

    public IlinkAddMsgCmd setPushContent(String str) {
        this.PushContent = str;
        this.hasSetFields[7] = true;
        return this;
    }

    public IlinkAddMsgCmd setRoomName(String str) {
        this.RoomName = str;
        this.hasSetFields[4] = true;
        return this;
    }

    public IlinkAddMsgCmd setSeq(long j16) {
        this.Seq = j16;
        this.hasSetFields[8] = true;
        return this;
    }

    public IlinkAddMsgCmd setStatus(long j16) {
        this.Status = j16;
        this.hasSetFields[10] = true;
        return this;
    }

    public IlinkAddMsgCmd setToUsername(String str) {
        this.ToUsername = str;
        this.hasSetFields[3] = true;
        return this;
    }

    public IlinkAddMsgCmd mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkAddMsgCmd parseFrom(byte[] bArr) {
        return (IlinkAddMsgCmd) super.parseFrom(bArr);
    }
}
