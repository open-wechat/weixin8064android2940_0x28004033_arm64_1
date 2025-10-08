package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class MyChatroomInfo extends f {
    public AbstractInfo abstract_info;
    public AtInfo at_info;
    public ChatroomRecInfo chatroom_info;
    public String last_msg_desc;
    public long unread_msg_count;

    public static final MyChatroomInfo create() {
        return new MyChatroomInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof MyChatroomInfo)) {
            return false;
        }
        MyChatroomInfo myChatroomInfo = (MyChatroomInfo) fVar;
        return oy0.f.a(this.chatroom_info, myChatroomInfo.chatroom_info) && oy0.f.a(this.at_info, myChatroomInfo.at_info) && oy0.f.a(Long.valueOf(this.unread_msg_count), Long.valueOf(myChatroomInfo.unread_msg_count)) && oy0.f.a(this.abstract_info, myChatroomInfo.abstract_info) && oy0.f.a(this.last_msg_desc, myChatroomInfo.last_msg_desc);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            ChatroomRecInfo chatroomRecInfo = this.chatroom_info;
            if (chatroomRecInfo != null) {
                aVar.i(1, chatroomRecInfo.computeSize());
                this.chatroom_info.writeFields(aVar);
            }
            AtInfo atInfo = this.at_info;
            if (atInfo != null) {
                aVar.i(2, atInfo.computeSize());
                this.at_info.writeFields(aVar);
            }
            aVar.h(3, this.unread_msg_count);
            AbstractInfo abstractInfo = this.abstract_info;
            if (abstractInfo != null) {
                aVar.i(4, abstractInfo.computeSize());
                this.abstract_info.writeFields(aVar);
            }
            String str = this.last_msg_desc;
            if (str != null) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            ChatroomRecInfo chatroomRecInfo2 = this.chatroom_info;
            int i17 = chatroomRecInfo2 != null ? 0 + gl5.a.i(1, chatroomRecInfo2.computeSize()) : 0;
            AtInfo atInfo2 = this.at_info;
            if (atInfo2 != null) {
                i17 += gl5.a.i(2, atInfo2.computeSize());
            }
            int iH = i17 + gl5.a.h(3, this.unread_msg_count);
            AbstractInfo abstractInfo2 = this.abstract_info;
            if (abstractInfo2 != null) {
                iH += gl5.a.i(4, abstractInfo2.computeSize());
            }
            String str2 = this.last_msg_desc;
            return str2 != null ? iH + gl5.a.j(5, str2) : iH;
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
        MyChatroomInfo myChatroomInfo = (MyChatroomInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                ChatroomRecInfo chatroomRecInfo3 = new ChatroomRecInfo();
                if (bArr != null && bArr.length > 0) {
                    chatroomRecInfo3.parseFrom(bArr);
                }
                myChatroomInfo.chatroom_info = chatroomRecInfo3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                AtInfo atInfo3 = new AtInfo();
                if (bArr2 != null && bArr2.length > 0) {
                    atInfo3.parseFrom(bArr2);
                }
                myChatroomInfo.at_info = atInfo3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            myChatroomInfo.unread_msg_count = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            myChatroomInfo.last_msg_desc = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            AbstractInfo abstractInfo3 = new AbstractInfo();
            if (bArr3 != null && bArr3.length > 0) {
                abstractInfo3.parseFrom(bArr3);
            }
            myChatroomInfo.abstract_info = abstractInfo3;
        }
        return 0;
    }

    public MyChatroomInfo setAbstract_info(AbstractInfo abstractInfo) {
        this.abstract_info = abstractInfo;
        return this;
    }

    public MyChatroomInfo setAt_info(AtInfo atInfo) {
        this.at_info = atInfo;
        return this;
    }

    public MyChatroomInfo setChatroom_info(ChatroomRecInfo chatroomRecInfo) {
        this.chatroom_info = chatroomRecInfo;
        return this;
    }

    public MyChatroomInfo setLast_msg_desc(String str) {
        this.last_msg_desc = str;
        return this;
    }

    public MyChatroomInfo setUnread_msg_count(long j16) {
        this.unread_msg_count = j16;
        return this;
    }
}
