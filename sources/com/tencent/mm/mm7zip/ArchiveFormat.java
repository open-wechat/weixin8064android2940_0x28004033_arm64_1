package com.tencent.mm.mm7zip;

import com.tencent.mm.mm7zip.impl.OutArchive7zImpl;
import com.tencent.mm.mm7zip.impl.OutArchiveImpl;
import com.tencent.mm.mm7zip.impl.OutArchiveZipImpl;

/* loaded from: classes11.dex */
public enum ArchiveFormat {
    ZIP("Zip", OutArchiveZipImpl.class, true),
    SEVEN_ZIP("7z", OutArchive7zImpl.class, true);

    private int codecIndex;
    private String methodName;
    Class<? extends OutArchiveImpl<?>> outArchiveImplementation;
    private boolean supportMultipleFiles;

    ArchiveFormat(String str, boolean z16) {
        this(str, null, z16);
    }

    public static ArchiveFormat findOutArchiveImplementationToInterface(Class<? extends IOutCreateArchive<?>> cls) throws SevenZipException {
        for (ArchiveFormat archiveFormat : values()) {
            Class<? extends OutArchiveImpl<?>> outArchiveImplementation = archiveFormat.getOutArchiveImplementation();
            if (outArchiveImplementation != null && cls.isAssignableFrom(outArchiveImplementation)) {
                return archiveFormat;
            }
        }
        throw new SevenZipException("Can't determine corresponding archive format to the interface IOutArchive.");
    }

    public String getMethodName() {
        return this.methodName;
    }

    public Class<? extends OutArchiveImpl<?>> getOutArchiveImplementation() {
        return this.outArchiveImplementation;
    }

    public boolean isOutArchiveSupported() {
        return this.outArchiveImplementation != null;
    }

    public boolean supportMultipleFiles() {
        return this.supportMultipleFiles;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.methodName;
    }

    ArchiveFormat(String str, Class cls, boolean z16) {
        this.codecIndex = -2;
        this.methodName = str;
        this.outArchiveImplementation = cls;
        this.supportMultipleFiles = z16;
    }
}
