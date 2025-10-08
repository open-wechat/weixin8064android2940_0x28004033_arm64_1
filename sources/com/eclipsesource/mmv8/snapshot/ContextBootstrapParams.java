package com.eclipsesource.mmv8.snapshot;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class ContextBootstrapParams {
    public final SnapshotScriptInfo[] bootstrapScriptInfos;
    public final String name;
    public final boolean setupNodeEnv;
    public final SnapshotScriptInfo snapshotGlueScriptInfo;

    public static class Builder {
        private SnapshotScriptInfo mSnapshotGlueScriptInfo;
        private String mName = null;
        private final List<SnapshotScriptInfo> mBootstrapScriptInfos = new ArrayList();
        private boolean mSetupNodeEnv = false;

        public Builder appendBootstrapScriptInfo(SnapshotScriptInfo snapshotScriptInfo) {
            this.mBootstrapScriptInfos.add(snapshotScriptInfo);
            return this;
        }

        public ContextBootstrapParams build() {
            if (Utils.isNullOrEmpty(this.mName)) {
                throw new IllegalStateException("name is empty");
            }
            int size = this.mBootstrapScriptInfos.size();
            SnapshotScriptInfo[] snapshotScriptInfoArr = new SnapshotScriptInfo[size];
            for (int i16 = 0; i16 < size; i16++) {
                snapshotScriptInfoArr[i16] = this.mBootstrapScriptInfos.get(i16);
            }
            return new ContextBootstrapParams(this.mName, this.mSnapshotGlueScriptInfo, snapshotScriptInfoArr, this.mSetupNodeEnv);
        }

        public Builder name(String str) {
            if (Utils.isNullOrEmpty(str)) {
                throw new IllegalArgumentException("name is empty");
            }
            this.mName = str;
            return this;
        }

        public Builder setupNodeEnv(boolean z16) {
            this.mSetupNodeEnv = z16;
            return this;
        }

        public Builder snapshotGlueScriptInfo(SnapshotScriptInfo snapshotScriptInfo) {
            this.mSnapshotGlueScriptInfo = snapshotScriptInfo;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ContextBootstrapParams.class != obj.getClass()) {
            return false;
        }
        return this.name.equals(((ContextBootstrapParams) obj).name);
    }

    public int hashCode() {
        return Objects.hash(this.name);
    }

    public String toString() {
        return "ContextBootstrapParams{name='" + this.name + "', snapshotGlueScriptInfo=" + this.snapshotGlueScriptInfo + ", bootstrapScriptInfos=" + Arrays.toString(this.bootstrapScriptInfos) + ", setupNodeEnv=" + this.setupNodeEnv + '}';
    }

    private ContextBootstrapParams(String str, SnapshotScriptInfo snapshotScriptInfo, SnapshotScriptInfo[] snapshotScriptInfoArr, boolean z16) {
        this.name = str;
        this.snapshotGlueScriptInfo = snapshotScriptInfo;
        this.bootstrapScriptInfos = snapshotScriptInfoArr;
        this.setupNodeEnv = z16;
    }
}
