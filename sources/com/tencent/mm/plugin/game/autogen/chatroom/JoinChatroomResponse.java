package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class JoinChatroomResponse extends yf5 {
    public JumpInfo chatroom_full_jump_info;
    public JumpInfo create_account_jump_info;
    public String errmsg;
    public boolean need_jump_create_account;

    public static final JoinChatroomResponse create() {
        return new JoinChatroomResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof JoinChatroomResponse)) {
            return false;
        }
        JoinChatroomResponse joinChatroomResponse = (JoinChatroomResponse) fVar;
        return oy0.f.a(this.BaseResponse, joinChatroomResponse.BaseResponse) && oy0.f.a(this.errmsg, joinChatroomResponse.errmsg) && oy0.f.a(Boolean.valueOf(this.need_jump_create_account), Boolean.valueOf(joinChatroomResponse.need_jump_create_account)) && oy0.f.a(this.create_account_jump_info, joinChatroomResponse.create_account_jump_info) && oy0.f.a(this.chatroom_full_jump_info, joinChatroomResponse.chatroom_full_jump_info);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.errmsg;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.a(3, this.need_jump_create_account);
            JumpInfo jumpInfo = this.create_account_jump_info;
            if (jumpInfo != null) {
                aVar.i(4, jumpInfo.computeSize());
                this.create_account_jump_info.writeFields(aVar);
            }
            JumpInfo jumpInfo2 = this.chatroom_full_jump_info;
            if (jumpInfo2 != null) {
                aVar.i(5, jumpInfo2.computeSize());
                this.chatroom_full_jump_info.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str2 = this.errmsg;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iA = i17 + gl5.a.a(3, this.need_jump_create_account);
            JumpInfo jumpInfo3 = this.create_account_jump_info;
            if (jumpInfo3 != null) {
                iA += gl5.a.i(4, jumpInfo3.computeSize());
            }
            JumpInfo jumpInfo4 = this.chatroom_full_jump_info;
            return jumpInfo4 != null ? iA + gl5.a.i(5, jumpInfo4.computeSize()) : iA;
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
        JoinChatroomResponse joinChatroomResponse = (JoinChatroomResponse) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                joinChatroomResponse.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            joinChatroomResponse.errmsg = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            joinChatroomResponse.need_jump_create_account = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                JumpInfo jumpInfo5 = new JumpInfo();
                if (bArr2 != null && bArr2.length > 0) {
                    jumpInfo5.parseFrom(bArr2);
                }
                joinChatroomResponse.create_account_jump_info = jumpInfo5;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            JumpInfo jumpInfo6 = new JumpInfo();
            if (bArr3 != null && bArr3.length > 0) {
                jumpInfo6.parseFrom(bArr3);
            }
            joinChatroomResponse.chatroom_full_jump_info = jumpInfo6;
        }
        return 0;
    }

    public JoinChatroomResponse setChatroom_full_jump_info(JumpInfo jumpInfo) {
        this.chatroom_full_jump_info = jumpInfo;
        return this;
    }

    public JoinChatroomResponse setCreate_account_jump_info(JumpInfo jumpInfo) {
        this.create_account_jump_info = jumpInfo;
        return this;
    }

    public JoinChatroomResponse setErrmsg(String str) {
        this.errmsg = str;
        return this;
    }

    public JoinChatroomResponse setNeed_jump_create_account(boolean z16) {
        this.need_jump_create_account = z16;
        return this;
    }
}
