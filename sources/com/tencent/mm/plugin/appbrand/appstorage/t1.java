package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.r6;
import java.io.InputStream;
import java.util.List;

/* loaded from: classes8.dex */
public interface t1 extends uc.b {
    boolean accept(String str);

    i1 access(String str);

    r6 allocTempFile(String str);

    boolean canRenameFile(String str);

    boolean canSaveToLocal(String str);

    i1 copyTo(String str, r6 r6Var, boolean z16);

    i1 createTempFileFrom(r6 r6Var, String str, boolean z16, zc1.e0 e0Var);

    r6 getAbsoluteFile(String str);

    r6 getAbsoluteFile(String str, boolean z16);

    r6 getPrivateAbsoluteFile(String str);

    List getSavedFileList();

    w1 getStorageSpaceStatistics();

    i1 getTempDirectory(zc1.e0 e0Var);

    void initialize();

    boolean isSavedFile(String str);

    i1 isdir(String str);

    i1 mkdir(String str, boolean z16);

    i1 readDir(String str, zc1.e0 e0Var);

    i1 readFile(String str, long j16, long j17, zc1.e0 e0Var);

    i1 readFile(String str, zc1.e0 e0Var);

    InputStream readStream(String str);

    i1 readZipEntry(String str, zc1.e0 e0Var, String str2, long j16, long j17);

    void release();

    boolean removeSavedFile(String str);

    r6 resolvePath(String str);

    i1 rmdir(String str, boolean z16);

    i1 saveFile(r6 r6Var, String str, zc1.e0 e0Var);

    i1 stat(String str, FileStructStat fileStructStat);

    i1 statDir(String str, List list);

    i1 unlink(String str);

    i1 unzip(String str, r6 r6Var);

    i1 writeFile(String str, InputStream inputStream, boolean z16);
}
