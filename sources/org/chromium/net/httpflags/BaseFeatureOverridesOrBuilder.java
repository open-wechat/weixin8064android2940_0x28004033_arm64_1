package org.chromium.net.httpflags;

import com.google.protobuf.o8;
import com.google.protobuf.p8;
import java.util.Map;
import org.chromium.net.httpflags.BaseFeatureOverrides;

/* loaded from: classes14.dex */
public interface BaseFeatureOverridesOrBuilder extends p8 {
    boolean containsFeatureStates(String str);

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    /* synthetic */ o8 getDefaultInstanceForType();

    @Deprecated
    Map<String, BaseFeatureOverrides.FeatureState> getFeatureStates();

    int getFeatureStatesCount();

    Map<String, BaseFeatureOverrides.FeatureState> getFeatureStatesMap();

    BaseFeatureOverrides.FeatureState getFeatureStatesOrDefault(String str, BaseFeatureOverrides.FeatureState featureState);

    BaseFeatureOverrides.FeatureState getFeatureStatesOrThrow(String str);

    @Override // com.google.protobuf.p8
    /* synthetic */ boolean isInitialized();
}
