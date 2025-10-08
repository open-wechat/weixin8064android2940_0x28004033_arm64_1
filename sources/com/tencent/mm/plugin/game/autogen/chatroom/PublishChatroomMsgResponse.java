package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class PublishChatroomMsgResponse extends yf5 {
    public TopicInfo topic_info;

    public static final PublishChatroomMsgResponse create() {
        return new PublishChatroomMsgResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof PublishChatroomMsgResponse)) {
            return false;
        }
        PublishChatroomMsgResponse publishChatroomMsgResponse = (PublishChatroomMsgResponse) fVar;
        return oy0.f.a(this.BaseResponse, publishChatroomMsgResponse.BaseResponse) && oy0.f.a(this.topic_info, publishChatroomMsgResponse.topic_info);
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
            TopicInfo topicInfo = this.topic_info;
            if (topicInfo != null) {
                aVar.i(2, topicInfo.computeSize());
                this.topic_info.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            TopicInfo topicInfo2 = this.topic_info;
            return topicInfo2 != null ? i17 + gl5.a.i(2, topicInfo2.computeSize()) : i17;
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
        PublishChatroomMsgResponse publishChatroomMsgResponse = (PublishChatroomMsgResponse) objArr[1];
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
                publishChatroomMsgResponse.BaseResponse = kdVar3;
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
            TopicInfo topicInfo3 = new TopicInfo();
            if (bArr2 != null && bArr2.length > 0) {
                topicInfo3.parseFrom(bArr2);
            }
            publishChatroomMsgResponse.topic_info = topicInfo3;
        }
        return 0;
    }

    public PublishChatroomMsgResponse setTopic_info(TopicInfo topicInfo) {
        this.topic_info = topicInfo;
        return this;
    }
}
