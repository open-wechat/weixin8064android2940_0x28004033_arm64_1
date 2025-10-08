package com.tencent.mm.mm7zip.impl;

import com.tencent.mm.mm7zip.IInStream;
import com.tencent.mm.mm7zip.PropID;

/* loaded from: classes11.dex */
public interface IArchiveOpenVolumeCallback {
    Object getProperty(PropID propID);

    IInStream getStream(String str);
}
