package com.tencent.kinda.framework.widget.base;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.kinda.gen.KBarCodeView;
import com.tencent.mm.sdk.platformtools.m2;
import cr4.a;
import v80.w1;
import w80.b2;

/* loaded from: classes10.dex */
public class KindaBarCodeViewImpl extends BaseKindaCodeView implements KBarCodeView {
    @Override // com.tencent.kinda.framework.widget.base.BaseKindaCodeView
    public Bitmap getNewBitmap(String str) {
        if (TextUtils.isEmpty(str)) {
            m2.e(MMKView.TAG, "getBarcodeBitmap mBarcode == null", null);
            return null;
        }
        b2 b2Var = (b2) n0.c(b2.class);
        Context context = ((BaseKindaCodeView) this).mContext;
        ((w1) b2Var).getClass();
        return a.b(context, str, 5, 0, 0.0d);
    }
}
