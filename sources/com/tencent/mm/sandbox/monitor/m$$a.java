package com.tencent.mm.sandbox.monitor;

import java.io.File;
import java.io.FilenameFilter;

/* loaded from: classes11.dex */
public final /* synthetic */ class m$$a implements FilenameFilter {
    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str.endsWith(".crashlog") || str.endsWith(".preventcrashlog");
    }
}
