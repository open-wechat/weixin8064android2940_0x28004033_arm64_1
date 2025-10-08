package com.tencent.mm.minigame;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.shadow.core.common.IWVAPermissionDelegate;
import com.tencent.shadow.core.common.IWVAPermissionListener;

/* loaded from: classes8.dex */
public final class o0 implements IWVAPermissionDelegate {

    /* renamed from: a, reason: collision with root package name */
    public static final o0 f65059a = new o0();

    /* renamed from: b, reason: collision with root package name */
    public static volatile k6 f65060b;

    public final Context a() {
        k6 k6Var = f65060b;
        Activity activityU = k6Var != null ? k6Var.U() : null;
        if (activityU != null) {
            return activityU;
        }
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return context;
    }

    @Override // com.tencent.shadow.core.common.IWVAPermissionDelegate
    public int checkPermission(String str, int i16, int i17) {
        if (str == null || str.length() == 0) {
            return -1;
        }
        return a().checkPermission(str, i16, i17);
    }

    @Override // com.tencent.shadow.core.common.IWVAPermissionDelegate
    public int checkSelfPermission(String str) {
        if (str == null || str.length() == 0) {
            return -1;
        }
        return a().checkSelfPermission(str);
    }

    @Override // com.tencent.shadow.core.common.IWVAPermissionDelegate
    public void requestPermissions(String[] strArr, int i16, IWVAPermissionListener iWVAPermissionListener) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context contextA = a();
        n0 n0Var = new n0(iWVAPermissionListener);
        if (strArr == null) {
            strArr = new String[0];
        }
        ((g70.f) jVar).getClass();
        pp4.u.j(contextA, i16, n0Var, strArr, null, null);
    }
}
