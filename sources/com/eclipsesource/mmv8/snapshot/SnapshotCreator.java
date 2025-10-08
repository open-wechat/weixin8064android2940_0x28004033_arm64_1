package com.eclipsesource.mmv8.snapshot;

import com.eclipsesource.mmv8.V8;
import com.eclipsesource.mmv8.snapshot.CreateSnapshotResult;

/* loaded from: classes8.dex */
public class SnapshotCreator {
    private static final String SNAPSHOT_FLAGS = "--turbo-instruction-scheduling";
    private static final String SNAPSHOT_PROFILE_FLAGS = "--profile-deserialization";

    static {
        V8.setFlags(V8.getFlags() + " --turbo-instruction-scheduling --profile-deserialization");
    }

    private SnapshotCreator() {
    }

    public static CreateSnapshotResult create(CreateSnapshotParams createSnapshotParams) {
        return create(null, createSnapshotParams);
    }

    public static CreateSnapshotResult create(String str, CreateSnapshotParams createSnapshotParams) {
        if (createSnapshotParams == null) {
            return new CreateSnapshotResult.Failure(-101, CreateSnapshotResult.Failure.ERR_MSG_ILLEGAL_PARAMS);
        }
        if (!V8.requireSoLoaded(str)) {
            return new CreateSnapshotResult.Failure(-102, CreateSnapshotResult.Failure.ERR_MSG_LOAD_SO_FAILURE);
        }
        CreateSnapshotResult createSnapshotResult_createSnapshot = V8._createSnapshot(createSnapshotParams);
        return createSnapshotResult_createSnapshot == null ? new CreateSnapshotResult.Failure(-103, CreateSnapshotResult.Failure.ERR_MSG_JNI_SERIALIZE_DESERIALIZE_FAILURE) : createSnapshotResult_createSnapshot;
    }
}
