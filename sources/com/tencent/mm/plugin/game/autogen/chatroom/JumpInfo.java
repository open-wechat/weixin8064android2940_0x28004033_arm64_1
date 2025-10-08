package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes9.dex */
public class JumpInfo extends f {
    public ChatroomSeq chatroom_seq;
    public HalfScreen half_screen;
    public int jump_type;
    public String jump_url;
    public String preload_id;
    public WeappJumpInfo weapp_jump_info;

    public static final JumpInfo create() {
        return new JumpInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof JumpInfo)) {
            return false;
        }
        JumpInfo jumpInfo = (JumpInfo) fVar;
        return oy0.f.a(Integer.valueOf(this.jump_type), Integer.valueOf(jumpInfo.jump_type)) && oy0.f.a(this.jump_url, jumpInfo.jump_url) && oy0.f.a(this.weapp_jump_info, jumpInfo.weapp_jump_info) && oy0.f.a(this.half_screen, jumpInfo.half_screen) && oy0.f.a(this.chatroom_seq, jumpInfo.chatroom_seq) && oy0.f.a(this.preload_id, jumpInfo.preload_id);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.jump_type);
            String str = this.jump_url;
            if (str != null) {
                aVar.j(2, str);
            }
            WeappJumpInfo weappJumpInfo = this.weapp_jump_info;
            if (weappJumpInfo != null) {
                aVar.i(3, weappJumpInfo.computeSize());
                this.weapp_jump_info.writeFields(aVar);
            }
            HalfScreen halfScreen = this.half_screen;
            if (halfScreen != null) {
                aVar.i(4, halfScreen.computeSize());
                this.half_screen.writeFields(aVar);
            }
            ChatroomSeq chatroomSeq = this.chatroom_seq;
            if (chatroomSeq != null) {
                aVar.i(5, chatroomSeq.computeSize());
                this.chatroom_seq.writeFields(aVar);
            }
            String str2 = this.preload_id;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.jump_type) + 0;
            String str3 = this.jump_url;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            WeappJumpInfo weappJumpInfo2 = this.weapp_jump_info;
            if (weappJumpInfo2 != null) {
                iE += gl5.a.i(3, weappJumpInfo2.computeSize());
            }
            HalfScreen halfScreen2 = this.half_screen;
            if (halfScreen2 != null) {
                iE += gl5.a.i(4, halfScreen2.computeSize());
            }
            ChatroomSeq chatroomSeq2 = this.chatroom_seq;
            if (chatroomSeq2 != null) {
                iE += gl5.a.i(5, chatroomSeq2.computeSize());
            }
            String str4 = this.preload_id;
            return str4 != null ? iE + gl5.a.j(6, str4) : iE;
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
        JumpInfo jumpInfo = (JumpInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jumpInfo.jump_type = aVar3.g(iIntValue);
                return 0;
            case 2:
                jumpInfo.jump_url = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    WeappJumpInfo weappJumpInfo3 = new WeappJumpInfo();
                    if (bArr != null && bArr.length > 0) {
                        weappJumpInfo3.parseFrom(bArr);
                    }
                    jumpInfo.weapp_jump_info = weappJumpInfo3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    HalfScreen halfScreen3 = new HalfScreen();
                    if (bArr2 != null && bArr2.length > 0) {
                        halfScreen3.parseFrom(bArr2);
                    }
                    jumpInfo.half_screen = halfScreen3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    ChatroomSeq chatroomSeq3 = new ChatroomSeq();
                    if (bArr3 != null && bArr3.length > 0) {
                        chatroomSeq3.parseFrom(bArr3);
                    }
                    jumpInfo.chatroom_seq = chatroomSeq3;
                }
                return 0;
            case 6:
                jumpInfo.preload_id = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    public JumpInfo setChatroom_seq(ChatroomSeq chatroomSeq) {
        this.chatroom_seq = chatroomSeq;
        return this;
    }

    public JumpInfo setHalf_screen(HalfScreen halfScreen) {
        this.half_screen = halfScreen;
        return this;
    }

    public JumpInfo setJump_type(int i16) {
        this.jump_type = i16;
        return this;
    }

    public JumpInfo setJump_url(String str) {
        this.jump_url = str;
        return this;
    }

    public JumpInfo setPreload_id(String str) {
        this.preload_id = str;
        return this;
    }

    public JumpInfo setWeapp_jump_info(WeappJumpInfo weappJumpInfo) {
        this.weapp_jump_info = weappJumpInfo;
        return this;
    }
}
