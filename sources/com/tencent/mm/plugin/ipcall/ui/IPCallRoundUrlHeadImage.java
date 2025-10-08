package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;

/* loaded from: classes7.dex */
public class IPCallRoundUrlHeadImage extends CdnImageView {
    public IPCallRoundUrlHeadImage(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.pluginsdk.ui.applet.CdnImageView
    public void setImageBitmapCompleted(Bitmap bitmap) {
        if (bitmap != null) {
            setImageBitmap(com.tencent.mm.sdk.platformtools.x.o0(bitmap, false, bitmap.getWidth() * 0.5f));
        }
    }

    public IPCallRoundUrlHeadImage(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
