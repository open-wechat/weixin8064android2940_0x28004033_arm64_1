package pk0;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.plugin.magicbrush.k5;
import com.tencent.mm.plugin.magicbrush.w3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.p0;
import ph5.q0;

/* loaded from: classes8.dex */
public final class c0 extends j implements wk0.j, i {
    public ok0.s A;
    public final ConcurrentHashMap B;
    public final ConcurrentHashMap C;
    public final tk0.v D;
    public final ConcurrentHashMap E;
    public final int F;
    public boolean G;
    public boolean H;
    public WeakReference I;

    /* renamed from: J */
    public int f327861J;
    public di5.a K;
    public boolean L;
    public boolean M;
    public final Collection N;
    public final l P;

    /* renamed from: x */
    public final qk0.a f327862x;

    /* renamed from: y */
    public final String f327863y;

    /* renamed from: z */
    public final String f327864z;

    public c0(qk0.a bizConfig) {
        kotlin.jvm.internal.o.g(bizConfig, "bizConfig");
        this.f327862x = bizConfig;
        StringBuilder sb6 = new StringBuilder("MicroMsg.MagicCardStarterBiz.");
        String str = bizConfig.f337747a;
        sb6.append(str);
        this.f327863y = sb6.toString();
        this.f327864z = "SclBizDefaultTouchListener";
        k0();
        this.B = new ConcurrentHashMap();
        this.C = new ConcurrentHashMap();
        this.D = new tk0.v(str);
        this.E = new ConcurrentHashMap();
        this.F = 8;
        this.N = ph5.n0.r0(ph5.n0.r0(ph5.b0.c(new sk0.g()), ((k5) ((w3) bv4.n0.c(w3.class))).ma(str)), bizConfig.f337749c);
        this.P = new l(this);
    }

    public static final List i0(c0 c0Var, qk0.d dVar, cl0.b bVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) c0Var.C.get(dVar.a());
        if (copyOnWriteArrayList == null) {
            return p0.f327427d;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            Collection collectionValues = ((HashMap) it.next()).values();
            kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
            ph5.h0.u(arrayList, collectionValues);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            if (((MagicSclViewContainer) next).getViewState() == bVar) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    @Override // l23.e
    public Activity B() {
        Activity activity;
        WeakReference weakReference = this.I;
        return (weakReference == null || (activity = (Activity) weakReference.get()) == null) ? a0() : activity;
    }

    @Override // l23.s
    public void D(JSONObject data, di5.l callback) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        ok0.s sVar = this.A;
        if (sVar != null) {
            sVar.q0(data, callback);
        }
    }

    @Override // l23.s
    public j23.i E(String containerTag) {
        kotlin.jvm.internal.o.g(containerTag, "containerTag");
        ok0.s sVar = this.A;
        if (sVar == null) {
            return null;
        }
        j23.i iVarG6 = sVar.G6(containerTag);
        return iVarG6 == null ? new bk0.l() : iVarG6;
    }

    @Override // pk0.j0
    public synchronized void I() {
        m2.j(this.f327863y, "destroy", null);
        if (this.f327897t && !this.L) {
            m2.j(this.f327863y, "isBizActive destroy return", null);
            return;
        }
        super.I();
        this.M = false;
        this.G = false;
        this.H = false;
        ok0.s sVar = this.A;
        if (sVar != null) {
            sVar.A5();
        }
        this.A = null;
        this.I = null;
        this.B.clear();
        for (Map.Entry entry : this.C.entrySet()) {
            kotlin.jvm.internal.o.d(entry);
            String str = (String) entry.getKey();
            kotlin.jvm.internal.o.d(str);
            zs4.b.g(new v(this, str));
        }
        this.C.clear();
        this.D.f365148b.clear();
        this.E.clear();
    }

    @Override // pk0.j0
    public String L() {
        return this.f327862x.f337747a;
    }

    @Override // pk0.j0, j23.q
    public void S7() {
        AppUIForegroundOwner appUIForegroundOwner = AppUIForegroundOwner.INSTANCE;
        boolean zIsForeground = appUIForegroundOwner.isForeground();
        String str = this.f327863y;
        m2.j(str, "onConnException foreground: " + zIsForeground, null);
        ok0.s sVar = this.A;
        if (sVar != null) {
            sVar.b6();
        }
        super.S7();
        if (!zIsForeground) {
            l lVar = this.P;
            appUIForegroundOwner.removeLifecycleCallback(lVar);
            appUIForegroundOwner.addLifecycleCallback(lVar);
        } else {
            m2.j(str, "connect exception", null);
            di5.a aVar = this.K;
            if (aVar != null) {
                ((p) aVar).invoke();
            }
        }
    }

    @Override // pk0.j0
    public void T(f0 root, nk0.x frameSet, String info) throws JSONException {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        kotlin.jvm.internal.o.g(info, "info");
        String strConcat = "onBind: info is ".concat(info);
        String str = this.f327863y;
        m2.j(str, strConcat, null);
        MagicSclViewContainer magicSclViewContainer = frameSet.f312505l;
        if (magicSclViewContainer == null) {
            m2.e(str, "sclView empty, addCustomView error", null);
        } else if (frameSet.f312509p == 0) {
            int iC = C(magicSclViewContainer);
            frameSet.f312509p = iC;
            m2.j(str, "viewId is assigned:" + iC, null);
        } else {
            m2.j(str, "viewId is already assigned:" + frameSet.f312509p, null);
        }
        super.T(root, frameSet, info);
    }

