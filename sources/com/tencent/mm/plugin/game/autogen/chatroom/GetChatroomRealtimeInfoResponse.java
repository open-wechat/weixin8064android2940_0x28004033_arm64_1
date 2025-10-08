package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class GetChatroomRealtimeInfoResponse extends yf5 {
    public AtInfo at_info;
    public Broadcast broadcast;
    public RealtimeControlInfo control_info;
    public ChatroomData current_chatroom_data;
    public String next_version;
    public NotificationBar notification_bar;
    public Popup popup;
    public SlotList slot_list;

    public static final GetChatroomRealtimeInfoResponse create() {
        return new GetChatroomRealtimeInfoResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof GetChatroomRealtimeInfoResponse)) {
            return false;
        }
        GetChatroomRealtimeInfoResponse getChatroomRealtimeInfoResponse = (GetChatroomRealtimeInfoResponse) fVar;
        return oy0.f.a(this.BaseResponse, getChatroomRealtimeInfoResponse.BaseResponse) && oy0.f.a(this.notification_bar, getChatroomRealtimeInfoResponse.notification_bar) && oy0.f.a(this.slot_list, getChatroomRealtimeInfoResponse.slot_list) && oy0.f.a(this.broadcast, getChatroomRealtimeInfoResponse.broadcast) && oy0.f.a(this.next_version, getChatroomRealtimeInfoResponse.next_version) && oy0.f.a(this.at_info, getChatroomRealtimeInfoResponse.at_info) && oy0.f.a(this.current_chatroom_data, getChatroomRealtimeInfoResponse.current_chatroom_data) && oy0.f.a(this.control_info, getChatroomRealtimeInfoResponse.control_info) && oy0.f.a(this.popup, getChatroomRealtimeInfoResponse.popup);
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
            NotificationBar notificationBar = this.notification_bar;
            if (notificationBar != null) {
                aVar.i(2, notificationBar.computeSize());
                this.notification_bar.writeFields(aVar);
            }
            SlotList slotList = this.slot_list;
            if (slotList != null) {
                aVar.i(3, slotList.computeSize());
                this.slot_list.writeFields(aVar);
            }
            Broadcast broadcast = this.broadcast;
            if (broadcast != null) {
                aVar.i(4, broadcast.computeSize());
                this.broadcast.writeFields(aVar);
            }
            String str = this.next_version;
            if (str != null) {
                aVar.j(5, str);
            }
            AtInfo atInfo = this.at_info;
            if (atInfo != null) {
                aVar.i(6, atInfo.computeSize());
                this.at_info.writeFields(aVar);
            }
            ChatroomData chatroomData = this.current_chatroom_data;
            if (chatroomData != null) {
                aVar.i(7, chatroomData.computeSize());
                this.current_chatroom_data.writeFields(aVar);
            }
            RealtimeControlInfo realtimeControlInfo = this.control_info;
            if (realtimeControlInfo != null) {
                aVar.i(8, realtimeControlInfo.computeSize());
                this.control_info.writeFields(aVar);
            }
            Popup popup = this.popup;
            if (popup != null) {
                aVar.i(9, popup.computeSize());
                this.popup.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            NotificationBar notificationBar2 = this.notification_bar;
            if (notificationBar2 != null) {
                i17 += gl5.a.i(2, notificationBar2.computeSize());
            }
            SlotList slotList2 = this.slot_list;
            if (slotList2 != null) {
                i17 += gl5.a.i(3, slotList2.computeSize());
            }
            Broadcast broadcast2 = this.broadcast;
            if (broadcast2 != null) {
                i17 += gl5.a.i(4, broadcast2.computeSize());
            }
            String str2 = this.next_version;
            if (str2 != null) {
                i17 += gl5.a.j(5, str2);
            }
            AtInfo atInfo2 = this.at_info;
            if (atInfo2 != null) {
                i17 += gl5.a.i(6, atInfo2.computeSize());
            }
            ChatroomData chatroomData2 = this.current_chatroom_data;
            if (chatroomData2 != null) {
                i17 += gl5.a.i(7, chatroomData2.computeSize());
            }
            RealtimeControlInfo realtimeControlInfo2 = this.control_info;
            if (realtimeControlInfo2 != null) {
                i17 += gl5.a.i(8, realtimeControlInfo2.computeSize());
            }
            Popup popup2 = this.popup;
            return popup2 != null ? i17 + gl5.a.i(9, popup2.computeSize()) : i17;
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
        GetChatroomRealtimeInfoResponse getChatroomRealtimeInfoResponse = (GetChatroomRealtimeInfoResponse) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    getChatroomRealtimeInfoResponse.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    NotificationBar notificationBar3 = new NotificationBar();
                    if (bArr2 != null && bArr2.length > 0) {
                        notificationBar3.parseFrom(bArr2);
                    }
                    getChatroomRealtimeInfoResponse.notification_bar = notificationBar3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    SlotList slotList3 = new SlotList();
                    if (bArr3 != null && bArr3.length > 0) {
                        slotList3.parseFrom(bArr3);
                    }
                    getChatroomRealtimeInfoResponse.slot_list = slotList3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    Broadcast broadcast3 = new Broadcast();
                    if (bArr4 != null && bArr4.length > 0) {
                        broadcast3.parseFrom(bArr4);
                    }
                    getChatroomRealtimeInfoResponse.broadcast = broadcast3;
                }
                return 0;
            case 5:
                getChatroomRealtimeInfoResponse.next_version = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    AtInfo atInfo3 = new AtInfo();
                    if (bArr5 != null && bArr5.length > 0) {
                        atInfo3.parseFrom(bArr5);
                    }
                    getChatroomRealtimeInfoResponse.at_info = atInfo3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    ChatroomData chatroomData3 = new ChatroomData();
                    if (bArr6 != null && bArr6.length > 0) {
                        chatroomData3.parseFrom(bArr6);
                    }
                    getChatroomRealtimeInfoResponse.current_chatroom_data = chatroomData3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    RealtimeControlInfo realtimeControlInfo3 = new RealtimeControlInfo();
                    if (bArr7 != null && bArr7.length > 0) {
                        realtimeControlInfo3.parseFrom(bArr7);
                    }
                    getChatroomRealtimeInfoResponse.control_info = realtimeControlInfo3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    Popup popup3 = new Popup();
                    if (bArr8 != null && bArr8.length > 0) {
                        popup3.parseFrom(bArr8);
                    }
                    getChatroomRealtimeInfoResponse.popup = popup3;
                }
                return 0;
            default:
                return -1;
        }
    }

    public GetChatroomRealtimeInfoResponse setAt_info(AtInfo atInfo) {
        this.at_info = atInfo;
        return this;
    }

    public GetChatroomRealtimeInfoResponse setBroadcast(Broadcast broadcast) {
        this.broadcast = broadcast;
        return this;
    }

    public GetChatroomRealtimeInfoResponse setControl_info(RealtimeControlInfo realtimeControlInfo) {
        this.control_info = realtimeControlInfo;
        return this;
    }

    public GetChatroomRealtimeInfoResponse setCurrent_chatroom_data(ChatroomData chatroomData) {
        this.current_chatroom_data = chatroomData;
        return this;
    }

    public GetChatroomRealtimeInfoResponse setNext_version(String str) {
        this.next_version = str;
        return this;
    }

    public GetChatroomRealtimeInfoResponse setNotification_bar(NotificationBar notificationBar) {
        this.notification_bar = notificationBar;
        return this;
    }

    public GetChatroomRealtimeInfoResponse setPopup(Popup popup) {
        this.popup = popup;
        return this;
    }

    public GetChatroomRealtimeInfoResponse setSlot_list(SlotList slotList) {
        this.slot_list = slotList;
        return this;
    }
}
