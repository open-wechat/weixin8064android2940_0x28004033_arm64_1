package com.tencent.mm.wexnet;

import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0015\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\f\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0011J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\fH\u00c6\u0003J\u0015\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\fH\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0007H\u00c6\u0003J\u0085\u0001\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\f2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00d6\u0001J\t\u0010 \u001a\u00020\u0005H\u00d6\u0001R\u0012\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\f8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006!"}, d2 = {"Lcom/tencent/mm/wexnet/Options;", "", "numThreads", "", "cachePath", "", "allowQuantize", "", "allowGPU", "allowNPU", "precisionLevel", "typicalShape", "", "", "typicalDataFile", "useNpuOnly", "npuLibsPath", "(ILjava/lang/String;ZZZILjava/util/Map;Ljava/util/Map;ZLjava/lang/String;)V", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class Options {
    public boolean allowGPU;
    public boolean allowNPU;
    public boolean allowQuantize;
    public String cachePath;
    public String npuLibsPath;
    public int numThreads;
    public int precisionLevel;
    public Map<String, String> typicalDataFile;
    public Map<String, int[]> typicalShape;
    public boolean useNpuOnly;

    public Options(int i16, String cachePath, boolean z16, boolean z17, boolean z18, int i17, Map<String, int[]> typicalShape, Map<String, String> typicalDataFile, boolean z19, String npuLibsPath) {
        kotlin.jvm.internal.o.g(cachePath, "cachePath");
        kotlin.jvm.internal.o.g(typicalShape, "typicalShape");
        kotlin.jvm.internal.o.g(typicalDataFile, "typicalDataFile");
        kotlin.jvm.internal.o.g(npuLibsPath, "npuLibsPath");
        this.numThreads = i16;
        this.cachePath = cachePath;
        this.allowQuantize = z16;
        this.allowGPU = z17;
        this.allowNPU = z18;
        this.precisionLevel = i17;
        this.typicalShape = typicalShape;
        this.typicalDataFile = typicalDataFile;
        this.useNpuOnly = z19;
        this.npuLibsPath = npuLibsPath;
    }

    /* renamed from: component1, reason: from getter */
    public final int getNumThreads() {
        return this.numThreads;
    }

    /* renamed from: component10, reason: from getter */
    public final String getNpuLibsPath() {
        return this.npuLibsPath;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCachePath() {
        return this.cachePath;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getAllowQuantize() {
        return this.allowQuantize;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getAllowGPU() {
        return this.allowGPU;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getAllowNPU() {
        return this.allowNPU;
    }

    /* renamed from: component6, reason: from getter */
    public final int getPrecisionLevel() {
        return this.precisionLevel;
    }

    public final Map<String, int[]> component7() {
        return this.typicalShape;
    }

    public final Map<String, String> component8() {
        return this.typicalDataFile;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getUseNpuOnly() {
        return this.useNpuOnly;
    }

    public final Options copy(int numThreads, String cachePath, boolean allowQuantize, boolean allowGPU, boolean allowNPU, int precisionLevel, Map<String, int[]> typicalShape, Map<String, String> typicalDataFile, boolean useNpuOnly, String npuLibsPath) {
        kotlin.jvm.internal.o.g(cachePath, "cachePath");
        kotlin.jvm.internal.o.g(typicalShape, "typicalShape");
        kotlin.jvm.internal.o.g(typicalDataFile, "typicalDataFile");
        kotlin.jvm.internal.o.g(npuLibsPath, "npuLibsPath");
        return new Options(numThreads, cachePath, allowQuantize, allowGPU, allowNPU, precisionLevel, typicalShape, typicalDataFile, useNpuOnly, npuLibsPath);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Options)) {
            return false;
        }
        Options options = (Options) other;
        return this.numThreads == options.numThreads && kotlin.jvm.internal.o.b(this.cachePath, options.cachePath) && this.allowQuantize == options.allowQuantize && this.allowGPU == options.allowGPU && this.allowNPU == options.allowNPU && this.precisionLevel == options.precisionLevel && kotlin.jvm.internal.o.b(this.typicalShape, options.typicalShape) && kotlin.jvm.internal.o.b(this.typicalDataFile, options.typicalDataFile) && this.useNpuOnly == options.useNpuOnly && kotlin.jvm.internal.o.b(this.npuLibsPath, options.npuLibsPath);
    }

    public int hashCode() {
        return (((((((((((((((((Integer.hashCode(this.numThreads) * 31) + this.cachePath.hashCode()) * 31) + Boolean.hashCode(this.allowQuantize)) * 31) + Boolean.hashCode(this.allowGPU)) * 31) + Boolean.hashCode(this.allowNPU)) * 31) + Integer.hashCode(this.precisionLevel)) * 31) + this.typicalShape.hashCode()) * 31) + this.typicalDataFile.hashCode()) * 31) + Boolean.hashCode(this.useNpuOnly)) * 31) + this.npuLibsPath.hashCode();
    }

    public String toString() {
        return "Options(numThreads=" + this.numThreads + ", cachePath=" + this.cachePath + ", allowQuantize=" + this.allowQuantize + ", allowGPU=" + this.allowGPU + ", allowNPU=" + this.allowNPU + ", precisionLevel=" + this.precisionLevel + ", typicalShape=" + this.typicalShape + ", typicalDataFile=" + this.typicalDataFile + ", useNpuOnly=" + this.useNpuOnly + ", npuLibsPath=" + this.npuLibsPath + ')';
    }

    public /* synthetic */ Options(int i16, String str, boolean z16, boolean z17, boolean z18, int i17, Map map, Map map2, boolean z19, String str2, int i18, kotlin.jvm.internal.i iVar) {
        this((i18 & 1) != 0 ? 1 : i16, str, (i18 & 4) != 0 ? false : z16, (i18 & 8) != 0 ? false : z17, (i18 & 16) != 0 ? false : z18, (i18 & 32) != 0 ? 4 : i17, (i18 & 64) != 0 ? new HashMap() : map, (i18 & 128) != 0 ? new HashMap() : map2, (i18 & 256) != 0 ? false : z19, str2);
    }
}
