package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes2.dex */
public class NewLifeMentionInfoList extends f {
    private static final NewLifeMentionInfoList DEFAULT_INSTANCE = new NewLifeMentionInfoList();
    public LinkedList<NewLifeMention> mentionList = new LinkedList<>();

    public static NewLifeMentionInfoList create() {
        return new NewLifeMentionInfoList();
    }

    public static NewLifeMentionInfoList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static NewLifeMentionInfoList newBuilder() {
        return new NewLifeMentionInfoList();
    }

    public NewLifeMentionInfoList addAllElementMentionList(Collection<NewLifeMention> collection) {
        this.mentionList.addAll(collection);
        return this;
    }

    public NewLifeMentionInfoList addElementMentionList(NewLifeMention newLifeMention) {
        this.mentionList.add(newLifeMention);
        return this;
    }

    public NewLifeMentionInfoList build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof NewLifeMentionInfoList) && oy0.f.a(this.mentionList, ((NewLifeMentionInfoList) fVar).mentionList);
    }

    public LinkedList<NewLifeMention> getMentionList() {
        return this.mentionList;
    }

    public NewLifeMentionInfoList mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new NewLifeMentionInfoList();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).g(1, 8, this.mentionList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.mentionList) + 0;
        }
        if (i16 == 2) {
            this.mentionList.clear();
            hl5.a aVar = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar)) {
                if (!super.populateBuilderWithField(aVar, this, nextFieldNumber)) {
                    aVar.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar2 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar2.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            NewLifeMention newLifeMention = new NewLifeMention();
            if (bArr != null && bArr.length > 0) {
                newLifeMention.parseFrom(bArr);
            }
            this.mentionList.add(newLifeMention);
        }
        return 0;
    }

    public NewLifeMentionInfoList setMentionList(LinkedList<NewLifeMention> linkedList) {
        this.mentionList = linkedList;
        return this;
    }

    public NewLifeMentionInfoList mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public NewLifeMentionInfoList parseFrom(byte[] bArr) {
        return (NewLifeMentionInfoList) super.parseFrom(bArr);
    }
}
