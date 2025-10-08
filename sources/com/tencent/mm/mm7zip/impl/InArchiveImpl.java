package com.tencent.mm.mm7zip.impl;

import com.tencent.mm.mm7zip.ArchiveFormat;
import com.tencent.mm.mm7zip.ExtractAskMode;
import com.tencent.mm.mm7zip.ExtractOperationResult;
import com.tencent.mm.mm7zip.IArchiveExtractCallback;
import com.tencent.mm.mm7zip.ICryptoGetTextPassword;
import com.tencent.mm.mm7zip.IInArchive;
import com.tencent.mm.mm7zip.IOutItemAllFormats;
import com.tencent.mm.mm7zip.IOutItemBase;
import com.tencent.mm.mm7zip.IOutUpdateArchive;
import com.tencent.mm.mm7zip.IOutUpdateArchive7z;
import com.tencent.mm.mm7zip.IOutUpdateArchiveZip;
import com.tencent.mm.mm7zip.ISequentialOutStream;
import com.tencent.mm.mm7zip.NFileTimeType;
import com.tencent.mm.mm7zip.PropID;
import com.tencent.mm.mm7zip.PropertyInfo;
import com.tencent.mm.mm7zip.SevenZipException;
import com.tencent.mm.mm7zip.simple.ISimpleInArchive;
import com.tencent.mm.mm7zip.simple.impl.SimpleInArchiveImpl;

/* loaded from: classes11.dex */
public final class InArchiveImpl implements IInArchive {
    private ArchiveFormat archiveFormat;
    private boolean closed;
    private long jbindingSession;
    private int numberOfItems = -1;
    private OutArchiveImpl<?> outArchiveImpl;
    private long sevenZipArchiveInstance;
    private long sevenZipInStreamInstance;

