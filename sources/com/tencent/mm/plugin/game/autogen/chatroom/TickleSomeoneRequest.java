package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class TickleSomeoneRequest extends df5 {
    public String chatroom_name;
    public String to_username;

    public static final TickleSomeoneRequest create() {
        return new TickleSomeoneRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof TickleSomeoneRequest)) {
            return false;
        }
        TickleSomeoneRequest tickleSomeoneRequest = (TickleSomeoneRequest) fVar;
        return oy0.f.a(this.BaseRequest, tickleSomeoneRequest.BaseRequest) && oy0.f.a(this.chatroom_name, tickleSomeoneRequest.chatroom_name) && oy0.f.a(this.to_username, tickleSomeoneRequest.to_username);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.chatroom_name;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.to_username;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.chatroom_name;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.to_username;
            return str4 != null ? i17 + gl5.a.j(3, str4) : i17;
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
        TickleSomeoneRequest tickleSomeoneRequest = (TickleSomeoneRequest) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                tickleSomeoneRequest.chatroom_name = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            tickleSomeoneRequest.to_username = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            jd jdVar3 = new jd();
            if (bArr != null && bArr.length > 0) {
                jdVar3.parseFrom(bArr);
            }
            tickleSomeoneRequest.BaseRequest = jdVar3;
        }
        return 0;
    }

    public TickleSomeoneRequest setChatroom_name(String str) {
        this.chatroom_name = str;
        return this;
    }

    public TickleSomeoneRequest setTo_username(String str) {
        this.to_username = str;
        return this;
    }
}
