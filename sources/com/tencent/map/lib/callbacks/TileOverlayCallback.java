package com.tencent.map.lib.callbacks;

import android.graphics.Bitmap;

/* loaded from: classes11.dex */
public interface TileOverlayCallback {
    Bitmap onLoadTile(int i16, int i17, int i18, byte[] bArr);

    void onLoadTileFinish(int i16, int i17, int i18);

    void onWriteTile(int i16, int i17, int i18, String str, byte[] bArr);
}