    @Override // pk0.j0, j23.q
    public void b() {
        super.b();
        m2.j(this.f327863y, "onMainScriptInjected", null);
    }

    @Override // pk0.j
    public void h0(String event, HashMap map, di5.q callback) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(callback, "callback");
        ok0.s sVar = this.f327862x.f337751e;
        if (sVar != null) {
            sVar.C3(event, map, callback);
        }
    }

    public synchronized void j0(Activity activity) {
        m2.j(this.f327863y, "activeBiz activity:" + activity, null);
        this.I = new WeakReference(activity);
        n0(false);
        e0(true);
        this.M = true;
    }

    public final void k0() {
        m2.j(this.f327863y, "initBiz", null);
        zs4.b.g(new n(this));
        this.K = new p(this);
    }

    public final void l0(qk0.d dVar, boolean z16) throws JSONException {
        String str = "innerCreateFrameSetRoot path:" + dVar.f337756a;
        String str2 = this.f327863y;
        m2.j(str2, str, null);
        ConcurrentHashMap concurrentHashMap = this.B;
        if (concurrentHashMap.get(dVar.a()) == null) {
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            concurrentHashMap.put(dVar.a(), Q(this, context, this.f327862x.f337747a, dVar.f337756a, dVar.f337757b, false, z16));
            if (dVar.f337758c != 0) {
                m2.j(str2, "innerCreateFrameSetRoot, create cache reporter", null);
                String rootConfigId = dVar.a();
                String frameSetRootId = dVar.a();
                tk0.v vVar = this.D;
                vVar.getClass();
                kotlin.jvm.internal.o.g(rootConfigId, "rootConfigId");
                kotlin.jvm.internal.o.g(frameSetRootId, "frameSetRootId");
                vVar.f365148b.put(rootConfigId, new tk0.u(frameSetRootId, 0L, 0L, 0L, 0.0d, null, 0L, 0L, 0L, 0L, TXLiveConstants.PUSH_EVT_ROOM_IN_FAILED, null));
            }
        }
    }

    public void m0(qk0.d dVar, String frameSetName, String frameSetData, Rect containerRect, n0 preloadStrategy) {
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        kotlin.jvm.internal.o.g(frameSetData, "frameSetData");
        kotlin.jvm.internal.o.g(containerRect, "containerRect");
        kotlin.jvm.internal.o.g(preloadStrategy, "preloadStrategy");
        qk0.a aVar = this.f327862x;
        if (dVar == null) {
            dVar = aVar.f337748b;
        }
        qk0.d dVar2 = dVar;
        String str = this.f327863y;
        if (dVar2 == null) {
            m2.e(str, "preload rootConfig nil", null);
            return;
        }
        m2.j(str, "preload rootPath:" + dVar2.f337756a + " frameSetName:" + frameSetName + " preloadStrategy:" + preloadStrategy, null);
        if (preloadStrategy.ordinal() != 3) {
            return;
        }
        if (((wk0.m) ((wk0.i) bv4.n0.c(wk0.i.class))).fa(aVar.f337747a)) {
            zs4.b.g(new u(this, frameSetName, frameSetData, containerRect, dVar2));
            return;
        }
        m2.j(str, "not support preload, bizName: " + aVar.f337747a, null);
    }

    public final void n0(boolean z16) {
        m2.j(this.f327863y, "startImpl mb: " + this.f327887g + ", isPreload: " + z16, null);
        zs4.b.g(new b0(this, z16));
    }

    @Override // pk0.j0, j23.q
    public void onDestroy(int i16) {
        super.onDestroy(i16);
        m2.j(this.f327863y, "onDestroy", null);
    }

    @Override // pk0.j0, j23.c0
    public void p(int i16, boolean z16) {
        String str;
        super.p(i16, z16);
        nk0.x xVarM = M(i16);
        if (xVarM != null) {
            bv4.m mVarC = bv4.n0.c(tk0.r.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            tk0.r rVar = (tk0.r) mVarC;
            String str2 = this.f327862x.f337747a;
            f0 f0Var = xVarM.f312496c;
            ((tk0.a0) rVar).da(str2, (f0Var == null || (str = f0Var.f327874c) == null) ? "" : str, xVarM.f312495b, tk0.a.f365086h, true, xVarM.f312494a, q0.f327432d);
            if (f0Var != null) {
                String query = (12 & 2) == 0 ? f0Var.f327875d : "";
                String rootConfigId = f0Var.f327874c;
                kotlin.jvm.internal.o.g(rootConfigId, "path");
                kotlin.jvm.internal.o.g(query, "query");
                if (!(query.length() == 0)) {
                    rootConfigId = rootConfigId + '-' + query;
                }
                tk0.v vVar = this.D;
                vVar.getClass();
                kotlin.jvm.internal.o.g(rootConfigId, "rootConfigId");
                String frameSetId = xVarM.f312495b;
                kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
                tk0.u uVar = (tk0.u) vVar.f365148b.get(rootConfigId);
                if (uVar != null) {
                    ConcurrentHashMap concurrentHashMap = uVar.f365142f;
                    Long l16 = (Long) concurrentHashMap.get(frameSetId);
                    if (l16 != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - l16.longValue();
                        uVar.f365141e += jCurrentTimeMillis;
                        concurrentHashMap.remove(frameSetId);
                        kotlin.jvm.internal.o.f(String.format("record frameSet render time: %d", Arrays.copyOf(new Object[]{Long.valueOf(jCurrentTimeMillis)}, 1)), "format(...)");
                    }
                }
            }
        }
    }
}
