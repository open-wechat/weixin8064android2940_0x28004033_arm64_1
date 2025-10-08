package com.tencent.mm.plugin.appbrand.v8_snapshot;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.eclipsesource.mmv8.snapshot.CreateSnapshotResult;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/v8_snapshot/AndroidWxaCommLibV8SnapshotService$Companion$doCreateSnapshot$1$1", "Landroid/os/ResultReceiver;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AndroidWxaCommLibV8SnapshotService$Companion$doCreateSnapshot$1$1 extends ResultReceiver {
    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i16, Bundle bundle) {
        AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotFailureResult androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotFailureResult;
        AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotSuccessResult androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotSuccessResult;
        StringBuilder sb6 = new StringBuilder("onReceiveResult, resultCode: ");
        sb6.append(i16);
        sb6.append(", resultData exists: ");
        sb6.append(bundle != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AndroidWxaCommLibV8SnapshotService", sb6.toString(), null);
        k2.f85501a.getClass();
        if (k2.f85503c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AndroidWxaCommLibV8SnapshotService", "onReceiveResult, resultData: " + bundle, null);
        }
        if (i16 != 0 || bundle == null) {
            ((rd5.t0) rd5.t0.f344539d).p(new d(null));
            return;
        }
        bundle.setClassLoader(AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotResult.class.getClassLoader());
        AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotResult androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotResult = (AndroidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotResult) bundle.getParcelable("result");
        if (androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotResult == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AndroidWxaCommLibV8SnapshotService", "onReceiveResult, ipcResult is null", null);
            ((rd5.t0) rd5.t0.f344539d).p(new e(null));
            return;
        }
        boolean z16 = androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotResult.f85405d;
        CreateSnapshotResult failure = (!z16 || (androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotSuccessResult = androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotResult.f85406e) == null) ? (z16 || (androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotFailureResult = androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotResult.f85407f) == null) ? null : new CreateSnapshotResult.Failure(androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotFailureResult.f85403d, androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotFailureResult.f85404e) : new CreateSnapshotResult.Success(androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotSuccessResult.f85408d, androidWxaCommLibV8SnapshotService$Companion$IPCCreateSnapshotSuccessResult.f85409e);
        if (failure != null) {
            ((rd5.t0) rd5.t0.f344539d).p(new g(null, failure));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AndroidWxaCommLibV8SnapshotService", "onReceiveResult, result is null", null);
            ((rd5.t0) rd5.t0.f344539d).p(new f(null));
        }
    }
}
