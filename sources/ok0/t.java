package ok0;

import android.app.Activity;
import android.graphics.Rect;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import pk0.c0;
import pk0.n0;
import pk0.y;

/* loaded from: classes8.dex */
public interface t extends bv4.m {
    static /* synthetic */ void Fb(t tVar, qk0.c cVar, qk0.d dVar, ViewGroup viewGroup, String str, String str2, int i16, di5.l lVar, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bindFrameSetView");
        }
        ((uk0.m) tVar).da(cVar, (i17 & 2) != 0 ? null : dVar, viewGroup, str, str2, (i17 & 32) != 0 ? 0 : i16, (i17 & 64) != 0 ? null : lVar);
    }

    static /* synthetic */ qk0.c Q5(t tVar, di5.a aVar, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: aquireBiz");
        }
        if ((i16 & 2) != 0) {
            str = "";
        }
        return ((uk0.m) tVar).aa(aVar, str);
    }

    static void Rg(t tVar, qk0.c handle, Activity activity, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: active");
        }
        if ((i16 & 2) != 0) {
            activity = null;
        }
        uk0.m mVar = (uk0.m) tVar;
        mVar.getClass();
        kotlin.jvm.internal.o.g(handle, "handle");
        m2.j("MicroMsg.MagicCardStarterFeatureService", "active", null);
        Runnable runnable = (Runnable) ((LinkedHashMap) mVar.f373561g).get(handle);
        if (runnable != null) {
            mVar.f373560f.removeCallbacks(runnable);
        }
        c0 c0VarMa = mVar.ma(handle, null);
        if (c0VarMa != null) {
            c0VarMa.j0(activity);
        }
    }

    static void b3(t tVar, qk0.c handle, qk0.d dVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeAllFrameSetView");
        }
        if ((i16 & 2) != 0) {
            dVar = null;
        }
        uk0.m mVar = (uk0.m) tVar;
        mVar.getClass();
        kotlin.jvm.internal.o.g(handle, "handle");
        c0 c0VarMa = mVar.ma(handle, null);
        if (c0VarMa != null) {
            if (dVar == null) {
                dVar = c0VarMa.f327862x.f337748b;
            }
            String str = c0VarMa.f327863y;
            if (dVar == null) {
                m2.e(str, "removeAllFrameSetView rootConfig nil", null);
                return;
            }
            m2.j(str, "removeAllFrameSetView rootPath:" + dVar.f337756a, null);
            zs4.b.g(new pk0.v(c0VarMa, dVar.a()));
        }
    }

    static void l6(t tVar, qk0.c handle, qk0.d dVar, String frameSetName, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeFrameSetView");
        }
        if ((i16 & 2) != 0) {
            dVar = null;
        }
        uk0.m mVar = (uk0.m) tVar;
        mVar.getClass();
        kotlin.jvm.internal.o.g(handle, "handle");
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        c0 c0VarMa = mVar.ma(handle, null);
        if (c0VarMa != null) {
            if (dVar == null) {
                dVar = c0VarMa.f327862x.f337748b;
            }
            String str = c0VarMa.f327863y;
            if (dVar == null || c0VarMa.B.get(dVar.a()) == null) {
                m2.e(str, "removeFrameSetView rootConfig nil or frameSetRoot null", null);
                return;
            }
            StringBuilder sb6 = new StringBuilder("removeFrameSetView rootPath:");
            String str2 = dVar.f337756a;
            sb6.append(str2);
            sb6.append(" frameSetName:");
            sb6.append(frameSetName);
            m2.j(str, sb6.toString(), null);
            zs4.b.g(new y(c0VarMa, dVar, bl0.b.a(c0VarMa, str2, frameSetName)));
        }
    }

    static void n7(t tVar, qk0.c handle, qk0.d dVar, String frameSetName, String frameSetData, Rect containerRect, n0 preloadStrategy, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: preload");
        }
        qk0.d dVar2 = (i16 & 2) != 0 ? null : dVar;
        uk0.m mVar = (uk0.m) tVar;
        mVar.getClass();
        kotlin.jvm.internal.o.g(handle, "handle");
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        kotlin.jvm.internal.o.g(frameSetData, "frameSetData");
        kotlin.jvm.internal.o.g(containerRect, "containerRect");
        kotlin.jvm.internal.o.g(preloadStrategy, "preloadStrategy");
        c0 c0VarMa = mVar.ma(handle, null);
        if (c0VarMa != null) {
            c0VarMa.m0(dVar2, frameSetName, frameSetData, containerRect, preloadStrategy);
        }
    }
}
