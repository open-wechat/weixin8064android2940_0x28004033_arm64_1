package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.df5;
import wq4.jd;

/* loaded from: classes2.dex */
public class GetMoreChatroomRequest extends df5 {
    public String chatroom_filter;
    public Lbs lbs_info;
    public int limit;

    public static final GetMoreChatroomRequest create() {
        return new GetMoreChatroomRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof GetMoreChatroomRequest)) {
            return false;
        }
        GetMoreChatroomRequest getMoreChatroomRequest = (GetMoreChatroomRequest) fVar;
        return oy0.f.a(this.BaseRequest, getMoreChatroomRequest.BaseRequest) && oy0.f.a(this.chatroom_filter, getMoreChatroomRequest.chatroom_filter) && oy0.f.a(this.lbs_info, getMoreChatroomRequest.lbs_info) && oy0.f.a(Integer.valueOf(this.limit), Integer.valueOf(getMoreChatroomRequest.limit));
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
            String str = this.chatroom_filter;
            if (str != null) {
                aVar.j(2, str);
            }
            Lbs lbs = this.lbs_info;
            if (lbs != null) {
                aVar.i(3, lbs.computeSize());
                this.lbs_info.writeFields(aVar);
            }
            aVar.e(4, this.limit);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.chatroom_filter;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            Lbs lbs2 = this.lbs_info;
            if (lbs2 != null) {
                i17 += gl5.a.i(3, lbs2.computeSize());
            }
            return i17 + gl5.a.e(4, this.limit);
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
        GetMoreChatroomRequest getMoreChatroomRequest = (GetMoreChatroomRequest) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                getMoreChatroomRequest.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            getMoreChatroomRequest.chatroom_filter = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            getMoreChatroomRequest.limit = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            Lbs lbs3 = new Lbs();
            if (bArr2 != null && bArr2.length > 0) {
                lbs3.parseFrom(bArr2);
            }
            getMoreChatroomRequest.lbs_info = lbs3;
        }
        return 0;
    }

    public GetMoreChatroomRequest setChatroom_filter(String str) {
        this.chatroom_filter = str;
        return this;
    }

    public GetMoreChatroomRequest setLbs_info(Lbs lbs) {
        this.lbs_info = lbs;
        return this;
    }

    public GetMoreChatroomRequest setLimit(int i16) {
        this.limit = i16;
        return this;
    }
}
