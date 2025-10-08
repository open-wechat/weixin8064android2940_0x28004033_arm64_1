package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class ChatroomEnterInfo extends f {
    public BackgroundInfo background_info;
    public String buttom_desc;
    public LinkedList<ContentBlock> content_list = new LinkedList<>();
    public String report_str;
    public String title;
    public UserEnterOption user_enter_option;

    public static final ChatroomEnterInfo create() {
        return new ChatroomEnterInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ChatroomEnterInfo)) {
            return false;
        }
        ChatroomEnterInfo chatroomEnterInfo = (ChatroomEnterInfo) fVar;
        return oy0.f.a(this.title, chatroomEnterInfo.title) && oy0.f.a(this.content_list, chatroomEnterInfo.content_list) && oy0.f.a(this.user_enter_option, chatroomEnterInfo.user_enter_option) && oy0.f.a(this.buttom_desc, chatroomEnterInfo.buttom_desc) && oy0.f.a(this.background_info, chatroomEnterInfo.background_info) && oy0.f.a(this.report_str, chatroomEnterInfo.report_str);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.title;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, this.content_list);
            UserEnterOption userEnterOption = this.user_enter_option;
            if (userEnterOption != null) {
                aVar.i(3, userEnterOption.computeSize());
                this.user_enter_option.writeFields(aVar);
            }
            String str2 = this.buttom_desc;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            BackgroundInfo backgroundInfo = this.background_info;
            if (backgroundInfo != null) {
                aVar.i(5, backgroundInfo.computeSize());
                this.background_info.writeFields(aVar);
            }
            String str3 = this.report_str;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.title;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.g(2, 8, this.content_list);
            UserEnterOption userEnterOption2 = this.user_enter_option;
            if (userEnterOption2 != null) {
                iJ += gl5.a.i(3, userEnterOption2.computeSize());
            }
            String str5 = this.buttom_desc;
            if (str5 != null) {
                iJ += gl5.a.j(4, str5);
            }
            BackgroundInfo backgroundInfo2 = this.background_info;
            if (backgroundInfo2 != null) {
                iJ += gl5.a.i(5, backgroundInfo2.computeSize());
            }
            String str6 = this.report_str;
            return str6 != null ? iJ + gl5.a.j(6, str6) : iJ;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.content_list.clear();
            hl5.a aVar2 = new hl5.a(bArr, f.unknownTagHandler);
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
        ChatroomEnterInfo chatroomEnterInfo = (ChatroomEnterInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                chatroomEnterInfo.title = aVar3.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ContentBlock contentBlock = new ContentBlock();
                    if (bArr2 != null && bArr2.length > 0) {
                        contentBlock.parseFrom(bArr2);
                    }
                    chatroomEnterInfo.content_list.add(contentBlock);
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    UserEnterOption userEnterOption3 = new UserEnterOption();
                    if (bArr3 != null && bArr3.length > 0) {
                        userEnterOption3.parseFrom(bArr3);
                    }
                    chatroomEnterInfo.user_enter_option = userEnterOption3;
                }
                return 0;
            case 4:
                chatroomEnterInfo.buttom_desc = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    BackgroundInfo backgroundInfo3 = new BackgroundInfo();
                    if (bArr4 != null && bArr4.length > 0) {
                        backgroundInfo3.parseFrom(bArr4);
                    }
                    chatroomEnterInfo.background_info = backgroundInfo3;
                }
                return 0;
            case 6:
                chatroomEnterInfo.report_str = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    public ChatroomEnterInfo setBackground_info(BackgroundInfo backgroundInfo) {
        this.background_info = backgroundInfo;
        return this;
    }

    public ChatroomEnterInfo setButtom_desc(String str) {
        this.buttom_desc = str;
        return this;
    }

    public ChatroomEnterInfo setContent_list(LinkedList<ContentBlock> linkedList) {
        this.content_list = linkedList;
        return this;
    }

    public ChatroomEnterInfo setReport_str(String str) {
        this.report_str = str;
        return this;
    }

    public ChatroomEnterInfo setTitle(String str) {
        this.title = str;
        return this;
    }

    public ChatroomEnterInfo setUser_enter_option(UserEnterOption userEnterOption) {
        this.user_enter_option = userEnterOption;
        return this;
    }
}
