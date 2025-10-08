package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class Broadcast extends f {
    public LinkedList<BroadcastMessage> message_list = new LinkedList<>();
    public String version;

    public static final Broadcast create() {
        return new Broadcast();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof Broadcast)) {
            return false;
        }
        Broadcast broadcast = (Broadcast) fVar;
        return oy0.f.a(this.message_list, broadcast.message_list) && oy0.f.a(this.version, broadcast.version);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.g(1, 8, this.message_list);
            String str = this.version;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.message_list) + 0;
            String str2 = this.version;
            return str2 != null ? iG + gl5.a.j(2, str2) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.message_list.clear();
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
        Broadcast broadcast = (Broadcast) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            broadcast.version = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            BroadcastMessage broadcastMessage = new BroadcastMessage();
            if (bArr2 != null && bArr2.length > 0) {
                broadcastMessage.parseFrom(bArr2);
            }
            broadcast.message_list.add(broadcastMessage);
        }
        return 0;
    }

    public Broadcast setMessage_list(LinkedList<BroadcastMessage> linkedList) {
        this.message_list = linkedList;
        return this;
    }

    public Broadcast setVersion(String str) {
        this.version = str;
        return this;
    }
}
