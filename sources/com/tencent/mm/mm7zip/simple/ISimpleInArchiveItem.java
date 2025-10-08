package com.tencent.mm.mm7zip.simple;

import com.tencent.mm.mm7zip.ExtractOperationResult;
import com.tencent.mm.mm7zip.ISequentialOutStream;
import java.util.Date;

/* loaded from: classes11.dex */
public interface ISimpleInArchiveItem {
    ExtractOperationResult extractSlow(ISequentialOutStream iSequentialOutStream);

    ExtractOperationResult extractSlow(ISequentialOutStream iSequentialOutStream, String str);

    Integer getAttributes();

    Integer getCRC();

    String getComment();

    Date getCreationTime();

    String getGroup();

    String getHostOS();

    int getItemIndex();

    Date getLastAccessTime();

    Date getLastWriteTime();

    String getMethod();

    Long getPackedSize();

    String getPath();

    Integer getPosition();

    Long getSize();

    String getUser();

    Boolean isCommented();

    boolean isEncrypted();

    boolean isFolder();
}
