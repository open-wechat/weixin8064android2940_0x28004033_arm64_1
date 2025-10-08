package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class ChatroomNotice extends f {
    public String notice_text;
    public long update_time;
    public int updater_uin;

    public static final ChatroomNotice create() {
        return new ChatroomNotice();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ChatroomNotice)) {
            return false;
        }
        ChatroomNotice chatroomNotice = (ChatroomNotice) fVar;
        return oy0.f.a(this.notice_text, chatroomNotice.notice_text) && oy0.f.a(Long.valueOf(this.update_time), Long.valueOf(chatroomNotice.update_time)) && oy0.f.a(Integer.valueOf(this.updater_uin), Integer.valueOf(chatroomNotice.updater_uin));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.notice_text;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.update_time);
            aVar.e(3, this.updater_uin);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.notice_text;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.update_time) + gl5.a.e(3, this.updater_uin);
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
        ChatroomNotice chatroomNotice = (ChatroomNotice) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            chatroomNotice.notice_text = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            chatroomNotice.update_time = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        chatroomNotice.updater_uin = aVar3.g(iIntValue);
        return 0;
    }

    public ChatroomNotice setNotice_text(String str) {
        this.notice_text = str;
        return this;
    }

    public ChatroomNotice setUpdate_time(long j16) {
        this.update_time = j16;
        return this;
    }

    public ChatroomNotice setUpdater_uin(int i16) {
        this.updater_uin = i16;
        return this;
    }
}
