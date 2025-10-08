package com.tencent.mm.mm7zip.impl;

import com.tencent.mm.mm7zip.ArchiveFormat;
import com.tencent.mm.mm7zip.IInArchive;
import com.tencent.mm.mm7zip.IOutArchive;
import com.tencent.mm.mm7zip.IOutItem7z;
import com.tencent.mm.mm7zip.IOutItemBase;
import com.tencent.mm.mm7zip.IOutItemZip;
import com.tencent.mm.mm7zip.PropID;
import java.util.Date;

/* loaded from: classes11.dex */
public class OutItemFactory<T extends IOutItemBase> {
    private static final Long ZERO = 0L;
    private int index;
    private IOutArchive<?> outArchive;

    /* renamed from: com.tencent.mm.mm7zip.impl.OutItemFactory$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tencent$mm$mm7zip$ArchiveFormat;

        static {
            int[] iArr = new int[ArchiveFormat.values().length];
            $SwitchMap$com$tencent$mm$mm7zip$ArchiveFormat = iArr;
            try {
                iArr[ArchiveFormat.SEVEN_ZIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tencent$mm$mm7zip$ArchiveFormat[ArchiveFormat.ZIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public OutItemFactory(IOutArchive<?> iOutArchive, int i16) {
        this.outArchive = iOutArchive;
        this.index = i16;
    }

    private OutItem createOutItemIntern() {
        OutItem outItem = new OutItem(this.outArchive, this.index);
        fillDefaultValues(outItem);
        return outItem;
    }

    private void fillDefaultValues(OutItem outItem) {
        if (this.outArchive.getConnectedInArchive() != null) {
            outItem.setUpdateOldArchiveItemIndex(-1);
            Boolean bool = Boolean.TRUE;
            outItem.setUpdateIsNewData(bool);
            outItem.setUpdateIsNewProperties(bool);
        }
        outItem.setDataSize(ZERO);
        outItem.setPropertyLastModificationTime(new Date());
        int i16 = AnonymousClass1.$SwitchMap$com$tencent$mm$mm7zip$ArchiveFormat[outItem.getArchiveFormat().ordinal()];
        if (i16 == 1) {
            fillDefaultValues7z(outItem);
        } else {
            if (i16 == 2) {
                fillDefaultValuesZip(outItem);
                return;
            }
            throw new RuntimeException("No default values strategy for the archive format '" + outItem.getArchiveFormat() + "'");
        }
    }

    private void fillDefaultValues7z(IOutItem7z iOutItem7z) {
        Boolean bool = Boolean.FALSE;
        iOutItem7z.setPropertyIsAnti(bool);
        iOutItem7z.setPropertyIsDir(bool);
        iOutItem7z.setPropertyAttributes(0);
    }

    private void fillDefaultValuesZip(IOutItemZip iOutItemZip) {
        iOutItemZip.setPropertyIsDir(Boolean.FALSE);
        iOutItemZip.setPropertyAttributes(0);
    }

    public T createOutItem() {
        return createOutItemIntern();
    }

    public T createOutItemAndCloneProperties(int i16) {
        IInArchive connectedInArchive = this.outArchive.getConnectedInArchive();
        if (connectedInArchive == null) {
            throw new RuntimeException("Not an update operation");
        }
        OutItem outItemCreateOutItemIntern = createOutItemIntern();
        outItemCreateOutItemIntern.setUpdateOldArchiveItemIndex(Integer.valueOf(i16));
        outItemCreateOutItemIntern.setUpdateIsNewData(Boolean.FALSE);
        outItemCreateOutItemIntern.setUpdateIsNewProperties(Boolean.TRUE);
        outItemCreateOutItemIntern.setPropertyPath((String) connectedInArchive.getProperty(i16, PropID.PATH));
        outItemCreateOutItemIntern.setPropertyAttributes((Integer) connectedInArchive.getProperty(i16, PropID.ATTRIBUTES));
        outItemCreateOutItemIntern.setPropertyPosixAttributes((Integer) connectedInArchive.getProperty(i16, PropID.POSIX_ATTRIB));
        outItemCreateOutItemIntern.setPropertyUser((String) connectedInArchive.getProperty(i16, PropID.USER));
        outItemCreateOutItemIntern.setPropertyGroup((String) connectedInArchive.getProperty(i16, PropID.GROUP));
        outItemCreateOutItemIntern.setPropertyCreationTime((Date) connectedInArchive.getProperty(i16, PropID.CREATION_TIME));
        outItemCreateOutItemIntern.setPropertyLastModificationTime((Date) connectedInArchive.getProperty(i16, PropID.LAST_MODIFICATION_TIME));
        outItemCreateOutItemIntern.setPropertyLastAccessTime((Date) connectedInArchive.getProperty(i16, PropID.LAST_ACCESS_TIME));
        outItemCreateOutItemIntern.setPropertyIsAnti((Boolean) connectedInArchive.getProperty(i16, PropID.IS_ANTI));
        outItemCreateOutItemIntern.setPropertyIsDir((Boolean) connectedInArchive.getProperty(i16, PropID.IS_FOLDER));
        return outItemCreateOutItemIntern;
    }

    public T createOutItem(int i16) {
        if (this.outArchive.getConnectedInArchive() == null) {
            throw new RuntimeException("Not an update operation");
        }
        OutItem outItemCreateOutItemIntern = createOutItemIntern();
        outItemCreateOutItemIntern.setUpdateOldArchiveItemIndex(Integer.valueOf(i16));
        Boolean bool = Boolean.FALSE;
        outItemCreateOutItemIntern.setUpdateIsNewData(bool);
        outItemCreateOutItemIntern.setUpdateIsNewProperties(bool);
        return outItemCreateOutItemIntern;
    }
}
