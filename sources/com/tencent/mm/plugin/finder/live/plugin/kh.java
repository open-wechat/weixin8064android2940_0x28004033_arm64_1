package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.ViewGroup;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class kh extends i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kh(ViewGroup emptyFrameLayout, aj0.c statusMonitor) {
        super(emptyFrameLayout, statusMonitor, null);
        kotlin.jvm.internal.o.g(emptyFrameLayout, "emptyFrameLayout");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void B(Bundle bundle, Object obj, long j16) {
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        String str = string != null ? string : "";
        switch (str.hashCode()) {
            case -1394759506:
                if (str.equals("PORTRAIT_ACTION_DISPATCH_JUMP")) {
                    jh jhVar = new jh(obj, this);
                    Pattern pattern = ah0.v.f3296a;
                    com.tencent.mm.sdk.platformtools.x3.i(jhVar, j16);
                    break;
                }
                break;
            case 287584941:
                if (str.equals("PORTRAIT_ACTION_CART_CLICKED")) {
                    ih ihVar = new ih(this);
                    Pattern pattern2 = ah0.v.f3296a;
                    com.tencent.mm.sdk.platformtools.x3.i(ihVar, j16);
                    break;
                }
                break;
            case 480324394:
                if (str.equals("PORTRAIT_ACTION_HALF_SCREEN_MINIPRO") && W0(a80.class) == null) {
                    hh hhVar = new hh(this, obj, j16);
                    Pattern pattern3 = ah0.v.f3296a;
                    com.tencent.mm.sdk.platformtools.x3.i(hhVar, j16);
                    break;
                }
                break;
            case 639452494:
                if (str.equals("PORTRAIT_ACTION_FULL_SCREEN_MINIPRO") && W0(a80.class) == null) {
                    gh ghVar = new gh(this, obj, j16);
                    Pattern pattern4 = ah0.v.f3296a;
                    com.tencent.mm.sdk.platformtools.x3.i(ghVar, j16);
                    break;
                }
                break;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }
}
