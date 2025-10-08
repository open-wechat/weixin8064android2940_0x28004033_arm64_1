package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes2.dex */
public class GetChatroomPanelResponse extends yf5 {
    public ChatroomPanel chatroom_panel;

    public static final GetChatroomPanelResponse create() {
        return new GetChatroomPanelResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof GetChatroomPanelResponse)) {
            return false;
        }
        GetChatroomPanelResponse getChatroomPanelResponse = (GetChatroomPanelResponse) fVar;
        return oy0.f.a(this.BaseResponse, getChatroomPanelResponse.BaseResponse) && oy0.f.a(this.chatroom_panel, getChatroomPanelResponse.chatroom_panel);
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
            ChatroomPanel chatroomPanel = this.chatroom_panel;
            if (chatroomPanel != null) {
                aVar.i(2, chatroomPanel.computeSize());
                this.chatroom_panel.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            ChatroomPanel chatroomPanel2 = this.chatroom_panel;
            return chatroomPanel2 != null ? i17 + gl5.a.i(2, chatroomPanel2.computeSize()) : i17;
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
        GetChatroomPanelResponse getChatroomPanelResponse = (GetChatroomPanelResponse) objArr[1];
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
                getChatroomPanelResponse.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            ChatroomPanel chatroomPanel3 = new ChatroomPanel();
            if (bArr2 != null && bArr2.length > 0) {
                chatroomPanel3.parseFrom(bArr2);
            }
            getChatroomPanelResponse.chatroom_panel = chatroomPanel3;
        }
        return 0;
    }

    public GetChatroomPanelResponse setChatroom_panel(ChatroomPanel chatroomPanel) {
        this.chatroom_panel = chatroomPanel;
        return this;
    }
}
