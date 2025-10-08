package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.plugin.fts.jni.FTSJNIUtils;
import java.util.Comparator;

/* loaded from: classes9.dex */
public class t implements Comparator {
    public t(u uVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return FTSJNIUtils.stringCompareUtfBinary((String) obj, (String) obj2);
    }
}
