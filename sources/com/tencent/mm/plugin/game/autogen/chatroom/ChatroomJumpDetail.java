package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class ChatroomJumpDetail extends f {
    public String desc;
    public JumpInfo jump_info;
    public ShowIcon show_icon;

    public static final ChatroomJumpDetail create() {
        return new ChatroomJumpDetail();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ChatroomJumpDetail)) {
            return false;
        }
        ChatroomJumpDetail chatroomJumpDetail = (ChatroomJumpDetail) fVar;
        return oy0.f.a(this.jump_info, chatroomJumpDetail.jump_info) && oy0.f.a(this.show_icon, chatroomJumpDetail.show_icon) && oy0.f.a(this.desc, chatroomJumpDetail.desc);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            JumpInfo jumpInfo = this.jump_info;
            if (jumpInfo != null) {
                aVar.i(1, jumpInfo.computeSize());
                this.jump_info.writeFields(aVar);
            }
            ShowIcon showIcon = this.show_icon;
            if (showIcon != null) {
                aVar.i(2, showIcon.computeSize());
                this.show_icon.writeFields(aVar);
            }
            String str = this.desc;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            JumpInfo jumpInfo2 = this.jump_info;
            int i17 = jumpInfo2 != null ? 0 + gl5.a.i(1, jumpInfo2.computeSize()) : 0;
            ShowIcon showIcon2 = this.show_icon;
            if (showIcon2 != null) {
                i17 += gl5.a.i(2, showIcon2.computeSize());
            }
            String str2 = this.desc;
            return str2 != null ? i17 + gl5.a.j(3, str2) : i17;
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
        ChatroomJumpDetail chatroomJumpDetail = (ChatroomJumpDetail) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                JumpInfo jumpInfo3 = new JumpInfo();
                if (bArr != null && bArr.length > 0) {
                    jumpInfo3.parseFrom(bArr);
                }
                chatroomJumpDetail.jump_info = jumpInfo3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            chatroomJumpDetail.desc = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            ShowIcon showIcon3 = new ShowIcon();
            if (bArr2 != null && bArr2.length > 0) {
                showIcon3.parseFrom(bArr2);
            }
            chatroomJumpDetail.show_icon = showIcon3;
        }
        return 0;
    }

    public ChatroomJumpDetail setDesc(String str) {
        this.desc = str;
        return this;
    }

    public ChatroomJumpDetail setJump_info(JumpInfo jumpInfo) {
        this.jump_info = jumpInfo;
        return this;
    }

    public ChatroomJumpDetail setShow_icon(ShowIcon showIcon) {
        this.show_icon = showIcon;
        return this;
    }
}
