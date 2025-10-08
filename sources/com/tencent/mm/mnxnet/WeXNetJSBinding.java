package com.tencent.mm.mnxnet;

import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.service.j;
import com.tencent.mm.wexnet.WeXNet;
import com.tencent.mm.wexnet.v;
import h11.k;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mt0.a;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016\u00a2\u0006\u0004\b\u001e\u0010\u001fJ\u0006\u0010\u0003\u001a\u00020\u0002J)\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0086 J\t\u0010\n\u001a\u00020\u0004H\u0086 J\u0011\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0086 J\u001e\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004J\b\u0010\u000e\u001a\u00020\rH\u0007J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\rH\u0007J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0007J\b\u0010\u0014\u001a\u00020\u0011H\u0007J\b\u0010\u0015\u001a\u00020\u0011H\u0007J\b\u0010\u0017\u001a\u00020\u0016H\u0007J\b\u0010\u0018\u001a\u00020\u0011H\u0007J\b\u0010\u0019\u001a\u00020\u0011H\u0007R\u0016\u0010\u001a\u001a\u00020\r8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u001c\u0010\u001d\u00a8\u0006 "}, d2 = {"Lcom/tencent/mm/mnxnet/WeXNetJSBinding;", "", "Loh5/f0;", "destroy", "", "runtime", "jsEngine", "jsContext", "uvLoop", "nativeBindTo", "nativeCreate", "nativeDestroy", "bindTo", "Lmt0/a;", "getWeXNetCallback", "weXNetCallback", "setWeXNetCallback", "", ConstantsKinda.INTENT_LITEAPP_PATH, "getLocalFilePath", "getWAAppInfo_appId", "getWAAppInfo_path", "", "getWAAppInfo_isGame", "getWAModelCache_path", "getWANpuLibs_path", "mWeXNetCallback", "Lmt0/a;", "mRuntime", "J", "<init>", "()V", "mnxnet_universalRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class WeXNetJSBinding {
    private long mRuntime = nativeCreate();
    private a mWeXNetCallback;

    public static final /* synthetic */ a access$getMWeXNetCallback$p(WeXNetJSBinding weXNetJSBinding) {
        a aVar = weXNetJSBinding.mWeXNetCallback;
        if (aVar != null) {
            return aVar;
        }
        o.o("mWeXNetCallback");
        throw null;
    }

    public final void bindTo(long j16, long j17, long j18) {
        long j19 = this.mRuntime;
        if (j19 != 0) {
            nativeBindTo(j19, j16, j17, j18);
        }
    }

    public final void destroy() {
        long j16 = this.mRuntime;
        if (j16 != 0) {
            nativeDestroy(j16);
            this.mRuntime = 0L;
        }
    }

    public final String getLocalFilePath(String path) {
        c0 c0Var;
        String strO;
        o.h(path, "path");
        return (this.mWeXNetCallback == null || (c0Var = (c0) ((com.tencent.mm.plugin.appbrand.service.o) getWeXNetCallback()).f83553a.F()) == null || c0Var.getFileSystem() == null || c0Var.getFileSystem().getAbsoluteFile(path) == null || (strO = c0Var.getFileSystem().getAbsoluteFile(path).o()) == null) ? "" : strO;
    }

    public final String getWAAppInfo_appId() {
        a aVar = this.mWeXNetCallback;
        return aVar != null ? ((com.tencent.mm.plugin.appbrand.service.o) aVar).f83553a.M() : "";
    }

    public final boolean getWAAppInfo_isGame() {
        a aVar = this.mWeXNetCallback;
        if (aVar == null) {
            return false;
        }
        if (aVar != null) {
            aVar.getClass();
            return false;
        }
        o.o("mWeXNetCallback");
        throw null;
    }

    public final String getWAAppInfo_path() {
        a aVar = this.mWeXNetCallback;
        if (aVar == null) {
            return "";
        }
        if (aVar != null) {
            j jVar = ((com.tencent.mm.plugin.appbrand.service.o) aVar).f83553a;
            return (jVar.Q() == null || jVar.Q().d0() == null) ? "" : jVar.Q().d0().getCurrentUrl();
        }
        o.o("mWeXNetCallback");
        throw null;
    }

    public final String getWAModelCache_path() {
        k kVar;
        if (this.mWeXNetCallback == null) {
            return "";
        }
        com.tencent.mm.plugin.appbrand.service.o oVar = (com.tencent.mm.plugin.appbrand.service.o) getWeXNetCallback();
        j jVar = oVar.f83553a;
        if ((jVar.Q() == null && jVar.Q().d0() == null) || (kVar = (k) n0.c(k.class)) == null) {
            return "";
        }
        String strDa = ((i11.a) kVar).da(oVar.f83553a.M());
        WeXNet.activateCacheFiles(strDa);
        return strDa;
    }

    public final String getWANpuLibs_path() {
        if (this.mWeXNetCallback == null) {
            return "";
        }
        j jVar = ((com.tencent.mm.plugin.appbrand.service.o) getWeXNetCallback()).f83553a;
        if (jVar.Q() == null && jVar.Q().d0() == null) {
            return "";
        }
        new com.tencent.mm.wexnet.a();
        return v.f201001a.c();
    }

    public final a getWeXNetCallback() {
        a aVar = this.mWeXNetCallback;
        if (aVar != null) {
            return aVar;
        }
        o.o("mWeXNetCallback");
        throw null;
    }

    public final native void nativeBindTo(long j16, long j17, long j18, long j19);

    public final native long nativeCreate();

    public final native void nativeDestroy(long j16);

    public final void setWeXNetCallback(a weXNetCallback) {
        o.h(weXNetCallback, "weXNetCallback");
        this.mWeXNetCallback = weXNetCallback;
    }
}
