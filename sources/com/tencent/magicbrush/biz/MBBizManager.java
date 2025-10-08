package com.tencent.magicbrush.biz;

import b43.g0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.e6;
import com.tencent.mm.plugin.magicbrush.t5;
import com.tencent.mm.sdk.platformtools.m2;
import gg.a;
import j23.v;
import j23.w;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l23.j0;
import m23.b;
import n23.m;
import n23.n;
import n23.t;
import o23.c;
import o23.d;
import org.json.JSONException;
import p23.a1;
import ph5.c0;
import ph5.q;
import q23.b1;
import q23.g1;
import q23.h0;
import q23.h1;
import rd5.t0;
import s23.g;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0082 J\u0011\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0082 J\u0019\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0082 J\u0019\u0010\f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0082 J!\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0082 J!\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0082 J+\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0082 J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0007J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\tH\u0007J\u0018\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0007J\u0018\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0007J\u0018\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0007J\u0018\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH\u0007J\u0018\u0010 \u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH\u0007\u00a8\u0006!"}, d2 = {"Lcom/tencent/magicbrush/biz/MBBizManager;", "", "", "jsEngine", "jsContext", "nativeCreate", "inst", "Loh5/f0;", "nativeDestroy", "", "bizName", "nativeNotifyBizConnected", "nativeNotifyBizDisconnected", "serviceName", "msg", "nativeOnReceiveMsgFromPublicService", "nativeOnReceiveMsgFromBiz", ConstantsKinda.INTENT_LITEAPP_PATH, "Ljava/nio/ByteBuffer;", "result", "nativeOnReadFileCallback", "onCreatePublicService", "onDestroyPublicService", "to", "onPostMsgToBiz", "onPostMsgToPublicService", "from", "readFileFromBiz", "alias", ProviderConstants.API_COLNAME_FEATURE_VERSION, "onRequirePlugin", "stack", "onJsException", "lib-magicbrush-nano_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes8.dex */
public final class MBBizManager {

    /* renamed from: a, reason: collision with root package name */
    public final a f30060a;

    /* renamed from: b, reason: collision with root package name */
    public final String f30061b;

    /* renamed from: c, reason: collision with root package name */
    public long f30062c;

    public MBBizManager(a delegate, String bizName) {
        o.g(delegate, "delegate");
        o.g(bizName, "bizName");
        this.f30060a = delegate;
        this.f30061b = bizName;
    }

    private final native long nativeCreate(long jsEngine, long jsContext);

    private final native void nativeDestroy(long j16);

    private final native void nativeNotifyBizConnected(long j16, String str);

