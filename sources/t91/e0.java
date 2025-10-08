package t91;

import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.magicbrush_frame.mb_host.MBFramePkgManagementFsIPCInitArgs;
import com.tencent.mm.plugin.magicbrush.w6;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class e0 implements w6 {

    /* renamed from: a, reason: collision with root package name */
    public static final e0 f362642a = new e0();

    public final j23.t b(String instanceName, Parcelable parcelable) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.e(parcelable, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.magicbrush_frame.mb_host.MBFramePkgManagementFsIPCInitArgs");
        MBFramePkgManagementFsIPCInitArgs mBFramePkgManagementFsIPCInitArgs = (MBFramePkgManagementFsIPCInitArgs) parcelable;
        l0 l0Var = new l0(instanceName);
        ICommLibReader wxaCommLib = mBFramePkgManagementFsIPCInitArgs.f80814f;
        kotlin.jvm.internal.o.g(wxaCommLib, "wxaCommLib");
        StringBuilder sb6 = new StringBuilder("registerFileSystem fsPath:");
        String str = mBFramePkgManagementFsIPCInitArgs.f80813e;
        sb6.append(str == null ? "" : str);
        sb6.append(", lib:");
        sb6.append(wxaCommLib.Z0());
        m2.j(l0Var.f362659e, sb6.toString(), null);
        t1 t1Var = new j0(str).f362655b;
        kotlin.jvm.internal.o.f(t1Var, "provide(...)");
        l0Var.f362661g = t1Var;
        l0Var.f362660f = wxaCommLib;
        return l0Var;
    }
}
