package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes6.dex */
public abstract class ao {
    public static final void a(Intent intent, Context context) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(context, "context");
        boolean z16 = (context instanceof LauncherUI) && Build.VERSION.SDK_INT >= 30;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemImgKtHelper", "fillIfStartWithFragmentMode() supportVas:" + z16, null);
        if (z16) {
            j45.t.e(intent, true);
            intent.putExtra(VASActivity.KEY_DISABLE_VAS_PAGE_ANIM, true);
        }
    }
}
