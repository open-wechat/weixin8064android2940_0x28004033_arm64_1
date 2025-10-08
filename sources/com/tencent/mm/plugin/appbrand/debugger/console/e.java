package com.tencent.mm.plugin.appbrand.debugger.console;

import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import s65.a1;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "kotlin.jvm.PlatformType", "bundle", "Landroid/os/Bundle;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
final class e<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final e f73237a = new e();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.setClassLoader(ConsoleDebugLogImpl$LogInfo.class.getClassLoader());
        Parcelable[] parcelableArray = bundle.getParcelableArray("BatchLogInfo");
        IPCVoid iPCVoid = IPCVoid.f64407d;
        if (parcelableArray == null) {
            m2.j("MicroMsg.AppBrand.ConsoleDebugLogImpl", "flushLogBuffer, uncheckedBatchLogInfo is null", null);
        } else {
            a1.f(new d(parcelableArray));
        }
        return iPCVoid;
    }
}
