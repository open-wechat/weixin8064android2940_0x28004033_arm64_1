package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class SlotList extends f {
    public String head_desc;
    public LinkedList<Slot> slot_list = new LinkedList<>();
    public String version;

    public static final SlotList create() {
        return new SlotList();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof SlotList)) {
            return false;
        }
        SlotList slotList = (SlotList) fVar;
        return oy0.f.a(this.slot_list, slotList.slot_list) && oy0.f.a(this.version, slotList.version) && oy0.f.a(this.head_desc, slotList.head_desc);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.g(1, 8, this.slot_list);
            String str = this.version;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.head_desc;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.slot_list) + 0;
            String str3 = this.version;
            if (str3 != null) {
                iG += gl5.a.j(2, str3);
            }
            String str4 = this.head_desc;
            return str4 != null ? iG + gl5.a.j(3, str4) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.slot_list.clear();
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
        SlotList slotList = (SlotList) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                slotList.version = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            slotList.head_desc = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            Slot slot = new Slot();
            if (bArr2 != null && bArr2.length > 0) {
                slot.parseFrom(bArr2);
            }
            slotList.slot_list.add(slot);
        }
        return 0;
    }

    public SlotList setHead_desc(String str) {
        this.head_desc = str;
        return this;
    }

    public SlotList setSlot_list(LinkedList<Slot> linkedList) {
        this.slot_list = linkedList;
        return this;
    }

    public SlotList setVersion(String str) {
        this.version = str;
        return this;
    }
}
