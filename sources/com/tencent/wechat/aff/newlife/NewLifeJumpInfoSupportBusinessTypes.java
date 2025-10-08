package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes2.dex */
public class NewLifeJumpInfoSupportBusinessTypes extends f {
    private static final NewLifeJumpInfoSupportBusinessTypes DEFAULT_INSTANCE = new NewLifeJumpInfoSupportBusinessTypes();
    public LinkedList<Integer> business_types = new LinkedList<>();

    public static NewLifeJumpInfoSupportBusinessTypes create() {
        return new NewLifeJumpInfoSupportBusinessTypes();
    }

    public static NewLifeJumpInfoSupportBusinessTypes getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static NewLifeJumpInfoSupportBusinessTypes newBuilder() {
        return new NewLifeJumpInfoSupportBusinessTypes();
    }

    public NewLifeJumpInfoSupportBusinessTypes addAllElementBusinessTypes(Collection<Integer> collection) {
        this.business_types.addAll(collection);
        return this;
    }

    public NewLifeJumpInfoSupportBusinessTypes addAllElementBusiness_types(Collection<Integer> collection) {
        this.business_types.addAll(collection);
        return this;
    }

    public NewLifeJumpInfoSupportBusinessTypes addElementBusinessTypes(int i16) {
        this.business_types.add(Integer.valueOf(i16));
        return this;
    }

    public NewLifeJumpInfoSupportBusinessTypes addElementBusiness_types(int i16) {
        this.business_types.add(Integer.valueOf(i16));
        return this;
    }

    public NewLifeJumpInfoSupportBusinessTypes build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof NewLifeJumpInfoSupportBusinessTypes) && oy0.f.a(this.business_types, ((NewLifeJumpInfoSupportBusinessTypes) fVar).business_types);
    }

    public LinkedList<Integer> getBusinessTypes() {
        return this.business_types;
    }

    public LinkedList<Integer> getBusiness_types() {
        return this.business_types;
    }

    public NewLifeJumpInfoSupportBusinessTypes mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new NewLifeJumpInfoSupportBusinessTypes();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).g(1, 2, this.business_types);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 2, this.business_types) + 0;
        }
        if (i16 == 2) {
            this.business_types.clear();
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
        this.business_types.add(Integer.valueOf(aVar2.g(iIntValue)));
        return 0;
    }

    public NewLifeJumpInfoSupportBusinessTypes setBusinessTypes(LinkedList<Integer> linkedList) {
        this.business_types = linkedList;
        return this;
    }

    public NewLifeJumpInfoSupportBusinessTypes setBusiness_types(LinkedList<Integer> linkedList) {
        this.business_types = linkedList;
        return this;
    }

    public NewLifeJumpInfoSupportBusinessTypes mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public NewLifeJumpInfoSupportBusinessTypes parseFrom(byte[] bArr) {
        return (NewLifeJumpInfoSupportBusinessTypes) super.parseFrom(bArr);
    }
}
