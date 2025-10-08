package com.tencent.mm.app;

import java.io.File;
import java.io.FilenameFilter;

/* loaded from: classes6.dex */
public class i0 implements FilenameFilter {

    /* renamed from: a */
    public final /* synthetic */ String f50860a;

    public i0(l0 l0Var, String str) {
        this.f50860a = str;
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        String str2 = this.f50860a;
        if (!str.startsWith(str2)) {
            if (!str.startsWith("java_" + str2)) {
                if (!str.startsWith("NativeCrash_" + str2)) {
                    return false;
                }
            }
        }
        return true;
    }
}
