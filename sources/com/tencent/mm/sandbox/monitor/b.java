package com.tencent.mm.sandbox.monitor;

import java.io.File;
import java.io.FilenameFilter;

/* loaded from: classes11.dex */
public class b implements FilenameFilter {
    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return str.endsWith(".crashlog") || str.endsWith(".preventcrashlog");
    }
}
