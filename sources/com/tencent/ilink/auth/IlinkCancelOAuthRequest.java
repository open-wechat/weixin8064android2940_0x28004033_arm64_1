package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes2.dex */
public class IlinkCancelOAuthRequest extends f {
    private static final IlinkCancelOAuthRequest DEFAULT_INSTANCE = new IlinkCancelOAuthRequest();
    private LinkedList<String> ilink_appid_list = new LinkedList<>();
    private final boolean[] hasSetFields = new boolean[2];

    public static IlinkCancelOAuthRequest create() {
        return new IlinkCancelOAuthRequest();
    }

    public static IlinkCancelOAuthRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static IlinkCancelOAuthRequest newBuilder() {
        return new IlinkCancelOAuthRequest();
    }

    public IlinkCancelOAuthRequest addAllElementIlinkAppidList(Collection<String> collection) {
        this.ilink_appid_list.addAll(collection);
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkCancelOAuthRequest addElementIlinkAppidList(String str) {
        this.ilink_appid_list.add(str);
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkCancelOAuthRequest build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof IlinkCancelOAuthRequest) && oy0.f.a(this.ilink_appid_list, ((IlinkCancelOAuthRequest) fVar).ilink_appid_list);
    }

    public LinkedList<String> getIlinkAppidList() {
        return this.ilink_appid_list;
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasIlinkAppidList() {
        return hasFieldNumber(1);
    }

    public IlinkCancelOAuthRequest mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new IlinkCancelOAuthRequest();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).g(1, 1, this.ilink_appid_list);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 1, this.ilink_appid_list) + 0;
        }
        if (i16 == 2) {
            this.ilink_appid_list.clear();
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
        this.ilink_appid_list.add(aVar2.k(iIntValue));
        this.hasSetFields[1] = true;
        return 0;
    }

    public IlinkCancelOAuthRequest setIlinkAppidList(LinkedList<String> linkedList) {
        this.ilink_appid_list = linkedList;
        this.hasSetFields[1] = true;
        return this;
    }

    public IlinkCancelOAuthRequest mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public IlinkCancelOAuthRequest parseFrom(byte[] bArr) {
        return (IlinkCancelOAuthRequest) super.parseFrom(bArr);
    }
}
