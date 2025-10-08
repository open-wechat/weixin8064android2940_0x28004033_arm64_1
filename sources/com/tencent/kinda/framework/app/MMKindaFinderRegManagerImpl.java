package com.tencent.kinda.framework.app;

import android.app.Activity;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.KindaFinderRegManager;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.framework.app.UIPageFragmentActivity;
import com.tencent.mm.plugin.wallet_core.utils.a1;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import pp2.f5;

/* loaded from: classes10.dex */
public class MMKindaFinderRegManagerImpl implements KindaFinderRegManager {
    private final String TAG = "MicorMsg.MMFinderRegManagerImpl";

    @Override // com.tencent.kinda.gen.KindaFinderRegManager
    public void startFinderFeeds(String str, String str2) {
        m2.j("MicorMsg.MMFinderRegManagerImpl", "startFinderProfile feedid\uff1a%s\uff0cnonceid\uff1a%s", str, str2);
        Activity topOrUIPageFragmentActivity = KindaContext.getTopOrUIPageFragmentActivity();
        if (!(topOrUIPageFragmentActivity instanceof UIPageFragmentActivity)) {
            m2.e("MicorMsg.MMFinderRegManagerImpl", "startFaceImpl failed due to incompatible context(%s)", topOrUIPageFragmentActivity.getClass().getName());
            return;
        }
        ((w6) ((f5) n0.c(f5.class))).vb(topOrUIPageFragmentActivity, str, str2, true, 16, a1.a(1));
    }

    @Override // com.tencent.kinda.gen.KindaFinderRegManager
    public void startFinderProfile(String str) {
        m2.j("MicorMsg.MMFinderRegManagerImpl", "startFinderProfile username\uff1a%s", str);
        Activity topOrUIPageFragmentActivity = KindaContext.getTopOrUIPageFragmentActivity();
        if (!(topOrUIPageFragmentActivity instanceof UIPageFragmentActivity) && !topOrUIPageFragmentActivity.getClass().getName().contains(WxaLiteAppInfo.KEY_LITE_APP)) {
            m2.e("MicorMsg.MMFinderRegManagerImpl", "startFaceImpl failed due to incompatible context(%s)", topOrUIPageFragmentActivity.getClass().getName());
            return;
        }
        ((w6) ((f5) n0.c(f5.class))).Hb(topOrUIPageFragmentActivity, str, 16, a1.a(1));
    }
}
