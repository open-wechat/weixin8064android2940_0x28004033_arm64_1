package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class Slot extends f {
    public JumpInfo jump_info;
    public OnlineUser online_user_status;
    public int slot_type;

    public static final Slot create() {
        return new Slot();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof Slot)) {
            return false;
        }
        Slot slot = (Slot) fVar;
        return oy0.f.a(Integer.valueOf(this.slot_type), Integer.valueOf(slot.slot_type)) && oy0.f.a(this.online_user_status, slot.online_user_status) && oy0.f.a(this.jump_info, slot.jump_info);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.slot_type);
            OnlineUser onlineUser = this.online_user_status;
            if (onlineUser != null) {
                aVar.i(2, onlineUser.computeSize());
                this.online_user_status.writeFields(aVar);
            }
            JumpInfo jumpInfo = this.jump_info;
            if (jumpInfo != null) {
                aVar.i(3, jumpInfo.computeSize());
                this.jump_info.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.slot_type) + 0;
            OnlineUser onlineUser2 = this.online_user_status;
            if (onlineUser2 != null) {
                iE += gl5.a.i(2, onlineUser2.computeSize());
            }
            JumpInfo jumpInfo2 = this.jump_info;
            return jumpInfo2 != null ? iE + gl5.a.i(3, jumpInfo2.computeSize()) : iE;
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
        Slot slot = (Slot) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            slot.slot_type = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                OnlineUser onlineUser3 = new OnlineUser();
                if (bArr != null && bArr.length > 0) {
                    onlineUser3.parseFrom(bArr);
                }
                slot.online_user_status = onlineUser3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            JumpInfo jumpInfo3 = new JumpInfo();
            if (bArr2 != null && bArr2.length > 0) {
                jumpInfo3.parseFrom(bArr2);
            }
            slot.jump_info = jumpInfo3;
        }
        return 0;
    }

    public Slot setJump_info(JumpInfo jumpInfo) {
        this.jump_info = jumpInfo;
        return this;
    }

    public Slot setOnline_user_status(OnlineUser onlineUser) {
        this.online_user_status = onlineUser;
        return this;
    }

    public Slot setSlot_type(int i16) {
        this.slot_type = i16;
        return this;
    }
}
