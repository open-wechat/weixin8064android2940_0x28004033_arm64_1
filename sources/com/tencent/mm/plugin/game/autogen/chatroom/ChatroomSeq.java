package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes4.dex */
public class ChatroomSeq extends f {
    public int channel_id;
    public String chatroom_name;
    public long seq;

    public static final ChatroomSeq create() {
        return new ChatroomSeq();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ChatroomSeq)) {
            return false;
        }
        ChatroomSeq chatroomSeq = (ChatroomSeq) fVar;
        return oy0.f.a(this.chatroom_name, chatroomSeq.chatroom_name) && oy0.f.a(Integer.valueOf(this.channel_id), Integer.valueOf(chatroomSeq.channel_id)) && oy0.f.a(Long.valueOf(this.seq), Long.valueOf(chatroomSeq.seq));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.chatroom_name;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.channel_id);
            aVar.h(3, this.seq);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.chatroom_name;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.channel_id) + gl5.a.h(3, this.seq);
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
        ChatroomSeq chatroomSeq = (ChatroomSeq) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            chatroomSeq.chatroom_name = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            chatroomSeq.channel_id = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        chatroomSeq.seq = aVar3.i(iIntValue);
        return 0;
    }

    public ChatroomSeq setChannel_id(int i16) {
        this.channel_id = i16;
        return this;
    }

    public ChatroomSeq setChatroom_name(String str) {
        this.chatroom_name = str;
        return this;
    }

    public ChatroomSeq setSeq(long j16) {
        this.seq = j16;
        return this;
    }
}
