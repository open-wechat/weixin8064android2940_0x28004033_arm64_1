package com.tencent.ilink.network;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class H5TransferRouteInfo extends f {
    private static final H5TransferRouteInfo DEFAULT_INSTANCE = new H5TransferRouteInfo();
    private LinkedList<H5TransferRouteItem> route_item_list = new LinkedList<>();
    private final boolean[] hasSetFields = new boolean[2];

    public static H5TransferRouteInfo create() {
        return new H5TransferRouteInfo();
    }

    public static H5TransferRouteInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static H5TransferRouteInfo newBuilder() {
        return new H5TransferRouteInfo();
    }

    public H5TransferRouteInfo addAllElementRouteItemList(Collection<H5TransferRouteItem> collection) {
        this.route_item_list.addAll(collection);
        this.hasSetFields[1] = true;
        return this;
    }

    public H5TransferRouteInfo addElementRouteItemList(H5TransferRouteItem h5TransferRouteItem) {
        this.route_item_list.add(h5TransferRouteItem);
        this.hasSetFields[1] = true;
        return this;
    }

    public H5TransferRouteInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof H5TransferRouteInfo) && oy0.f.a(this.route_item_list, ((H5TransferRouteInfo) fVar).route_item_list);
    }

    public LinkedList<H5TransferRouteItem> getRouteItemList() {
        return this.route_item_list;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasRouteItemList() {
        return hasFieldNumber(1);
    }

    public H5TransferRouteInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new H5TransferRouteInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).g(1, 8, this.route_item_list);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.route_item_list) + 0;
        }
        if (i16 == 2) {
            this.route_item_list.clear();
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
            H5TransferRouteItem h5TransferRouteItem = new H5TransferRouteItem();
            if (bArr != null && bArr.length > 0) {
                h5TransferRouteItem.parseFrom(bArr);
            }
            this.route_item_list.add(h5TransferRouteItem);
        }
        this.hasSetFields[1] = true;
        return 0;
    }

    public H5TransferRouteInfo setRouteItemList(LinkedList<H5TransferRouteItem> linkedList) {
        this.route_item_list = linkedList;
        this.hasSetFields[1] = true;
        return this;
    }

    public H5TransferRouteInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public H5TransferRouteInfo parseFrom(byte[] bArr) {
        return (H5TransferRouteInfo) super.parseFrom(bArr);
    }
}
