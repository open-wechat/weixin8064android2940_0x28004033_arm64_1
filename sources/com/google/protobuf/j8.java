package com.google.protobuf;

/* loaded from: classes14.dex */
public interface j8 extends n8, r8 {
    j8 addRepeatedField(b4 b4Var, Object obj);

    k8 build();

    k8 buildPartial();

    @Override // com.google.protobuf.r8
    r3 getDescriptorForType();

    j8 mergeFrom(k8 k8Var);

    j8 mergeFrom(y yVar);

    j8 newBuilderForField(b4 b4Var);

    j8 setField(b4 b4Var, Object obj);

    j8 setUnknownFields(wa waVar);
}
