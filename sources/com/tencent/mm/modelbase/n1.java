package com.tencent.mm.modelbase;

import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import h65.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import nt0.t9;
import nt0.u7;
import nt0.u9;
import nt0.v9;
import ym5.l;
import zr1.g;

/* loaded from: classes10.dex */
public abstract class n1 {
    private static final long DEFAULT_RETURN_TIMEOUT = 600000;
    private static final int LIMIT_NOT_INITIALIZED = -99;
    private static final String TAG = "MicroMsg.NetSceneBase";
    private com.tencent.mm.network.s dispatcher;
    private boolean hasCallbackToQueue;
    private com.tencent.mm.network.v0 irr;
    private boolean isCanceled;
    private boolean isKinda;
    private boolean isProfileEnable;
    private long lastDispatchTimestamp;
    protected long lastdispatch;
    private int limit;
    private u7 mDispatchInterceptor;
    private au0.h0 mState;
    private int netId;
    private int priority = 0;
    private u0 queueCallback;
    private t2 remoteCB;

    public n1() {
        boolean z16 = x8.f182599a;
        this.lastdispatch = SystemClock.elapsedRealtime();
        this.netId = -1;
        this.limit = -99;
        this.isCanceled = false;
        this.mState = null;
        this.isKinda = false;
        this.isProfileEnable = false;
        au0.h0 h0VarTrackState = trackState();
        if (h0VarTrackState.c()) {
            synchronized (h0VarTrackState.e()) {
                h0VarTrackState.e().clear();
            }
            h0VarTrackState.g(0);
        }
    }

