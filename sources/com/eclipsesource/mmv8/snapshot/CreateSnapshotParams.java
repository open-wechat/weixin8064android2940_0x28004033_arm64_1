package com.eclipsesource.mmv8.snapshot;

import com.eclipsesource.mmv8.snapshot.CreateSnapshotResult;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class CreateSnapshotParams {
    public final List<ContextBootstrapParams> contextBootstrapParamsList;
    public final SnapshotScriptInfo globalSnapshotGlueScriptInfo;
    public boolean injectConsole;
    public final boolean keepCompiledData;
    public final String snapshotDirPath;
    public final List<SnapshotScriptInfo> warmupScriptInfoList;

    public CreateSnapshotParams(boolean z16, SnapshotScriptInfo snapshotScriptInfo, List<ContextBootstrapParams> list, List<SnapshotScriptInfo> list2, boolean z17, String str) {
        if (list != null) {
            for (int i16 = 0; i16 < list.size(); i16++) {
                ContextBootstrapParams contextBootstrapParams = list.get(i16);
                if (contextBootstrapParams == null) {
                    throw new IllegalArgumentException("contextBootstrapParams is null");
                }
                if (contextBootstrapParams.setupNodeEnv && CreateSnapshotResult.Success.NODE_MAIN_CONTEXT_INDEX != i16) {
                    throw new IllegalArgumentException("only the first contextBootstrapParams support setupNodeEnv");
                }
            }
        }
        if (list2 != null) {
            Iterator<SnapshotScriptInfo> it = list2.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    throw new IllegalArgumentException("warmupScriptInfo is null");
                }
            }
        }
        if (Utils.isNullOrEmpty(str)) {
            throw new IllegalArgumentException("snapshotDirPath is illegal");
        }
        this.injectConsole = z16;
        this.globalSnapshotGlueScriptInfo = snapshotScriptInfo;
        this.contextBootstrapParamsList = list == null ? Collections.emptyList() : list;
        this.warmupScriptInfoList = list2 == null ? Collections.emptyList() : list2;
        this.keepCompiledData = z17;
        this.snapshotDirPath = str;
    }

    public String toString() {
        return "CreateSnapshotParams{injectConsole=" + this.injectConsole + ", globalSnapshotGlueScriptInfo=" + this.globalSnapshotGlueScriptInfo + ", contextBootstrapParamsList=" + Arrays.toString(this.contextBootstrapParamsList.toArray()) + ", warmupScriptInfoList=" + Arrays.toString(this.warmupScriptInfoList.toArray()) + ", keepCompiledData=" + this.keepCompiledData + ", snapshotDirPath='" + this.snapshotDirPath + "'}";
    }
}
