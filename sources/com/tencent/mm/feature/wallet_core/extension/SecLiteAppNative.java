package com.tencent.mm.feature.wallet_core.extension;

import com.tencent.midas.data.APMidasPluginInfo;
import kotlin.Metadata;
import mf4.a;
import rb0.p;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086 J\u001b\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086 J\u001a\u0010\n\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/feature/wallet_core/extension/SecLiteAppNative;", "", "", "sceneId", "", "eventName", "getResult", "Loh5/f0;", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "info", "r0os0", "<init>", "()V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class SecLiteAppNative {
    public static final SecLiteAppNative INSTANCE = new SecLiteAppNative();

    private SecLiteAppNative() {
    }

    public final native String getResult(int sceneId, String eventName);

    public final native void init(int i16, String str);

    public final void r0os0(String str, String str2) {
        new a(str, str2).j().K(p.f343904a);
    }
}
