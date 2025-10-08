package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class ChatroomUserData extends f {
    public String avatar;
    public boolean can_at_all;
    public boolean can_be_at;
    public boolean can_be_kicked;
    public boolean can_kick_member;
    public String chatroom_name;
    public JumpInfo create_account_jump_info;
    public String extern_info;
    public JumpInfo h5_profile_jump_info;
    public AccountIdentityInfo indentity;
    public boolean is_authorized;
    public boolean is_robot;
    public boolean is_self;
    public JumpInfo jump_info;
    public LbsInfo lbs_info;
    public String nickname;
    public int role;
    public int sex;
    public String signature;
    public TagInfo tag_info;
    public UserRole user_role;
    public String username;

    public static final ChatroomUserData create() {
        return new ChatroomUserData();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ChatroomUserData)) {
            return false;
        }
        ChatroomUserData chatroomUserData = (ChatroomUserData) fVar;
        return oy0.f.a(this.username, chatroomUserData.username) && oy0.f.a(this.nickname, chatroomUserData.nickname) && oy0.f.a(this.avatar, chatroomUserData.avatar) && oy0.f.a(Integer.valueOf(this.sex), Integer.valueOf(chatroomUserData.sex)) && oy0.f.a(this.jump_info, chatroomUserData.jump_info) && oy0.f.a(this.signature, chatroomUserData.signature) && oy0.f.a(Boolean.valueOf(this.is_authorized), Boolean.valueOf(chatroomUserData.is_authorized)) && oy0.f.a(this.tag_info, chatroomUserData.tag_info) && oy0.f.a(this.lbs_info, chatroomUserData.lbs_info) && oy0.f.a(this.chatroom_name, chatroomUserData.chatroom_name) && oy0.f.a(Integer.valueOf(this.role), Integer.valueOf(chatroomUserData.role)) && oy0.f.a(Boolean.valueOf(this.can_be_at), Boolean.valueOf(chatroomUserData.can_be_at)) && oy0.f.a(Boolean.valueOf(this.is_robot), Boolean.valueOf(chatroomUserData.is_robot)) && oy0.f.a(Boolean.valueOf(this.can_kick_member), Boolean.valueOf(chatroomUserData.can_kick_member)) && oy0.f.a(this.user_role, chatroomUserData.user_role) && oy0.f.a(Boolean.valueOf(this.can_be_kicked), Boolean.valueOf(chatroomUserData.can_be_kicked)) && oy0.f.a(Boolean.valueOf(this.can_at_all), Boolean.valueOf(chatroomUserData.can_at_all)) && oy0.f.a(this.h5_profile_jump_info, chatroomUserData.h5_profile_jump_info) && oy0.f.a(this.create_account_jump_info, chatroomUserData.create_account_jump_info) && oy0.f.a(this.indentity, chatroomUserData.indentity) && oy0.f.a(this.extern_info, chatroomUserData.extern_info) && oy0.f.a(Boolean.valueOf(this.is_self), Boolean.valueOf(chatroomUserData.is_self));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.username;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.nickname;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.avatar;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.sex);
            JumpInfo jumpInfo = this.jump_info;
            if (jumpInfo != null) {
                aVar.i(5, jumpInfo.computeSize());
                this.jump_info.writeFields(aVar);
            }
            String str4 = this.signature;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.a(7, this.is_authorized);
            TagInfo tagInfo = this.tag_info;
            if (tagInfo != null) {
                aVar.i(8, tagInfo.computeSize());
                this.tag_info.writeFields(aVar);
            }
            LbsInfo lbsInfo = this.lbs_info;
            if (lbsInfo != null) {
                aVar.i(9, lbsInfo.computeSize());
                this.lbs_info.writeFields(aVar);
            }
            String str5 = this.chatroom_name;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            aVar.e(11, this.role);
            aVar.a(12, this.can_be_at);
            aVar.a(13, this.is_robot);
            aVar.a(14, this.can_kick_member);
            UserRole userRole = this.user_role;
            if (userRole != null) {
                aVar.i(15, userRole.computeSize());
                this.user_role.writeFields(aVar);
            }
            aVar.a(16, this.can_be_kicked);
            aVar.a(17, this.can_at_all);
            JumpInfo jumpInfo2 = this.h5_profile_jump_info;
            if (jumpInfo2 != null) {
                aVar.i(18, jumpInfo2.computeSize());
                this.h5_profile_jump_info.writeFields(aVar);
            }
            JumpInfo jumpInfo3 = this.create_account_jump_info;
            if (jumpInfo3 != null) {
                aVar.i(19, jumpInfo3.computeSize());
                this.create_account_jump_info.writeFields(aVar);
            }
            AccountIdentityInfo accountIdentityInfo = this.indentity;
            if (accountIdentityInfo != null) {
                aVar.i(20, accountIdentityInfo.computeSize());
                this.indentity.writeFields(aVar);
            }
            String str6 = this.extern_info;
            if (str6 != null) {
                aVar.j(21, str6);
            }
            aVar.a(22, this.is_self);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.username;
            int iJ = str7 != null ? gl5.a.j(1, str7) + 0 : 0;
            String str8 = this.nickname;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.avatar;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            int iE = iJ + gl5.a.e(4, this.sex);
            JumpInfo jumpInfo4 = this.jump_info;
            if (jumpInfo4 != null) {
                iE += gl5.a.i(5, jumpInfo4.computeSize());
            }
            String str10 = this.signature;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            int iA = iE + gl5.a.a(7, this.is_authorized);
            TagInfo tagInfo2 = this.tag_info;
            if (tagInfo2 != null) {
                iA += gl5.a.i(8, tagInfo2.computeSize());
            }
            LbsInfo lbsInfo2 = this.lbs_info;
            if (lbsInfo2 != null) {
                iA += gl5.a.i(9, lbsInfo2.computeSize());
            }
            String str11 = this.chatroom_name;
            if (str11 != null) {
                iA += gl5.a.j(10, str11);
            }
            int iE2 = iA + gl5.a.e(11, this.role) + gl5.a.a(12, this.can_be_at) + gl5.a.a(13, this.is_robot) + gl5.a.a(14, this.can_kick_member);
            UserRole userRole2 = this.user_role;
            if (userRole2 != null) {
                iE2 += gl5.a.i(15, userRole2.computeSize());
            }
            int iA2 = iE2 + gl5.a.a(16, this.can_be_kicked) + gl5.a.a(17, this.can_at_all);
            JumpInfo jumpInfo5 = this.h5_profile_jump_info;
            if (jumpInfo5 != null) {
                iA2 += gl5.a.i(18, jumpInfo5.computeSize());
            }
            JumpInfo jumpInfo6 = this.create_account_jump_info;
            if (jumpInfo6 != null) {
                iA2 += gl5.a.i(19, jumpInfo6.computeSize());
            }
            AccountIdentityInfo accountIdentityInfo2 = this.indentity;
            if (accountIdentityInfo2 != null) {
                iA2 += gl5.a.i(20, accountIdentityInfo2.computeSize());
            }
            String str12 = this.extern_info;
            if (str12 != null) {
                iA2 += gl5.a.j(21, str12);
            }
            return iA2 + gl5.a.a(22, this.is_self);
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
        ChatroomUserData chatroomUserData = (ChatroomUserData) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                chatroomUserData.username = aVar3.k(iIntValue);
                return 0;
            case 2:
                chatroomUserData.nickname = aVar3.k(iIntValue);
                return 0;
            case 3:
                chatroomUserData.avatar = aVar3.k(iIntValue);
                return 0;
            case 4:
                chatroomUserData.sex = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    JumpInfo jumpInfo7 = new JumpInfo();
                    if (bArr != null && bArr.length > 0) {
                        jumpInfo7.parseFrom(bArr);
                    }
                    chatroomUserData.jump_info = jumpInfo7;
                }
                return 0;
            case 6:
                chatroomUserData.signature = aVar3.k(iIntValue);
                return 0;
            case 7:
                chatroomUserData.is_authorized = aVar3.c(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    TagInfo tagInfo3 = new TagInfo();
                    if (bArr2 != null && bArr2.length > 0) {
                        tagInfo3.parseFrom(bArr2);
                    }
                    chatroomUserData.tag_info = tagInfo3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    LbsInfo lbsInfo3 = new LbsInfo();
                    if (bArr3 != null && bArr3.length > 0) {
                        lbsInfo3.parseFrom(bArr3);
                    }
                    chatroomUserData.lbs_info = lbsInfo3;
                }
                return 0;
            case 10:
                chatroomUserData.chatroom_name = aVar3.k(iIntValue);
                return 0;
            case 11:
                chatroomUserData.role = aVar3.g(iIntValue);
                return 0;
            case 12:
                chatroomUserData.can_be_at = aVar3.c(iIntValue);
                return 0;
            case 13:
                chatroomUserData.is_robot = aVar3.c(iIntValue);
                return 0;
            case 14:
                chatroomUserData.can_kick_member = aVar3.c(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    UserRole userRole3 = new UserRole();
                    if (bArr4 != null && bArr4.length > 0) {
                        userRole3.parseFrom(bArr4);
                    }
                    chatroomUserData.user_role = userRole3;
                }
                return 0;
            case 16:
                chatroomUserData.can_be_kicked = aVar3.c(iIntValue);
                return 0;
            case 17:
                chatroomUserData.can_at_all = aVar3.c(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    JumpInfo jumpInfo8 = new JumpInfo();
                    if (bArr5 != null && bArr5.length > 0) {
                        jumpInfo8.parseFrom(bArr5);
                    }
                    chatroomUserData.h5_profile_jump_info = jumpInfo8;
                }
                return 0;
            case 19:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    JumpInfo jumpInfo9 = new JumpInfo();
                    if (bArr6 != null && bArr6.length > 0) {
                        jumpInfo9.parseFrom(bArr6);
                    }
                    chatroomUserData.create_account_jump_info = jumpInfo9;
                }
                return 0;
            case 20:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    AccountIdentityInfo accountIdentityInfo3 = new AccountIdentityInfo();
                    if (bArr7 != null && bArr7.length > 0) {
                        accountIdentityInfo3.parseFrom(bArr7);
                    }
                    chatroomUserData.indentity = accountIdentityInfo3;
                }
                return 0;
            case 21:
                chatroomUserData.extern_info = aVar3.k(iIntValue);
                return 0;
            case 22:
                chatroomUserData.is_self = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    public ChatroomUserData setAvatar(String str) {
        this.avatar = str;
        return this;
    }

    public ChatroomUserData setCan_at_all(boolean z16) {
        this.can_at_all = z16;
        return this;
    }

    public ChatroomUserData setCan_be_at(boolean z16) {
        this.can_be_at = z16;
        return this;
    }

    public ChatroomUserData setCan_be_kicked(boolean z16) {
        this.can_be_kicked = z16;
        return this;
    }

    public ChatroomUserData setCan_kick_member(boolean z16) {
        this.can_kick_member = z16;
        return this;
    }

    public ChatroomUserData setChatroom_name(String str) {
        this.chatroom_name = str;
        return this;
    }

    public ChatroomUserData setCreate_account_jump_info(JumpInfo jumpInfo) {
        this.create_account_jump_info = jumpInfo;
        return this;
    }

    public ChatroomUserData setExtern_info(String str) {
        this.extern_info = str;
        return this;
    }

    public ChatroomUserData setH5_profile_jump_info(JumpInfo jumpInfo) {
        this.h5_profile_jump_info = jumpInfo;
        return this;
    }

    public ChatroomUserData setIndentity(AccountIdentityInfo accountIdentityInfo) {
        this.indentity = accountIdentityInfo;
        return this;
    }

    public ChatroomUserData setIs_authorized(boolean z16) {
        this.is_authorized = z16;
        return this;
    }

    public ChatroomUserData setIs_robot(boolean z16) {
        this.is_robot = z16;
        return this;
    }

    public ChatroomUserData setIs_self(boolean z16) {
        this.is_self = z16;
        return this;
    }

    public ChatroomUserData setJump_info(JumpInfo jumpInfo) {
        this.jump_info = jumpInfo;
        return this;
    }

    public ChatroomUserData setLbs_info(LbsInfo lbsInfo) {
        this.lbs_info = lbsInfo;
        return this;
    }

    public ChatroomUserData setNickname(String str) {
        this.nickname = str;
        return this;
    }

    public ChatroomUserData setRole(int i16) {
        this.role = i16;
        return this;
    }

    public ChatroomUserData setSex(int i16) {
        this.sex = i16;
        return this;
    }

    public ChatroomUserData setSignature(String str) {
        this.signature = str;
        return this;
    }

    public ChatroomUserData setTag_info(TagInfo tagInfo) {
        this.tag_info = tagInfo;
        return this;
    }

    public ChatroomUserData setUser_role(UserRole userRole) {
        this.user_role = userRole;
        return this;
    }

    public ChatroomUserData setUsername(String str) {
        this.username = str;
        return this;
    }
}
