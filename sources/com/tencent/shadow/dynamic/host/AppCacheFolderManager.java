package com.tencent.shadow.dynamic.host;

import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.File;

/* loaded from: classes6.dex */
public class AppCacheFolderManager {
    public static File getAppDir(File file, String str) {
        return new File(file, str);
    }

    public static File getLibCopiedFile(File file, String str) {
        return new File(file, str + "_copied");
    }

    public static File getLibRootDir(File file) {
        return new File(file, ShareConstants.SO_PATH);
    }
}
