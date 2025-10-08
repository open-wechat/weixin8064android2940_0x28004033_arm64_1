package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class WebSearchRequestSyncConfig extends f {
    private static final WebSearchRequestSyncConfig DEFAULT_INSTANCE = new WebSearchRequestSyncConfig();
    public boolean hasEntranceReddot = false;
    public LinkedList<FinderRedDotCtrlInfo> waitWebSearchCtrlInfoList = new LinkedList<>();

    public static WebSearchRequestSyncConfig create() {
        return new WebSearchRequestSyncConfig();
    }

    public static WebSearchRequestSyncConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static WebSearchRequestSyncConfig newBuilder() {
        return new WebSearchRequestSyncConfig();
    }

    public WebSearchRequestSyncConfig addAllElementWaitWebSearchCtrlInfoList(Collection<FinderRedDotCtrlInfo> collection) {
        this.waitWebSearchCtrlInfoList.addAll(collection);
        return this;
    }

    public WebSearchRequestSyncConfig addElementWaitWebSearchCtrlInfoList(FinderRedDotCtrlInfo finderRedDotCtrlInfo) {
        this.waitWebSearchCtrlInfoList.add(finderRedDotCtrlInfo);
        return this;
    }

    public WebSearchRequestSyncConfig build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof WebSearchRequestSyncConfig)) {
            return false;
        }
        WebSearchRequestSyncConfig webSearchRequestSyncConfig = (WebSearchRequestSyncConfig) fVar;
        return oy0.f.a(Boolean.valueOf(this.hasEntranceReddot), Boolean.valueOf(webSearchRequestSyncConfig.hasEntranceReddot)) && oy0.f.a(this.waitWebSearchCtrlInfoList, webSearchRequestSyncConfig.waitWebSearchCtrlInfoList);
    }

    public boolean getHasEntranceReddot() {
        return this.hasEntranceReddot;
    }

    public LinkedList<FinderRedDotCtrlInfo> getWaitWebSearchCtrlInfoList() {
        return this.waitWebSearchCtrlInfoList;
    }

    public WebSearchRequestSyncConfig mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new WebSearchRequestSyncConfig();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.a(1, this.hasEntranceReddot);
            aVar.g(2, 8, this.waitWebSearchCtrlInfoList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.hasEntranceReddot) + 0 + gl5.a.g(2, 8, this.waitWebSearchCtrlInfoList);
        }
        if (i16 == 2) {
            this.waitWebSearchCtrlInfoList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.hasEntranceReddot = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            FinderRedDotCtrlInfo finderRedDotCtrlInfo = new FinderRedDotCtrlInfo();
            if (bArr != null && bArr.length > 0) {
                finderRedDotCtrlInfo.parseFrom(bArr);
            }
            this.waitWebSearchCtrlInfoList.add(finderRedDotCtrlInfo);
        }
        return 0;
    }

    public WebSearchRequestSyncConfig setHasEntranceReddot(boolean z16) {
        this.hasEntranceReddot = z16;
        return this;
    }

    public WebSearchRequestSyncConfig setWaitWebSearchCtrlInfoList(LinkedList<FinderRedDotCtrlInfo> linkedList) {
        this.waitWebSearchCtrlInfoList = linkedList;
        return this;
    }

    public WebSearchRequestSyncConfig mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public WebSearchRequestSyncConfig parseFrom(byte[] bArr) {
        return (WebSearchRequestSyncConfig) super.parseFrom(bArr);
    }
}