    private final native void nativeNotifyBizDisconnected(long j16, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void nativeOnReadFileCallback(long j16, String str, String str2, ByteBuffer byteBuffer);

    private final native void nativeOnReceiveMsgFromBiz(long j16, String str, String str2);

    private final native void nativeOnReceiveMsgFromPublicService(long j16, String str, String str2);

    public final void b(long j16, long j17) {
        this.f30062c = nativeCreate(j16, j17);
    }

    public final void c() {
        long j16 = this.f30062c;
        if (j16 == 0) {
            return;
        }
        nativeDestroy(j16);
        this.f30062c = 0L;
    }

    public final void d(String bizName) {
        o.g(bizName, "bizName");
        long j16 = this.f30062c;
        if (j16 == 0) {
            throw new IllegalStateException("You forgot to call MBBizManager::bindTo");
        }
        nativeNotifyBizConnected(j16, bizName);
    }

    public final void e(String bizName) {
        o.g(bizName, "bizName");
        long j16 = this.f30062c;
        if (j16 == 0) {
            throw new IllegalStateException("You forgot to call MBBizManager::bindTo");
        }
        nativeNotifyBizDisconnected(j16, bizName);
    }

    public final String f(String serviceName, boolean z16) {
        m23.a aVarG;
        String str;
        o.g(serviceName, "serviceName");
        a aVar = this.f30060a;
        String from = this.f30061b;
        t tVar = (t) aVar;
        synchronized (tVar) {
            o.g(from, "from");
            d dVar = (d) tVar.f308372h.get(from);
            if (dVar == null || (aVarG = ((b1) dVar).G()) == null) {
                aVarG = m23.a.f302064c;
            }
            b bVar = (b) aVarG.f302066b.get(serviceName);
            if (bVar == null || (str = bVar.f302068b) == null) {
                m2.e("MagicBrushServerMgr", "create public service " + serviceName + " failed, serviceName not found", null);
                str = "";
            } else {
                m2.j("MagicBrushServerMgr", "onCreatePublicService: " + serviceName + '(' + str + ") from: " + from, null);
                d dVar2 = (d) tVar.f308372h.get(str);
                w wVarAa = ((e6) tVar.f308370f).aa(str);
                if (dVar2 == null) {
                    m2.j("MagicBrushServerMgr", "no exist public service " + str + " found", null);
                    MBBuildConfig mBBuildConfigT = wVarAa.t();
                    a1 a1Var = new a1(mBBuildConfigT, wVarAa, new m(tVar), new n(tVar, str));
                    wVarAa.s(a1Var);
                    m2.j("MagicBrushServerMgr", "onCreatePublicService with config done", null);
                    ConcurrentHashMap concurrentHashMap = tVar.f308372h;
                    h1 h1Var = new h1(tVar.f308369e, str, new MBBizManager(tVar, str), a1Var);
                    a1Var.f323783f = h1Var;
                    if (!z16) {
                        h1Var.T(from);
                    }
                    h1Var.Q(mBBuildConfigT);
                    concurrentHashMap.put(str, h1Var);
                } else if (!(dVar2 instanceof c)) {
                    m2.e("MagicBrushServerMgr", "onCreatePublicService: server " + str + " not available", null);
                    str = "";
                } else if (!z16) {
                    ((h1) ((c) dVar2)).T(from);
                }
            }
        }
        return str;
    }

    public final void g(String bizName, String msg) {
        o.g(bizName, "bizName");
        o.g(msg, "msg");
        long j16 = this.f30062c;
        if (j16 == 0) {
            throw new IllegalStateException("You forgot to call MBBizManager::bindTo");
        }
        nativeOnReceiveMsgFromBiz(j16, bizName, msg);
    }

    public final void h(String serviceName, String msg) {
        o.g(serviceName, "serviceName");
        o.g(msg, "msg");
        long j16 = this.f30062c;
        if (j16 == 0) {
            throw new IllegalStateException("You forgot to call MBBizManager::bindTo");
        }
        nativeOnReceiveMsgFromPublicService(j16, serviceName, msg);
    }

    public final String onCreatePublicService(String serviceName) {
        o.g(serviceName, "serviceName");
        return f(serviceName, false);
    }

    public final void onDestroyPublicService(String serviceName) {
        o.g(serviceName, "serviceName");
        a aVar = this.f30060a;
        String from = this.f30061b;
        t tVar = (t) aVar;
        synchronized (tVar) {
            o.g(from, "from");
            m2.j("MagicBrushServerMgr", "onDestroyPublicService: " + serviceName + " from: " + from, null);
            d dVar = (d) tVar.f308372h.get(serviceName);
            if (dVar != null) {
                if (dVar instanceof c) {
                    ((h1) ((c) dVar)).V(from);
                    g0.f11874a.b(serviceName, new n23.o(tVar, dVar, serviceName));
                } else {
                    m2.e("MagicBrushServerMgr", "onDestroyPublicService: server " + serviceName + " unknown", null);
                }
            }
        }
    }

    public final void onJsException(String msg, String stack) throws JSONException {
        o.g(msg, "msg");
        o.g(stack, "stack");
        t tVar = (t) this.f30060a;
        tVar.getClass();
        String from = this.f30061b;
        o.g(from, "from");
        d dVar = (d) tVar.f308372h.get(from);
        if (dVar != null) {
            ((b1) dVar).J(msg, stack, "BizManager");
        }
    }

    public final void onPostMsgToBiz(String to5, String msg) {
        o.g(to5, "to");
        o.g(msg, "msg");
        t tVar = (t) this.f30060a;
        tVar.getClass();
        String from = this.f30061b;
        o.g(from, "from");
        d dVar = (d) tVar.f308372h.get(to5);
        if (dVar != null) {
            b1 b1Var = (b1) dVar;
            b1Var.F().post(new h0(b1Var, from, msg));
        }
    }

    public final void onPostMsgToPublicService(String to5, String msg) {
        o.g(to5, "to");
        o.g(msg, "msg");
        a aVar = this.f30060a;
        String from = this.f30061b;
        t tVar = (t) aVar;
        tVar.getClass();
        o.g(from, "from");
        d dVar = (d) tVar.f308372h.get(to5);
        if (dVar != null) {
            if (!(dVar instanceof c)) {
                m2.e("MagicBrushServerMgr", "onPostMsgToPublicService: server " + to5 + " unknown", null);
                return;
            }
            h1 h1Var = (h1) ((c) dVar);
            synchronized (h1Var) {
                if (h1Var.P) {
                    ((g) h1Var.F()).post(new g1(h1Var, from, msg));
                } else {
                    q qVar = (q) h1Var.Q.get(from);
                    if (qVar != null) {
                        qVar.addLast(msg);
                    }
                }
            }
        }
    }

    public final String onRequirePlugin(String alias, String version) {
        m23.a aVarG;
        String str;
        l23.g0 j0Var;
        o.g(alias, "alias");
        o.g(version, "version");
        t tVar = (t) this.f30060a;
        tVar.getClass();
        String instanceName = this.f30061b;
        o.g(instanceName, "instanceName");
        m2.j("MagicBrushServerMgr", "onRequirePlugin " + instanceName + ", " + alias + ", " + version, null);
        ConcurrentHashMap concurrentHashMap = tVar.f308372h;
        d dVar = (d) concurrentHashMap.get(instanceName);
        if (dVar == null || (aVarG = ((b1) dVar).G()) == null) {
            m2.e("MagicBrushServerMgr", "onRequirePlugin failed, bizConfigInfo null", null);
            return "";
        }
        b bVar = (b) aVarG.f302065a.get(alias);
        if (bVar == null || (str = bVar.f302068b) == null) {
            m2.e("MagicBrushServerMgr", "onRequirePlugin failed, not find provider", null);
            return "";
        }
        t5 t5Var = (t5) tVar.f308371g;
        t5Var.getClass();
        m2.j("MagicBrushPluginMgrFeat", "providePlugin by " + str + ", version is " + version, null);
        v vVar = (v) ((HashMap) ((oh5.n) t5Var.f139392d).getValue()).get(str);
        if (vVar == null || (j0Var = vVar.v(version)) == null) {
            m2.e("MagicBrushPluginMgrFeat", "plugin " + str + " not provided", null);
            j0Var = new j0(";console.error(\"plugin " + str + " not provided\")");
        } else {
            m2.j("MagicBrushPluginMgrFeat", "providePlugin done", null);
        }
        d dVar2 = (d) concurrentHashMap.get(instanceName);
        if (dVar2 != null) {
            b1 b1Var = (b1) dVar2;
            ((g) b1Var.F()).q0(c0.d(b1Var.I(j0Var)), (String) ((oh5.n) b1Var.H).getValue(), null);
        }
        m2.j("MagicBrushServerMgr", "onRequirePlugin with descriptor " + j0Var, null);
        return "";
    }

    public final void readFileFromBiz(String from, String path) {
        o.g(from, "from");
        o.g(path, "path");
        a aVar = this.f30060a;
        String serviceName = this.f30061b;
        gg.b bVar = new gg.b(this, from, path);
        t tVar = (t) aVar;
        tVar.getClass();
        o.g(serviceName, "serviceName");
        d dVar = (d) tVar.f308372h.get(from);
        if (dVar != null) {
            ((t0) t0.f344539d).p(new q23.g0(new n23.q(tVar, serviceName, bVar, from), (b1) dVar, path));
        } else {
            m2.e("MagicBrushServerMgr", "onReadFileFromBiz " + from + " not exist", null);
        }
    }
}
