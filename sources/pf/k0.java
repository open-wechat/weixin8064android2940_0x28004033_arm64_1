package pf;

import com.google.protobuf.b4;
import com.google.protobuf.g4;
import com.google.protobuf.k8;
import com.google.protobuf.o8;
import com.google.protobuf.r3;
import com.google.protobuf.r8;
import com.google.protobuf.wa;
import com.tencent.maas.analytics.MJAnalyticsS12$MJPublisherMetricsType;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public interface k0 extends r8 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.r8
    /* synthetic */ Map getAllFields();

    @Override // com.google.protobuf.r8
    /* synthetic */ k8 getDefaultInstanceForType();

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    /* synthetic */ o8 getDefaultInstanceForType();

    @Override // com.google.protobuf.r8
    /* synthetic */ r3 getDescriptorForType();

    f0 getDetails();

    g0 getDetailsOrBuilder();

    int getEnterScene();

    String getEntryType();

    com.google.protobuf.y getEntryTypeBytes();

    String getEventName();

    com.google.protobuf.y getEventNameBytes();

    @Override // com.google.protobuf.r8
    /* synthetic */ Object getField(b4 b4Var);

    /* synthetic */ String getInitializationErrorString();

    String getMaasVersion();

    com.google.protobuf.y getMaasVersionBytes();

    MJAnalyticsS12$MJPublisherMetricsType getMetricsType();

    /* synthetic */ b4 getOneofFieldDescriptor(g4 g4Var);

    String getPostId();

    com.google.protobuf.y getPostIdBytes();

    /* synthetic */ Object getRepeatedField(b4 b4Var, int i16);

    /* synthetic */ int getRepeatedFieldCount(b4 b4Var);

    String getSessionId();

    com.google.protobuf.y getSessionIdBytes();

    @Override // com.google.protobuf.r8
    /* synthetic */ wa getUnknownFields();

    boolean hasDetails();

    boolean hasEnterScene();

    boolean hasEntryType();

    boolean hasEventName();

    @Override // com.google.protobuf.r8
    /* synthetic */ boolean hasField(b4 b4Var);

    boolean hasMaasVersion();

    boolean hasMetricsType();

    /* synthetic */ boolean hasOneof(g4 g4Var);

    boolean hasPostId();

    boolean hasSessionId();

    @Override // com.google.protobuf.p8
    /* synthetic */ boolean isInitialized();
}
