package com.tencent.kinda.framework.widget.base;

import android.content.Context;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.kinda.gen.KToastDialog;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import tw4.u7;

/* loaded from: classes10.dex */
public class MMToastDialog implements KToastDialog {
    private static final String TAG = "MMToastDialog";

    @Override // com.tencent.kinda.gen.KToastDialog
    public void show(String str, String str2) {
        Context context = KindaContext.get();
        if (context == null) {
            m2.e(TAG, "MMToastDialog showImpl() KindaContext.get() return null!", null);
            return;
        }
        int drawableId = ResourcesUtils.getDrawableId(a3.f181960a, str2);
        int resId = ResourcesUtils.getResId(a3.f181960a, str2, ShareConstants.DEXMODE_RAW);
        if (resId != 0) {
            drawableId = resId;
        }
        u7.i(context, str, drawableId);
    }
}
