package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class GetMyChatroomRequest extends df5 {
    public LinkedList<String> chatroom_name_list = new LinkedList<>();
    public String first_chatroom_name;
    public int scene_type;
    public String version;

    public static final GetMyChatroomRequest create() {
        return new GetMyChatroomRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof GetMyChatroomRequest)) {
            return false;
        }
        GetMyChatroomRequest getMyChatroomRequest = (GetMyChatroomRequest) fVar;
        return oy0.f.a(this.BaseRequest, getMyChatroomRequest.BaseRequest) && oy0.f.a(this.version, getMyChatroomRequest.version) && oy0.f.a(this.chatroom_name_list, getMyChatroomRequest.chatroom_name_list) && oy0.f.a(this.first_chatroom_name, getMyChatroomRequest.first_chatroom_name) && oy0.f.a(Integer.valueOf(this.scene_type), Integer.valueOf(getMyChatroomRequest.scene_type));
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
            String str = this.version;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, this.chatroom_name_list);
            String str2 = this.first_chatroom_name;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.scene_type);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.version;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iG = i17 + gl5.a.g(3, 1, this.chatroom_name_list);
            String str4 = this.first_chatroom_name;
            if (str4 != null) {
                iG += gl5.a.j(4, str4);
            }
            return iG + gl5.a.e(5, this.scene_type);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.chatroom_name_list.clear();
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
        GetMyChatroomRequest getMyChatroomRequest = (GetMyChatroomRequest) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                getMyChatroomRequest.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            getMyChatroomRequest.version = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            getMyChatroomRequest.chatroom_name_list.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 4) {
            getMyChatroomRequest.first_chatroom_name = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        getMyChatroomRequest.scene_type = aVar3.g(iIntValue);
        return 0;
    }

    public GetMyChatroomRequest setChatroom_name_list(LinkedList<String> linkedList) {
        this.chatroom_name_list = linkedList;
        return this;
    }

    public GetMyChatroomRequest setFirst_chatroom_name(String str) {
        this.first_chatroom_name = str;
        return this;
    }

    public GetMyChatroomRequest setScene_type(int i16) {
        this.scene_type = i16;
        return this;
    }

    public GetMyChatroomRequest setVersion(String str) {
        this.version = str;
        return this;
    }
}
