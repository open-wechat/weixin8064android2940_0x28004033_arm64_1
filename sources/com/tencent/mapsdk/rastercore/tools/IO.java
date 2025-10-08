package com.tencent.mapsdk.rastercore.tools;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes6.dex */
public class IO {
    public static final void safeClose(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
