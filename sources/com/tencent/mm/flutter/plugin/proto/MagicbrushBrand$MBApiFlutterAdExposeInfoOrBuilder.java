package com.tencent.mm.flutter.plugin.proto;

import com.google.protobuf.b4;
import com.google.protobuf.g4;
import com.google.protobuf.k8;
import com.google.protobuf.o8;
import com.google.protobuf.r3;
import com.google.protobuf.r8;
import com.google.protobuf.wa;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public interface MagicbrushBrand$MBApiFlutterAdExposeInfoOrBuilder extends r8 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.r8
    /* synthetic */ Map getAllFields();

    int getCardType();

    @Override // com.google.protobuf.r8
    /* synthetic */ k8 getDefaultInstanceForType();

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    /* synthetic */ o8 getDefaultInstanceForType();

    @Override // com.google.protobuf.r8
    /* synthetic */ r3 getDescriptorForType();

    long getExposeTime();

    int getExposeType();

    @Override // com.google.protobuf.r8
    /* synthetic */ Object getField(b4 b4Var);

    String getFrameSetName();

    com.google.protobuf.y getFrameSetNameBytes();

    /* synthetic */ String getInitializationErrorString();

    /* synthetic */ b4 getOneofFieldDescriptor(g4 g4Var);

    /* synthetic */ Object getRepeatedField(b4 b4Var, int i16);

    /* synthetic */ int getRepeatedFieldCount(b4 b4Var);

    @Override // com.google.protobuf.r8
    /* synthetic */ wa getUnknownFields();

    boolean hasCardType();

    boolean hasExposeTime();

    boolean hasExposeType();

    @Override // com.google.protobuf.r8
    /* synthetic */ boolean hasField(b4 b4Var);

    boolean hasFrameSetName();

    /* synthetic */ boolean hasOneof(g4 g4Var);

    @Override // com.google.protobuf.p8
    /* synthetic */ boolean isInitialized();
}