    /* renamed from: com.tencent.mm.mm7zip.impl.InArchiveImpl$1 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tencent$mm$mm7zip$PropID;

        static {
            int[] iArr = new int[PropID.values().length];
            $SwitchMap$com$tencent$mm$mm7zip$PropID = iArr;
            try {
                iArr[PropID.SIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tencent$mm$mm7zip$PropID[PropID.PACKED_SIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tencent$mm$mm7zip$PropID[PropID.IS_FOLDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$tencent$mm$mm7zip$PropID[PropID.ENCRYPTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$tencent$mm$mm7zip$PropID[PropID.TIME_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static class ExtractSlowCallback implements IArchiveExtractCallback {
        private ExtractOperationResult extractOperationResult;
        ISequentialOutStream sequentialOutStreamParam;

        public ExtractSlowCallback(ISequentialOutStream iSequentialOutStream) {
            this.sequentialOutStreamParam = iSequentialOutStream;
        }

        public ExtractOperationResult getExtractOperationResult() {
            return this.extractOperationResult;
        }

        @Override // com.tencent.mm.mm7zip.IArchiveExtractCallback
        public ISequentialOutStream getStream(int i16, ExtractAskMode extractAskMode) {
            if (extractAskMode.equals(ExtractAskMode.EXTRACT)) {
                return this.sequentialOutStreamParam;
            }
            return null;
        }

        @Override // com.tencent.mm.mm7zip.IArchiveExtractCallback
        public void prepareOperation(ExtractAskMode extractAskMode) {
        }

        @Override // com.tencent.mm.mm7zip.IProgress
        public void setCompleted(long j16) {
        }

        @Override // com.tencent.mm.mm7zip.IArchiveExtractCallback
        public void setOperationResult(ExtractOperationResult extractOperationResult) {
            this.extractOperationResult = extractOperationResult;
        }

        @Override // com.tencent.mm.mm7zip.IProgress
        public void setTotal(long j16) {
        }
    }

    public static final class ExtractSlowCryptoCallback extends ExtractSlowCallback implements ICryptoGetTextPassword {
        private String password;

        public ExtractSlowCryptoCallback(ISequentialOutStream iSequentialOutStream, String str) {
            super(iSequentialOutStream);
            this.password = str;
        }

        @Override // com.tencent.mm.mm7zip.ICryptoGetTextPassword
        public String cryptoGetTextPassword() {
            return this.password;
        }
    }

    private void createConnectedOutArchive() throws IllegalAccessException, InstantiationException {
        if (!this.archiveFormat.isOutArchiveSupported()) {
            throw new IllegalStateException("Archive format '" + this.archiveFormat + "' doesn't support archive manipulations.");
        }
        try {
            OutArchiveImpl<?> outArchiveImplNewInstance = this.archiveFormat.getOutArchiveImplementation().newInstance();
            this.outArchiveImpl = outArchiveImplNewInstance;
            outArchiveImplNewInstance.setInArchive(this);
            this.outArchiveImpl.setArchiveFormat(this.archiveFormat);
            nativeConnectOutArchive(this.outArchiveImpl, this.archiveFormat);
        } catch (Exception unused) {
            throw new IllegalStateException("Internal error: Can't create new instance of the class " + this.archiveFormat.getOutArchiveImplementation() + " using default constructor.");
        }
    }

    private void ensureArchiveFormatForArchiveFormatSpecificUpdateAPI(ArchiveFormat archiveFormat) throws SevenZipException {
        if (getArchiveFormat() == archiveFormat) {
            return;
        }
        throw new SevenZipException("Archive format specific update API for " + archiveFormat.getMethodName() + "-archives can't work with the currently opened " + getArchiveFormat().getMethodName() + "-archive");
    }

    private <T extends IOutItemBase> IOutUpdateArchive<T> getConnectedOutArchiveIntern() throws IllegalAccessException, InstantiationException {
        if (this.outArchiveImpl == null) {
            createConnectedOutArchive();
        }
        return this.outArchiveImpl;
    }

    private native void nativeClose();

    private native void nativeConnectOutArchive(OutArchiveImpl<?> outArchiveImpl, ArchiveFormat archiveFormat);

    private native void nativeExtract(int[] iArr, boolean z16, IArchiveExtractCallback iArchiveExtractCallback);

    private native Object nativeGetArchiveProperty(int i16);

    private native PropertyInfo nativeGetArchivePropertyInfo(int i16);

    private native int nativeGetNumberOfArchiveProperties();

    private native int nativeGetNumberOfItems();

    private native int nativeGetNumberOfProperties();

    private native Object nativeGetProperty(int i16, int i17);

    private native PropertyInfo nativeGetPropertyInfo(int i16);

    private native String nativeGetStringArchiveProperty(int i16);

    private native String nativeGetStringProperty(int i16, int i17);

    private void setArchiveFormat(String str) {
        for (ArchiveFormat archiveFormat : ArchiveFormat.values()) {
            if (archiveFormat.getMethodName().equalsIgnoreCase(str)) {
                this.archiveFormat = archiveFormat;
                return;
            }
        }
    }

    @Override // com.tencent.mm.mm7zip.IInArchive, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        nativeClose();
    }

    public void ensureOpened() throws SevenZipException {
        if (this.closed) {
            throw new SevenZipException("InArchive closed");
        }
    }

    @Override // com.tencent.mm.mm7zip.IInArchive
    public void extract(int[] iArr, boolean z16, IArchiveExtractCallback iArchiveExtractCallback) throws SevenZipException {
        ensureOpened();
        nativeExtract(iArr, z16, iArchiveExtractCallback);
    }

    @Override // com.tencent.mm.mm7zip.IInArchive
    public ExtractOperationResult extractSlow(int i16, ISequentialOutStream iSequentialOutStream) throws SevenZipException {
        ensureOpened();
        ExtractSlowCallback extractSlowCallback = new ExtractSlowCallback(iSequentialOutStream);
        nativeExtract(new int[]{i16}, false, extractSlowCallback);
        return extractSlowCallback.getExtractOperationResult();
    }

    @Override // com.tencent.mm.mm7zip.IInArchive
    public ArchiveFormat getArchiveFormat() {
        return this.archiveFormat;
    }

    @Override // com.tencent.mm.mm7zip.IInArchive
    public Object getArchiveProperty(PropID propID) throws SevenZipException {
        ensureOpened();
        return nativeGetArchiveProperty(propID.getPropIDIndex());
    }

    @Override // com.tencent.mm.mm7zip.IInArchive
    public PropertyInfo getArchivePropertyInfo(int i16) throws SevenZipException {
        ensureOpened();
        return nativeGetArchivePropertyInfo(i16);
    }

    @Override // com.tencent.mm.mm7zip.IInArchive
    public IOutUpdateArchive<IOutItemAllFormats> getConnectedOutArchive() throws SevenZipException {
        ensureOpened();
        return getConnectedOutArchiveIntern();
    }

    @Override // com.tencent.mm.mm7zip.IInArchive
    public IOutUpdateArchive7z getConnectedOutArchive7z() throws SevenZipException {
        ensureOpened();
        ensureArchiveFormatForArchiveFormatSpecificUpdateAPI(ArchiveFormat.SEVEN_ZIP);
        return (IOutUpdateArchive7z) getConnectedOutArchiveIntern();
    }

    @Override // com.tencent.mm.mm7zip.IInArchive
    public IOutUpdateArchiveZip getConnectedOutArchiveZip() throws SevenZipException {
        ensureOpened();
        ensureArchiveFormatForArchiveFormatSpecificUpdateAPI(ArchiveFormat.ZIP);
        return (IOutUpdateArchiveZip) getConnectedOutArchiveIntern();
    }

    @Override // com.tencent.mm.mm7zip.IInArchive
    public int getNumberOfArchiveProperties() throws SevenZipException {
        ensureOpened();
        return nativeGetNumberOfArchiveProperties();
    }

    @Override // com.tencent.mm.mm7zip.IInArchive
    public int getNumberOfItems() throws SevenZipException {
        ensureOpened();
        if (this.numberOfItems == -1) {
            this.numberOfItems = nativeGetNumberOfItems();
        }
        return this.numberOfItems;
    }

    @Override // com.tencent.mm.mm7zip.IInArchive
    public int getNumberOfProperties() throws SevenZipException {
        ensureOpened();
        return nativeGetNumberOfProperties();
    }

    @Override // com.tencent.mm.mm7zip.IInArchive
    public Object getProperty(int i16, PropID propID) throws SevenZipException {
        ensureOpened();
        if (i16 >= 0 && i16 < getNumberOfItems()) {
            Object objNativeGetProperty = nativeGetProperty(i16, propID.getPropIDIndex());
            int i17 = AnonymousClass1.$SwitchMap$com$tencent$mm$mm7zip$PropID[propID.ordinal()];
            return (i17 == 1 || i17 == 2) ? objNativeGetProperty instanceof Integer ? Long.valueOf(((Integer) objNativeGetProperty).longValue()) : objNativeGetProperty : i17 != 3 ? i17 != 4 ? (i17 == 5 && objNativeGetProperty != null) ? NFileTimeType.values()[((Integer) objNativeGetProperty).intValue()] : objNativeGetProperty : objNativeGetProperty == null ? Boolean.FALSE : objNativeGetProperty : objNativeGetProperty == null ? Boolean.FALSE : objNativeGetProperty;
        }
        throw new SevenZipException("Index out of range. Index: " + i16 + ", NumberOfItems: " + getNumberOfItems());
    }

    @Override // com.tencent.mm.mm7zip.IInArchive
    public PropertyInfo getPropertyInfo(int i16) throws SevenZipException {
        ensureOpened();
        return nativeGetPropertyInfo(i16);
    }

    @Override // com.tencent.mm.mm7zip.IInArchive
    public ISimpleInArchive getSimpleInterface() {
        return new SimpleInArchiveImpl(this);
    }

    @Override // com.tencent.mm.mm7zip.IInArchive
    public String getStringArchiveProperty(PropID propID) throws SevenZipException {
        ensureOpened();
        return nativeGetStringArchiveProperty(propID.getPropIDIndex());
    }

    @Override // com.tencent.mm.mm7zip.IInArchive
    public String getStringProperty(int i16, PropID propID) throws SevenZipException {
        ensureOpened();
        if (i16 >= 0 && i16 < getNumberOfItems()) {
            return nativeGetStringProperty(i16, propID.getPropIDIndex());
        }
        throw new SevenZipException("Index out of range. Index: " + i16 + ", NumberOfItems: " + getNumberOfItems());
    }

    @Override // com.tencent.mm.mm7zip.IInArchive
    public ExtractOperationResult extractSlow(int i16, ISequentialOutStream iSequentialOutStream, String str) throws SevenZipException {
        ensureOpened();
        ExtractSlowCryptoCallback extractSlowCryptoCallback = new ExtractSlowCryptoCallback(iSequentialOutStream, str);
        nativeExtract(new int[]{i16}, false, extractSlowCryptoCallback);
        return extractSlowCryptoCallback.getExtractOperationResult();
    }
}
