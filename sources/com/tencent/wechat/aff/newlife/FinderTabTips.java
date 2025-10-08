package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes2.dex */
public class FinderTabTips extends f {
    private static final FinderTabTips DEFAULT_INSTANCE = new FinderTabTips();
    public LinkedList<FinderTabTipsInfo> tab_tips_info = new LinkedList<>();

    public static FinderTabTips create() {
        return new FinderTabTips();
    }

    public static FinderTabTips getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static FinderTabTips newBuilder() {
        return new FinderTabTips();
    }

    public FinderTabTips addAllElementTabTipsInfo(Collection<FinderTabTipsInfo> collection) {
        this.tab_tips_info.addAll(collection);
        return this;
    }

    public FinderTabTips addAllElementTab_tips_info(Collection<FinderTabTipsInfo> collection) {
        this.tab_tips_info.addAll(collection);
        return this;
    }

    public FinderTabTips addElementTabTipsInfo(FinderTabTipsInfo finderTabTipsInfo) {
        this.tab_tips_info.add(finderTabTipsInfo);
        return this;
    }

    public FinderTabTips addElementTab_tips_info(FinderTabTipsInfo finderTabTipsInfo) {
        this.tab_tips_info.add(finderTabTipsInfo);
        return this;
    }

    public FinderTabTips build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof FinderTabTips) && oy0.f.a(this.tab_tips_info, ((FinderTabTips) fVar).tab_tips_info);
    }

    public LinkedList<FinderTabTipsInfo> getTabTipsInfo() {
        return this.tab_tips_info;
    }

    public LinkedList<FinderTabTipsInfo> getTab_tips_info() {
        return this.tab_tips_info;
    }

    public FinderTabTips mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new FinderTabTips();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).g(1, 8, this.tab_tips_info);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.tab_tips_info) + 0;
        }
        if (i16 == 2) {
            this.tab_tips_info.clear();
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
            FinderTabTipsInfo finderTabTipsInfo = new FinderTabTipsInfo();
            if (bArr != null && bArr.length > 0) {
                finderTabTipsInfo.parseFrom(bArr);
            }
            this.tab_tips_info.add(finderTabTipsInfo);
        }
        return 0;
    }

    public FinderTabTips setTabTipsInfo(LinkedList<FinderTabTipsInfo> linkedList) {
        this.tab_tips_info = linkedList;
        return this;
    }

    public FinderTabTips setTab_tips_info(LinkedList<FinderTabTipsInfo> linkedList) {
        this.tab_tips_info = linkedList;
        return this;
    }

    public FinderTabTips mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public FinderTabTips parseFrom(byte[] bArr) {
        return (FinderTabTips) super.parseFrom(bArr);
    }
}
