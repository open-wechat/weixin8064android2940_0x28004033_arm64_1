package org.chromium.net.httpflags;

import com.google.protobuf.o8;
import com.google.protobuf.p8;
import java.util.Map;

/* loaded from: classes14.dex */
public interface FlagsOrBuilder extends p8 {
    boolean containsFlags(String str);

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    /* synthetic */ o8 getDefaultInstanceForType();

    @Deprecated
    Map<String, FlagValue> getFlags();

    int getFlagsCount();

    Map<String, FlagValue> getFlagsMap();

    FlagValue getFlagsOrDefault(String str, FlagValue flagValue);

    FlagValue getFlagsOrThrow(String str);

    @Override // com.google.protobuf.p8
    /* synthetic */ boolean isInitialized();
}