    public static /* synthetic */ void I(n1 n1Var, com.tencent.mm.network.l0 l0Var, int i16, com.tencent.mm.network.v0 v0Var, int i17) {
        n1Var.getClass();
        try {
            l0Var.onGYNetEnd(-1, 3, i16, "dispatch intercept", v0Var, null);
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "dispatcher intercept send, %s, ThreadID:%s, getType:%s", Integer.valueOf(n1Var.netId), Long.valueOf(Thread.currentThread().getId()), Integer.valueOf(i17));
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n(TAG, th6, "callbackWrapper intercept onGYNetEnd err", new Object[0]);
        }
    }

    public static /* synthetic */ void J(n1 n1Var, com.tencent.mm.network.l0 l0Var, com.tencent.mm.network.v0 v0Var, int i16) {
        n1Var.getClass();
        l0Var.onGYNetEnd(-1, 3, -1, "send to network failed", v0Var, null);
        au0.t0.f9252a.d(n1Var);
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "dispatcher send, %s, ThreadID:%s, getType:%s", Integer.valueOf(n1Var.netId), Long.valueOf(Thread.currentThread().getId()), Integer.valueOf(i16));
    }

    public boolean accept(n1 n1Var) {
        return false;
    }

    public boolean acceptConcurrent(n1 n1Var) {
        return false;
    }

    public void callbackErrorIfNeed(int i16, int i17, String str) {
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "callbackErrorIfNeed: %d, hash:%d, type:%d, errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(this.netId), Integer.valueOf(hashCode()), Integer.valueOf(getType()), Integer.valueOf(i16), Integer.valueOf(i17), str);
    }

    public void cancel() {
        com.tencent.mm.network.s sVar;
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "cancel: %d, hash:%d, type:%d", Integer.valueOf(this.netId), Integer.valueOf(hashCode()), Integer.valueOf(getType()));
        this.isCanceled = true;
        t2 t2Var = this.remoteCB;
        if (t2Var != null) {
            t2Var.f66706g = true;
            t2Var.f66705f.removeCallbacks(t2Var.f66711o);
            au0.t0.f9252a.d(t2Var.f66707h);
        }
        int i16 = this.netId;
        if (i16 == -1 || (sVar = this.dispatcher) == null) {
            return;
        }
        this.netId = -1;
        sVar.W0(i16);
    }

    public int dispatch(com.tencent.mm.network.s sVar, final com.tencent.mm.network.v0 v0Var, com.tencent.mm.network.l0 l0Var) {
        ArrayList arrayList;
        final com.tencent.mm.network.l0 l0Var2;
        ArrayList arrayList2;
        prepareDispatcher(sVar);
        this.irr = v0Var;
        final int type = v0Var.getType();
        String uri = v0Var.getUri();
        List list = v9.f314511a;
        zq.i iVarF = zq.g.f(u9.class);
        List list2 = v9.f314511a;
        if (((ArrayList) list2).size() > 0 || ((zq.f) ((zq.e) ((zq.c) iVarF).all()).iterator()).hasNext()) {
            synchronized (list2) {
                arrayList = new ArrayList(list2);
            }
            Iterator it = arrayList.iterator();
            final com.tencent.mm.network.l0 jVar = l0Var;
            while (it.hasNext()) {
                final mr1.a aVar = (mr1.a) ((t9) it.next());
                aVar.getClass();
                jVar = new com.tencent.mm.network.l0() { // from class: mr1.a$$b
                    @Override // com.tencent.mm.network.l0
                    public final void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var2, byte[] bArr) {
                        Map map;
                        a aVar2 = aVar;
                        aVar2.getClass();
                        l0 l0Var3 = jVar;
                        if (l0Var3 != null) {
                            l0Var3.onGYNetEnd(i16, i17, i18, str, v0Var2, bArr);
                        }
                        if (v0Var2 == null || !kq1.a.ya().Ta() || g.i("cgi_resp", kq1.a.ya().Na(v0Var2))) {
                            return;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - kq1.a.ya().Ba(v0Var2, "cgi_resp") < kq1.a.ya().Ma(v0Var2, "cgi_resp")) {
                            return;
                        }
                        kq1.a.ya().Jd(v0Var2, "cgi_resp", jCurrentTimeMillis);
                        cr1.a aVarH = br1.a.h(v0Var2, false);
                        if (aVarH == null) {
                            return;
                        }
                        String[] strArrSplit = v0Var2.getUri().split("/");
                        String str2 = (strArrSplit == null || strArrSplit.length <= 0) ? null : strArrSplit[strArrSplit.length - 1];
                        if (l.e(str2)) {
                            return;
                        }
                        HashMap map2 = new HashMap();
                        Map map3 = aVarH.f205498a;
                        if (map3 != null) {
                            map2.putAll(map3);
                        }
                        Map map4 = aVarH.f205499b;
                        if (map4 != null && (map = (Map) ((ConcurrentHashMap) map4).get("cgi_resp")) != null && map.size() > 0) {
                            map2.putAll(map);
                        }
                        Map mapI = br1.a.i(v0Var2, "cgi_resp");
                        if (mapI != null && ((HashMap) mapI).size() > 0) {
                            map2.putAll(mapI);
                        }
                        q3 q3Var = aVar2.f306318e;
                        Message messageObtainMessage = q3Var.obtainMessage(1014);
                        messageObtainMessage.obj = j.g(str2, Integer.valueOf(i18), str, map2, kq1.a.ya().Pa(v0Var2, "cgi_resp"), Long.valueOf(jCurrentTimeMillis));
                        q3Var.sendMessage(messageObtainMessage);
                    }
                };
            }
            Iterator it5 = ((zq.e) ((zq.c) iVarF).all()).iterator();
            while (true) {
                zq.f fVar = (zq.f) it5;
                if (!fVar.hasNext()) {
                    break;
                }
                ((tm4.k) ((u9) ((zq.q) fVar.next()).get())).getClass();
                jVar = new tm4.j(jVar, this);
            }
            l0Var2 = jVar;
        } else {
            l0Var2 = l0Var;
        }
        List list3 = v9.f314511a;
        if (((ArrayList) list3).size() > 0) {
            synchronized (list3) {
                arrayList2 = new ArrayList(list3);
            }
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                t9 t9Var = (t9) it6.next();
                try {
                    ((mr1.a) t9Var).c(this);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetWarpGate", "[intercept] interceptor : " + t9Var + ", throw Exception : " + e16.getMessage(), null);
                }
            }
        }
        Iterator it7 = ((zq.e) ((zq.c) zq.g.f(u9.class)).all()).iterator();
        while (true) {
            zq.f fVar2 = (zq.f) it7;
            if (!fVar2.hasNext()) {
                break;
            }
            u9 u9Var = (u9) ((zq.q) fVar2.next()).get();
            try {
                u9Var.getClass();
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetWarpGate", "[intercept] interceptor : " + u9Var + ", throw Exception : " + e17.getMessage(), null);
            }
        }
        final int dispatchInterceptRet = getDispatchInterceptRet(sVar, v0Var, l0Var);
        if (dispatchInterceptRet != 0) {
            new com.tencent.mm.sdk.platformtools.q3().post(new Runnable() { // from class: com.tencent.mm.modelbase.n1$$a
                @Override // java.lang.Runnable
                public final void run() {
                    n1.I(this.f66606d, l0Var2, dispatchInterceptRet, v0Var, type);
                }
            });
            return dispatchInterceptRet;
        }
        if (this.limit == -99) {
            this.limit = securityLimitCount();
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "initilized security limit count to " + this.limit, null);
        }
        if (securityLimitCount() > 1) {
            int iOrdinal = securityVerificationChecked(v0Var).ordinal();
            if (iOrdinal == 0) {
                nh5.a.g("scene security verification not passed, type=" + type + ", uri=" + uri + ", CHECK NOW", false);
            } else if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    com.tencent.mm.sdk.platformtools.m2.e(TAG, "scene security verification not passed, type=" + type + ", uri=" + uri, null);
                    this.limit = this.limit - 1;
                    setSecurityCheckError(o1.EStatusCheckFailed);
                    this.netId = -1;
                    return -1;
                }
                nh5.a.g("invalid security verification status", false);
            }
        }
        if (securityLimitCountReach()) {
            com.tencent.mm.sdk.platformtools.m2.e(TAG, "dispatch failed, scene limited for security, current limit=" + securityLimitCount(), null);
            setSecurityCheckError(o1.EReachMaxLimit);
            this.netId = -1;
            return -1;
        }
        this.limit--;
        y2 y2Var = new y2(v0Var, Looper.myLooper() == null ? new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()) : new com.tencent.mm.sdk.platformtools.q3(), trackState());
        if (this.remoteCB != null && !isSupportConcurrent()) {
            t2 t2Var = this.remoteCB;
            t2Var.f66706g = true;
            t2Var.f66705f.removeCallbacks(t2Var.f66711o);
            au0.t0.f9252a.d(t2Var.f66707h);
        }
        this.remoteCB = new t2(v0Var, l0Var2, this, this.queueCallback, sVar);
        au0.t0 t0Var = au0.t0.f9252a;
        if (t0Var.b()) {
            trackState().g(x61.a1.CTRL_INDEX);
            synchronized (au0.t0.f9254c) {
                au0.l0 l0VarC = t0Var.c(this);
                int iHashCode = hashCode();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneTracker", "#onDispatchNetScene: " + l0VarC + '@' + iHashCode, null);
                ((Map) au0.t0.f9256e.getValue()).put(Integer.valueOf(iHashCode), l0VarC);
                kl0.k0 k0Var = (kl0.k0) ((au0.j0) bv4.n0.c(au0.j0.class));
                k0Var.getClass();
                ((rd5.t0) rd5.t0.f344539d).h(new kl0.i0(k0Var, l0VarC), "MicroMsg.NetSceneTrackFeatureService");
            }
        }
        int iE = sVar.E(y2Var, this.remoteCB, type);
        this.netId = iE;
        onDispatched(iE);
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "dispatcher send, %s", Integer.valueOf(this.netId));
        if (this.netId < 0) {
            new com.tencent.mm.sdk.platformtools.q3().post(new Runnable() { // from class: com.tencent.mm.modelbase.n1$$b
                @Override // java.lang.Runnable
                public final void run() {
                    n1.J(this.f66611d, l0Var2, v0Var, type);
                }
            });
            return 99999999;
        }
        t2 t2Var2 = this.remoteCB;
        t2Var2.f66705f.postDelayed(t2Var2.f66711o, 330000L);
        return this.netId;
    }

    public com.tencent.mm.network.s dispatcher() {
        return this.dispatcher;
    }

    public abstract int doScene(com.tencent.mm.network.s sVar, u0 u0Var);

    public int getDispatchInterceptRet(com.tencent.mm.network.s sVar, com.tencent.mm.network.v0 v0Var, com.tencent.mm.network.l0 l0Var) {
        return 0;
    }

    public String getInfo() {
        return "";
    }

    public boolean getIsKinda() {
        return this.isKinda;
    }

    public long getLastDispatchTimestamp() {
        return this.lastDispatchTimestamp;
    }

    public int getMMReqRespHash() {
        com.tencent.mm.network.v0 v0Var = this.irr;
        if (v0Var == null) {
            return 0;
        }
        return v0Var.hashCode();
    }

    public int getPriority() {
        return this.priority;
    }

    public u0 getQueueCallback() {
        return this.queueCallback;
    }

    public com.tencent.mm.network.v0 getReqResp() {
        return this.irr;
    }

    public long getReturnTimeout() {
        return DEFAULT_RETURN_TIMEOUT;
    }

    public abstract int getType();

    public boolean hasCallBackToQueue() {
        return this.hasCallbackToQueue;
    }

    public boolean hasSpecificQueueBucket() {
        return false;
    }

    public boolean isCanceled() {
        return this.isCanceled;
    }

    public boolean isSupportConcurrent() {
        return false;
    }

    public boolean needCheckCallback() {
        return securityLimitCount() == 1;
    }

    public void onDispatched(int i16) {
        u0 queueCallback = getQueueCallback();
        if (queueCallback instanceof au0.q) {
            au0.q qVar = (au0.q) queueCallback;
            ((AtomicInteger) ((oh5.n) qVar.f9238h).getValue()).getAndIncrement();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneQueueTracker", "#onDispatched: " + qVar.e() + ", netId=" + i16, null);
        }
    }

    public void prepareDispatcher(com.tencent.mm.network.s sVar) {
        boolean z16 = x8.f182599a;
        this.lastdispatch = SystemClock.elapsedRealtime();
        this.lastDispatchTimestamp = System.currentTimeMillis();
        this.dispatcher = sVar;
    }

    public boolean profileEnabled() {
        return this.isProfileEnable;
    }

    public void reset() {
        boolean z16 = x8.f182599a;
        this.lastdispatch = SystemClock.elapsedRealtime();
        this.lastDispatchTimestamp = System.currentTimeMillis();
        this.netId = -1;
        this.limit = -99;
    }

    public int securityLimitCount() {
        return 1;
    }

    public boolean securityLimitCountReach() {
        return this.limit <= 0;
    }

    public p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return p1.EUnchecked;
    }

    public void setDispatchInterceptor(u7 u7Var) {
    }

    public void setHasCallbackToQueue(boolean z16) {
        this.hasCallbackToQueue = z16;
    }

    public void setIsKinda(boolean z16) {
        this.isKinda = z16;
    }

    public void setOnSceneEnd(u0 u0Var) {
        this.queueCallback = u0Var;
    }

    public void setPriority(int i16) {
        this.priority = i16;
    }

    public void setProfileEnable(boolean z16) {
        this.isProfileEnable = z16;
    }

    public void setSecurityCheckError(o1 o1Var) {
    }

    public au0.h0 trackState() {
        synchronized (this) {
            if (this.mState == null) {
                this.mState = new au0.h0(this);
            }
        }
        return this.mState;
    }

    public boolean uniqueInNetsceneQueue() {
        return false;
    }

    @Deprecated
    public void updateDispatchId(int i16) {
    }

    public void updateDispatchIdNew(int i16) {
        this.netId = i16;
    }
}
