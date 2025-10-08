package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes2.dex */
public class ChatroomPanel extends f {
    public String panel_icon;
    public LinkedList<Panel> panel_list = new LinkedList<>();
    public String panel_text;

    public static final ChatroomPanel create() {
        return new ChatroomPanel();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof ChatroomPanel)) {
            return false;
        }
        ChatroomPanel chatroomPanel = (ChatroomPanel) fVar;
        return oy0.f.a(this.panel_list, chatroomPanel.panel_list) && oy0.f.a(this.panel_icon, chatroomPanel.panel_icon) && oy0.f.a(this.panel_text, chatroomPanel.panel_text);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.g(1, 8, this.panel_list);
            String str = this.panel_icon;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.panel_text;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.panel_list) + 0;
            String str3 = this.panel_icon;
            if (str3 != null) {
                iG += gl5.a.j(2, str3);
            }
            String str4 = this.panel_text;
            return str4 != null ? iG + gl5.a.j(3, str4) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.panel_list.clear();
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
        ChatroomPanel chatroomPanel = (ChatroomPanel) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                chatroomPanel.panel_icon = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            chatroomPanel.panel_text = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            Panel panel = new Panel();
            if (bArr2 != null && bArr2.length > 0) {
                panel.parseFrom(bArr2);
            }
            chatroomPanel.panel_list.add(panel);
        }
        return 0;
    }

    public ChatroomPanel setPanel_icon(String str) {
        this.panel_icon = str;
        return this;
    }

    public ChatroomPanel setPanel_list(LinkedList<Panel> linkedList) {
        this.panel_list = linkedList;
        return this;
    }

    public ChatroomPanel setPanel_text(String str) {
        this.panel_text = str;
        return this;
    }
}
