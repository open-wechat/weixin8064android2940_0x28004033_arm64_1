package com.tencent.mm.feature.performance;

import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.tinker.loader.shareutil.ShareConstants;

/* loaded from: classes11.dex */
public class e2 extends mh.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f63613a;

    public e2(d2 d2Var) {
        this.f63613a = d2Var;
    }

    @Override // mh.a, mh.b
    public boolean a(String str, String str2) {
        if (this.f63613a.f63607m.f63591e || AppUIForegroundOwner.INSTANCE.isForeground()) {
            return false;
        }
        if (this.f63613a.f63601d && str.contains("/files/mmkv/")) {
            return true;
        }
        if (str2.contains("w")) {
            return false;
        }
        if (this.f63613a.f63602e && str2.contains("x") && str.endsWith(".so")) {
            return true;
        }
        if (this.f63613a.f63603f && str2.contains("x") && str.endsWith(ShareConstants.ODEX_SUFFIX)) {
            return true;
        }
        if (this.f63613a.f63604g && str.endsWith("base.apk") && !str.contains("xwalk")) {
            return true;
        }
        if (this.f63613a.f63605h && str.endsWith(ShareConstants.CLASS_N_APK_NAME)) {
            return true;
        }
        return this.f63613a.f63606i && str.contains("com.tencent.mm") && str.endsWith(".apk") && !str.contains("xwalk");
    }
}
