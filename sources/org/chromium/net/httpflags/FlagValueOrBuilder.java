package org.chromium.net.httpflags;

import com.google.protobuf.o8;
import com.google.protobuf.p8;
import java.util.List;
import org.chromium.net.httpflags.FlagValue;

/* loaded from: classes14.dex */
public interface FlagValueOrBuilder extends p8 {
    FlagValue.ConstrainedValue getConstrainedValues(int i16);

    int getConstrainedValuesCount();

    List<FlagValue.ConstrainedValue> getConstrainedValuesList();

    @Override // com.google.protobuf.p8, com.google.protobuf.r8
    /* synthetic */ o8 getDefaultInstanceForType();

    @Override // com.google.protobuf.p8
    /* synthetic */ boolean isInitialized();
}
