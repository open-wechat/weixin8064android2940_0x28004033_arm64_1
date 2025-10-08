package com.tencent.mm.plugin.performance.jectl;

import android.text.TextUtils;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public final /* synthetic */ class a$$a implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        String strT = a.f144194a.t("JV_KEY_LAST_JE_VERSION_STRING", "");
        if (TextUtils.isEmpty(strT)) {
            return "";
        }
        return "jemalloc:" + strT;
    }
}
