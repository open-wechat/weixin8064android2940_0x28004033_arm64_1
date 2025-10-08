package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.plugin.fts.jni.FTSJNIUtils;
import java.util.Comparator;

/* loaded from: classes9.dex */
public class r implements Comparator {
    public r(v0 v0Var) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return FTSJNIUtils.stringCompareUtfBinary((String) obj, (String) obj2);
    }
}
