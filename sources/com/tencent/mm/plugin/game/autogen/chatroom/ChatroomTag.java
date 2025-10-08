package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class ChatroomTag extends f {
    public Color background_color;
    public boolean bold;
    public Color color;
    public String desc;
    public String icon;
    public long tag_id;
    public JumpInfo tag_jump_info;

    public static final ChatroomTag create() {
        return new ChatroomTag();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ChatroomTag)) {
            return false;
        }
        ChatroomTag chatroomTag = (ChatroomTag) fVar;
        return oy0.f.a(this.desc, chatroomTag.desc) && oy0.f.a(this.icon, chatroomTag.icon) && oy0.f.a(this.background_color, chatroomTag.background_color) && oy0.f.a(this.color, chatroomTag.color) && oy0.f.a(this.tag_jump_info, chatroomTag.tag_jump_info) && oy0.f.a(Long.valueOf(this.tag_id), Long.valueOf(chatroomTag.tag_id)) && oy0.f.a(Boolean.valueOf(this.bold), Boolean.valueOf(chatroomTag.bold));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.desc;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.icon;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            Color color = this.background_color;
            if (color != null) {
                aVar.i(3, color.computeSize());
                this.background_color.writeFields(aVar);
            }
            Color color2 = this.color;
            if (color2 != null) {
                aVar.i(4, color2.computeSize());
                this.color.writeFields(aVar);
            }
            JumpInfo jumpInfo = this.tag_jump_info;
            if (jumpInfo != null) {
                aVar.i(5, jumpInfo.computeSize());
                this.tag_jump_info.writeFields(aVar);
            }
            aVar.h(6, this.tag_id);
            aVar.a(7, this.bold);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.desc;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.icon;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            Color color3 = this.background_color;
            if (color3 != null) {
                iJ += gl5.a.i(3, color3.computeSize());
            }
            Color color4 = this.color;
            if (color4 != null) {
                iJ += gl5.a.i(4, color4.computeSize());
            }
            JumpInfo jumpInfo2 = this.tag_jump_info;
            if (jumpInfo2 != null) {
                iJ += gl5.a.i(5, jumpInfo2.computeSize());
            }
            return iJ + gl5.a.h(6, this.tag_id) + gl5.a.a(7, this.bold);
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
        ChatroomTag chatroomTag = (ChatroomTag) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                chatroomTag.desc = aVar3.k(iIntValue);
                return 0;
            case 2:
                chatroomTag.icon = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    Color color5 = new Color();
                    if (bArr != null && bArr.length > 0) {
                        color5.parseFrom(bArr);
                    }
                    chatroomTag.background_color = color5;
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    Color color6 = new Color();
                    if (bArr2 != null && bArr2.length > 0) {
                        color6.parseFrom(bArr2);
                    }
                    chatroomTag.color = color6;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    JumpInfo jumpInfo3 = new JumpInfo();
                    if (bArr3 != null && bArr3.length > 0) {
                        jumpInfo3.parseFrom(bArr3);
                    }
                    chatroomTag.tag_jump_info = jumpInfo3;
                }
                return 0;
            case 6:
                chatroomTag.tag_id = aVar3.i(iIntValue);
                return 0;
            case 7:
                chatroomTag.bold = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    public ChatroomTag setBackground_color(Color color) {
        this.background_color = color;
        return this;
    }

    public ChatroomTag setBold(boolean z16) {
        this.bold = z16;
        return this;
    }

    public ChatroomTag setColor(Color color) {
        this.color = color;
        return this;
    }

    public ChatroomTag setDesc(String str) {
        this.desc = str;
        return this;
    }

    public ChatroomTag setIcon(String str) {
        this.icon = str;
        return this;
    }

    public ChatroomTag setTag_id(long j16) {
        this.tag_id = j16;
        return this;
    }

    public ChatroomTag setTag_jump_info(JumpInfo jumpInfo) {
        this.tag_jump_info = jumpInfo;
        return this;
    }
}
