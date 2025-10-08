package com.tencent.mm.plugin.sns.model;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Message;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.autogen.events.FinderCnyEggCardEvent;
import com.tencent.mm.autogen.events.FinderCnyPostDanmakuEvent;
import com.tencent.mm.autogen.events.FollowUserEvent;
import com.tencent.mm.autogen.events.OnFinderCnyPostDanmakuCallbackEvent;
import com.tencent.mm.autogen.events.SnsAdEggCanvasEvent;
import com.tencent.mm.autogen.events.TimelinePlayBackAnimEvent;
import com.tencent.mm.autogen.events.TimelinePlayClickAnimEvent;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsAdProxyUI;
import com.tencent.mm.plugin.sns.ui.SnsTransparentUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import dl.sa;
import dl.ta;
import dl.wu;
import dl.yd;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.bm0;
import wq4.lm0;
import wq4.q84;
import wq4.tl0;
import wq4.zk0;
import wq4.zt3;

/* loaded from: classes4.dex */
public class AdLandingPagesProxy extends or4.b {

    /* renamed from: r */
    public static AdLandingPagesProxy f154221r;

    /* renamed from: s */
    public static final AtomicInteger f154222s = new AtomicInteger(0);

    /* renamed from: f */
    public final Map f154223f;

    /* renamed from: g */
    public final Map f154224g;

    /* renamed from: h */
    public final or4.k f154225h;

    /* renamed from: i */
    public FollowUserEventListener f154226i;

    /* renamed from: m */
    public final com.tencent.mm.modelbase.u0 f154227m;

    /* renamed from: n */
    public final ConcurrentHashMap f154228n;

    /* renamed from: o */
    public mx3.f f154229o;

    /* renamed from: p */
    public final Map f154230p;

    /* renamed from: q */
    public final Map f154231q;

    public class BulletCommentEventListener extends IListener<OnFinderCnyPostDanmakuCallbackEvent> {

        /* renamed from: d */
        public final long f154232d;

        /* renamed from: e */
        public long f154233e;

        /* renamed from: f */
        public final long f154234f;

        /* renamed from: g */
        public final String f154235g;

        /* renamed from: h */
        public volatile boolean f154236h;

        /* renamed from: i */
        public final Runnable f154237i;

        public BulletCommentEventListener(long j16, long j17, String str, int i16) {
            super(com.tencent.mm.app.b0.f50648d);
            this.f154236h = false;
            this.f154237i = new p(this);
            this.f154232d = j16;
            this.f154233e = j17;
            this.f154234f = i16;
            this.f154235g = str;
            this.__eventId = 343169663;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public synchronized void alive() {
            SnsMethodCalculate.markStartTimeMs("alive", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener");
            super.alive();
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy.BulletCommentEvent", "BulletEventListener alive, info=" + this, null);
            ((rd5.t0) rd5.t0.f344539d).E(this.f154237i, this.f154234f);
            SnsMethodCalculate.markEndTimeMs("alive", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener");
        }

        /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
        @Override // com.tencent.mm.sdk.event.IListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean callback(com.tencent.mm.sdk.event.IEvent r13) {
            /*
                r12 = this;
                java.lang.String r0 = "callback"
                java.lang.String r1 = "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                com.tencent.mm.autogen.events.OnFinderCnyPostDanmakuCallbackEvent r13 = (com.tencent.mm.autogen.events.OnFinderCnyPostDanmakuCallbackEvent) r13
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                r2 = 0
                if (r13 == 0) goto Laf
                dl.pm r13 = r13.f51916g
                long r3 = r13.f213860d
                java.lang.String r5 = r13.f213859c
                int r6 = r13.f213857a
                int r13 = r13.f213858b
                r7 = 100
                r8 = 0
                java.lang.String r9 = "AdLandingPagesProxy.BulletCommentEvent"
                if (r6 == r7) goto L36
                java.lang.StringBuilder r13 = new java.lang.StringBuilder
                java.lang.String r3 = "eventType!=100, eventType="
                r13.<init>(r3)
                r13.append(r6)
                java.lang.String r13 = r13.toString()
                com.tencent.mm.sdk.platformtools.m2.s(r9, r13, r8)
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                goto Lb2
            L36:
                r6 = 1
                if (r13 != r6) goto L3b
                r13 = r6
                goto L3c
            L3b:
                r13 = r2
            L3c:
                r12.hashCode()
                com.tencent.mm.plugin.sns.model.AdLandingPagesProxy r7 = com.tencent.mm.plugin.sns.model.AdLandingPagesProxy.this
                r7.hashCode()
                long r10 = r12.f154233e
                int r7 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
                if (r7 != 0) goto Laf
                java.lang.String r7 = r12.f154235g
                if (r7 == 0) goto Laf
                boolean r7 = r7.equals(r5)
                if (r7 == 0) goto Laf
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r7 = "receive bullet event, make BulletEventListener dead, info="
                r2.<init>(r7)
                r2.append(r12)
                java.lang.String r2 = r2.toString()
                com.tencent.mm.sdk.platformtools.m2.s(r9, r2, r8)
                boolean r2 = r12.f154236h     // Catch: java.lang.Exception -> L7a
                if (r2 == 0) goto L74
                java.lang.String r2 = "receive bullet event, dead before"
                com.tencent.mm.sdk.platformtools.m2.e(r9, r2, r8)     // Catch: java.lang.Exception -> L7a
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                goto Lad
            L74:
                r12.f154236h = r6     // Catch: java.lang.Exception -> L7a
                r12.dead()     // Catch: java.lang.Exception -> L7a
                goto L8c
            L7a:
                r2 = move-exception
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                java.lang.String r10 = "BulletEventListener dead exp="
                r7.<init>(r10)
                r7.append(r2)
                java.lang.String r2 = r7.toString()
                com.tencent.mm.sdk.platformtools.m2.e(r9, r2, r8)
            L8c:
                com.tencent.mm.plugin.sns.model.AdLandingPagesProxy r2 = com.tencent.mm.plugin.sns.model.AdLandingPagesProxy.this
                long r7 = r12.f154232d
                java.lang.Long r7 = java.lang.Long.valueOf(r7)
                java.lang.Long r3 = java.lang.Long.valueOf(r3)
                java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
                java.lang.Object[] r13 = new java.lang.Object[]{r7, r3, r5, r13}
                java.lang.String r3 = "onBulletCommentEvent"
                r2.CLIENT_CALL(r3, r13)
                r2 = -1
                r12.f154233e = r2
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            Lad:
                r2 = r6
                goto Lb2
            Laf:
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            Lb2:
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.AdLandingPagesProxy.BulletCommentEventListener.callback(com.tencent.mm.sdk.event.IEvent):boolean");
        }

        public String toString() {
            SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener");
            String str = "{callbackId=" + this.f154232d + ", finderFeedId=" + this.f154233e + ", delayBeforeDead=" + this.f154234f + ", comment=" + this.f154235g + ", listener.hash=" + hashCode() + "}";
            SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener");
            return str;
        }
    }

    public class FollowUserEventListener extends IListener<FollowUserEvent> {

        /* renamed from: d */
        public final long f154239d;

        /* renamed from: e */
        public final String f154240e;

        public FollowUserEventListener(long j16, String str) {
            super(com.tencent.mm.app.b0.f50648d);
            this.f154239d = j16;
            this.f154240e = str;
            this.__eventId = 398763182;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            yd ydVar;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$FollowUserEventListener");
            FollowUserEvent followUserEvent = (FollowUserEvent) iEvent;
            AdLandingPagesProxy adLandingPagesProxy = AdLandingPagesProxy.this;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$FollowUserEventListener");
            if (followUserEvent == null || (ydVar = followUserEvent.f51691g) == null) {
                com.tencent.mm.sdk.platformtools.m2.s("AdLandingPagesProxy", "FollowUserEventListener, event.data==null", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "FollowUserEventListener, result=" + ydVar.f214637c + ", opType=" + ydVar.f214636b + ", opScene=" + ydVar.f214638d + ", finderUserName=" + ydVar.f214635a, null);
                if (ydVar.f214636b == 1 && ydVar.f214638d == 102 && this.f154240e.equals(ydVar.f214635a)) {
                    String string = "";
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("followType", 2);
                        jSONObject.put("followRet", ydVar.f214637c);
                        string = jSONObject.toString();
                        AdLandingPagesProxy adLandingPagesProxy2 = AdLandingPagesProxy.f154221r;
                        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
                        FollowUserEventListener followUserEventListener = adLandingPagesProxy.f154226i;
                        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
                        if (followUserEventListener != null) {
                            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
                            FollowUserEventListener followUserEventListener2 = adLandingPagesProxy.f154226i;
                            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
                            followUserEventListener2.dead();
                            SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
                            adLandingPagesProxy.f154226i = null;
                            SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
                        }
                    } catch (Throwable th6) {
                        com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "FollowUserEventListener, exp is " + th6.toString(), null);
                    }
                    adLandingPagesProxy.CLIENT_CALL("onGetBtnAdFinderContact", Long.valueOf(this.f154239d), string);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("AdLandingPagesProxy", "FollowUserEventListener, event from other", null);
                }
            }
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$FollowUserEventListener");
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$FollowUserEventListener");
            return true;
        }
    }

    public AdLandingPagesProxy(or4.k kVar) {
        super(kVar);
        this.f154223f = new HashMap();
        this.f154224g = new HashMap();
        this.f154227m = new c(this);
        this.f154228n = new ConcurrentHashMap();
        this.f154229o = new e(this);
        this.f154230p = new HashMap();
        this.f154231q = new HashMap();
        this.f154225h = kVar;
    }

    public static /* synthetic */ Map d(AdLandingPagesProxy adLandingPagesProxy) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Map map = adLandingPagesProxy.f154224g;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return map;
    }

    public static /* synthetic */ com.tencent.mm.modelbase.u0 e(AdLandingPagesProxy adLandingPagesProxy) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.modelbase.u0 u0Var = adLandingPagesProxy.f154227m;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return u0Var;
    }

    public static AdLandingPagesProxy getInstance() {
        SnsMethodCalculate.markStartTimeMs("getInstance", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        if (f154221r == null) {
            or4.k kVar = new or4.k(com.tencent.mm.sdk.platformtools.a3.f181960a);
            SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            f154221r = new AdLandingPagesProxy(kVar);
            SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        }
        AdLandingPagesProxy adLandingPagesProxy = f154221r;
        SnsMethodCalculate.markEndTimeMs("getInstance", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return adLandingPagesProxy;
    }

    public void addAdFinderContract(uq3.x xVar, int i16, t tVar) {
        SnsMethodCalculate.markStartTimeMs("addAdFinderContract", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
        REMOTE_CALL("doAddAdFinderContractMM", Long.valueOf(jCurrentTimeMillis), xVar.f375046a, xVar.f375047b, xVar.f375049d, xVar.f375048c, xVar.f375050e, xVar.f375051f, xVar.f375052g, Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("addAdFinderContract", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void addCallback(String str, n nVar) {
        SnsMethodCalculate.markStartTimeMs("addCallback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jQueryIdByAppid = queryIdByAppid(str);
        ConcurrentHashMap concurrentHashMap = this.f154228n;
        ArrayList arrayList = (ArrayList) concurrentHashMap.get(Long.valueOf(jQueryIdByAppid));
        if (arrayList == null) {
            arrayList = new ArrayList();
            arrayList.add(nVar);
        } else if (!arrayList.contains(nVar)) {
            arrayList.add(nVar);
        }
        concurrentHashMap.put(Long.valueOf(jQueryIdByAppid), arrayList);
        REMOTE_CALL("addCallbackMM", new Object[0]);
        SnsMethodCalculate.markEndTimeMs("addCallback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void addCallbackMM() {
        SnsMethodCalculate.markStartTimeMs("addCallbackMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        mx3.k kVarG = mx3.k.g();
        mx3.f fVar = this.f154229o;
        kVarG.getClass();
        SnsMethodCalculate.markStartTimeMs("addCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        if (fVar != null) {
            kVarG.f307585d = fVar;
        }
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        com.tencent.mm.plugin.downloader.model.r0.i().a(kVarG.f307589h);
        SnsMethodCalculate.markEndTimeMs("addCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        SnsMethodCalculate.markEndTimeMs("addCallbackMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void addReportInfo(String str, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.j3 j3Var) {
        SnsMethodCalculate.markStartTimeMs("addReportInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        REMOTE_CALL("addReportInfoMM", str, j3Var);
        SnsMethodCalculate.markEndTimeMs("addReportInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void addReportInfoMM(String str, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.j3 j3Var) {
        SnsMethodCalculate.markStartTimeMs("addReportInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        mx3.k.g().e(str, j3Var);
        SnsMethodCalculate.markEndTimeMs("addReportInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void clearCallback() {
        SnsMethodCalculate.markStartTimeMs("clearCallback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        REMOTE_CALL("clearCallbackMM", new Object[0]);
        synchronized (this.f154230p) {
            try {
                ((HashMap) this.f154230p).clear();
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("clearCallback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
                throw th6;
            }
        }
        ((HashMap) this.f154223f).clear();
        this.f154228n.clear();
        SnsMethodCalculate.markEndTimeMs("clearCallback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void clearCallbackMM() {
        SnsMethodCalculate.markStartTimeMs("clearCallbackMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "clearCallbackMM, hashCode=" + hashCode(), null);
        ((HashMap) this.f154224g).clear();
        this.f154229o = null;
        SnsMethodCalculate.markStartTimeMs("removeOnSceneEnd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        rg0.j1.i();
        com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
        com.tencent.mm.modelbase.u0 u0Var = this.f154227m;
        s1Var.s(1337, u0Var);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(1210, u0Var);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(2874, u0Var);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(2721, u0Var);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(1802, u0Var);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(2605, u0Var);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(2883, u0Var);
        rg0.j1.i();
        rg0.j1.n().f345592b.s(4353, u0Var);
        SnsMethodCalculate.markEndTimeMs("removeOnSceneEnd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        SnsMethodCalculate.markEndTimeMs("clearCallbackMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void confirmDialPhoneNum(Activity activity, String str) {
        SnsMethodCalculate.markStartTimeMs("confirmDialPhoneNum", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        if (str == null || str.length() <= 0) {
            SnsMethodCalculate.markEndTimeMs("confirmDialPhoneNum", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return;
        }
        Intent intent = new Intent(com.tencent.mm.sdk.platformtools.a3.f181960a, (Class<?>) SnsTransparentUI.class);
        intent.putExtra("phoneNum", str);
        intent.putExtra("op", 4);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/sns/model/AdLandingPagesProxy", "confirmDialPhoneNum", "(Landroid/app/Activity;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/sns/model/AdLandingPagesProxy", "confirmDialPhoneNum", "(Landroid/app/Activity;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        SnsMethodCalculate.markEndTimeMs("confirmDialPhoneNum", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void connect(Runnable runnable) {
        SnsMethodCalculate.markStartTimeMs("connect", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        this.f154225h.a(runnable);
        SnsMethodCalculate.markEndTimeMs("connect", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public int contactGetTypeTextFromUserName(String str) {
        SnsMethodCalculate.markStartTimeMs("contactGetTypeTextFromUserName", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("contactGetTypeTextFromUserNameMM", str);
        int iIntValue = objREMOTE_CALL == null ? 0 : ((Integer) objREMOTE_CALL).intValue();
        SnsMethodCalculate.markEndTimeMs("contactGetTypeTextFromUserName", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return iIntValue;
    }

    @or4.m
    public int contactGetTypeTextFromUserNameMM(String str) {
        SnsMethodCalculate.markStartTimeMs("contactGetTypeTextFromUserNameMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        int iA = nt0.b2.A(str);
        SnsMethodCalculate.markEndTimeMs("contactGetTypeTextFromUserNameMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return iA;
    }

    public void deleteDeferredDeepLink(String str) {
        SnsMethodCalculate.markStartTimeMs("deleteDeferredDeepLink", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        REMOTE_CALL("deleteDeferredDeepLinkMM", str);
        SnsMethodCalculate.markEndTimeMs("deleteDeferredDeepLink", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void deleteDeferredDeepLinkMM(String str) {
        SnsMethodCalculate.markStartTimeMs("deleteDeferredDeepLinkMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        j().edit().remove(str).commit();
        SnsMethodCalculate.markEndTimeMs("deleteDeferredDeepLinkMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void doAdChannelScene(String str, String str2, String str3, t tVar, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("doAdChannelScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
        REMOTE_CALL("doAdChannelSceneMM", Long.valueOf(jCurrentTimeMillis), str, str2, str3, Boolean.valueOf(z16));
        SnsMethodCalculate.markEndTimeMs("doAdChannelScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void doAdChannelSceneMM(long j16, String str, String str2, String str3, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("doAdChannelSceneMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        vx3.b bVar = new vx3.b(str, str2, str3, z16);
        ((HashMap) this.f154224g).put(bVar, Long.valueOf(j16));
        rg0.j1.i();
        rg0.j1.n().f345592b.g(bVar);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(1210, this.f154227m);
        SnsMethodCalculate.markEndTimeMs("doAdChannelSceneMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void doAdNativeAntiAbuseScene(String str, String str2, String str3, int i16, String str4, t tVar) {
        SnsMethodCalculate.markStartTimeMs("doAdNativeAntiAbuseScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
        REMOTE_CALL("doAdNativeAntiAbuseSceneMM", Long.valueOf(jCurrentTimeMillis), str, str2, str3, Integer.valueOf(i16), str4);
        SnsMethodCalculate.markEndTimeMs("doAdNativeAntiAbuseScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void doAdNativeAntiAbuseSceneMM(long j16, String str, String str2, String str3, int i16, String str4) {
        SnsMethodCalculate.markStartTimeMs("doAdNativeAntiAbuseSceneMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        vx3.a aVar = new vx3.a(str, str2, str3, i16, str4, "", 0L);
        ((HashMap) this.f154224g).put(aVar, Long.valueOf(j16));
        rg0.j1.d().a(4679, this.f154227m);
        rg0.j1.d().g(aVar);
        SnsMethodCalculate.markEndTimeMs("doAdNativeAntiAbuseSceneMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void doAdUpdateQrUrlScene(String str, String str2, String str3, String str4, String str5, String str6, t tVar) {
        SnsMethodCalculate.markStartTimeMs("doAdUpdateQrUrlScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jIncrementAndGet = f154222s.incrementAndGet();
        ((HashMap) this.f154223f).put(Long.valueOf(jIncrementAndGet), tVar);
        REMOTE_CALL("doAdUpdateQrUrlSceneMM", Long.valueOf(jIncrementAndGet), str, str2, str3, str4, str5, str6);
        SnsMethodCalculate.markEndTimeMs("doAdUpdateQrUrlScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void doAdUpdateQrUrlSceneMM(long j16, String str, String str2, String str3, String str4, String str5, String str6) {
        SnsMethodCalculate.markStartTimeMs("doAdUpdateQrUrlSceneMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        vx3.m mVar = new vx3.m(str, str2, str3, str4, str5, str6);
        ((HashMap) this.f154224g).put(mVar, Long.valueOf(j16));
        rg0.j1.d().a(TXLiveConstants.PUSH_EVT_ROOM_IN_FAILED, this.f154227m);
        rg0.j1.d().g(mVar);
        SnsMethodCalculate.markEndTimeMs("doAdUpdateQrUrlSceneMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void doAddAdFinderContractMM(long j16, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i16) {
        SnsMethodCalculate.markStartTimeMs("doAddAdFinderContractMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        SnsMethodCalculate.markStartTimeMs("doFollowFinder", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "doFollowFinder, userName=" + str, null);
        if (this.f154226i == null) {
            FollowUserEventListener followUserEventListener = new FollowUserEventListener(j16, str);
            this.f154226i = followUserEventListener;
            followUserEventListener.alive();
        }
        try {
            ((com.tencent.mm.plugin.finder.service.t1) ((pp2.i5) bv4.n0.c(pp2.i5.class))).ma(str, 1, 0L, false, 102, 0);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "doFollowFinder exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("doFollowFinder", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        SnsMethodCalculate.markEndTimeMs("doAddAdFinderContractMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void doAddBrandScene(String str, int i16, t tVar) {
        SnsMethodCalculate.markStartTimeMs("doAddBrandScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
        REMOTE_CALL("doAddBrandSceneSceneMM", Long.valueOf(jCurrentTimeMillis), str, Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("doAddBrandScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void doAddBrandSceneSceneMM(long j16, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("doAddBrandSceneSceneMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.modelbase.n1 n1VarA = y.a(str, this.f154227m, i16);
        boolean z16 = n1VarA instanceof o60.s;
        Map map = this.f154224g;
        if (z16) {
            ((HashMap) map).put(n1VarA, Long.valueOf(j16));
            rg0.j1.d().g(n1VarA);
        } else if (n1VarA instanceof gr.l) {
            ((HashMap) map).put(n1VarA, Long.valueOf(j16));
            rg0.j1.d().g(n1VarA);
        }
        SnsMethodCalculate.markEndTimeMs("doAddBrandSceneSceneMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void doCgiReportCanvasBrowseInfo(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("doCgiReportCanvasBrowseInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        REMOTE_CALL("doCgiReportCanvasBrowseInfoMM", Integer.valueOf(i16), str);
        SnsMethodCalculate.markEndTimeMs("doCgiReportCanvasBrowseInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void doCgiReportCanvasBrowseInfoMM(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("doCgiReportCanvasBrowseInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        zt3 zt3Var = new zt3();
        zt3Var.f416365d = i16;
        zt3Var.f416367f = (int) (System.currentTimeMillis() / 1000);
        zt3Var.f416368g = 1;
        zt3Var.f416366e = new com.tencent.mm.protobuf.g(str.getBytes());
        ArrayList arrayList = new ArrayList();
        arrayList.add(zt3Var);
        mt3.m0 m0Var = new mt3.m0(arrayList);
        rg0.j1.i();
        rg0.j1.n().f345592b.g(m0Var);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(1802, this.f154227m);
        SnsMethodCalculate.markEndTimeMs("doCgiReportCanvasBrowseInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void doDynamicUpdateScene(String str, String str2, String str3, t tVar) {
        SnsMethodCalculate.markStartTimeMs("doDynamicUpdateScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
        REMOTE_CALL("doDynamicUpdateSceneMM", Long.valueOf(jCurrentTimeMillis), str, str2, str3);
        SnsMethodCalculate.markEndTimeMs("doDynamicUpdateScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void doDynamicUpdateSceneMM(long j16, String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("doDynamicUpdateSceneMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        vx3.l lVar = new vx3.l(str, str2, str3);
        ((HashMap) this.f154224g).put(lVar, Long.valueOf(j16));
        rg0.j1.i();
        rg0.j1.n().f345592b.g(lVar);
        rg0.j1.i();
        com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
        com.tencent.mm.modelbase.u0 u0Var = this.f154227m;
        s1Var.a(1337, u0Var);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(2721, u0Var);
        SnsMethodCalculate.markEndTimeMs("doDynamicUpdateSceneMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public int doFav(Intent intent, int i16) {
        SnsMethodCalculate.markStartTimeMs("doFav", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("doFavMM", intent, Integer.valueOf(i16));
        int iIntValue = objREMOTE_CALL == null ? 0 : ((Integer) objREMOTE_CALL).intValue();
        SnsMethodCalculate.markEndTimeMs("doFav", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return iIntValue;
    }

    public int doFavAdlanding(long j16, String str, int i16, String str2, String str3, String str4, String str5, String str6, int i17, String str7, String str8) {
        SnsMethodCalculate.markStartTimeMs("doFavAdlanding", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("doFavAdlandingMM", Long.valueOf(j16), str, Integer.valueOf(i16), str2, str3, str4, str5, str6, Integer.valueOf(i17), str7, str8);
        int iIntValue = objREMOTE_CALL == null ? 0 : ((Integer) objREMOTE_CALL).intValue();
        SnsMethodCalculate.markEndTimeMs("doFavAdlanding", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return iIntValue;
    }

    @or4.m
    public int doFavAdlandingMM(long j16, String str, int i16, String str2, String str3, String str4, String str5, String str6, int i17, String str7, String str8) {
        LinkedList linkedList;
        SnsMethodCalculate.markStartTimeMs("doFavAdlandingMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        if (((i16 != 1 && i16 != 2 && i16 != 3 && i16 != 4 && i16 != 9 && i16 != 10 && i16 != 11) || x8.K0(str)) && ((i16 != 5 && i16 != 6) || j16 == -2147483648L)) {
        }
        vz1.d4 d4Var = (vz1.d4) bv4.n0.c(vz1.d4.class);
        String str9 = str6.hashCode() + "";
        String strS = nt0.w1.s();
        ((com.tencent.mm.pluginsdk.model.y1) d4Var).getClass();
        String str10 = String.format("%s#%s", str9, "");
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        bm0Var.e(strS);
        bm0Var.g(2);
        bm0Var.c(System.currentTimeMillis());
        bm0Var.d(str9 + "");
        bm0Var.i(str10);
        zk0 zk0Var = new zk0();
        zk0Var.j0(str10);
        zk0Var.B0(true);
        zk0Var.k0(5);
        zk0Var.R0(str4);
        zk0Var.p0(str5);
        zk0Var.c0(str6);
        zk0Var.A0(true);
        tl0Var.f410838f.add(zk0Var);
        lm0 lm0Var = new lm0();
        lm0Var.p(str7);
        lm0Var.i(str2);
        tl0Var.s(lm0Var);
        tl0Var.o(bm0Var);
        dl.d4 d4Var2 = doFavoriteEvent.f51437g;
        d4Var2.f212557a = tl0Var;
        d4Var2.f212561e = str4;
        d4Var2.f212559c = 5;
        d4Var2.f212564h = nt0.k2.a(str3);
        d4Var2.f212560d = str4;
        d4Var2.f212561e = str5;
        tl0 tl0Var2 = d4Var2.f212557a;
        if (tl0Var2 != null && (linkedList = tl0Var2.f410838f) != null && linkedList.size() > 0 && tl0Var2.f410838f.get(0) != null) {
            ((zk0) tl0Var2.f410838f.get(0)).c0(str6);
            ((zk0) tl0Var2.f410838f.get(0)).R0(str4);
            ((zk0) tl0Var2.f410838f.get(0)).p0(str5);
            ((zk0) tl0Var2.f410838f.get(0)).K0(str8);
        }
        if (tl0Var2 != null) {
            tl0Var2.p(str4);
            tl0Var2.e(str5);
        }
        d4Var2.f212569m = i17;
        doFavoriteEvent.e();
        int i18 = d4Var2.f212568l;
        SnsMethodCalculate.markEndTimeMs("doFavAdlandingMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return i18;
    }

    @or4.m
    public int doFavMM(Intent intent, int i16) {
        SnsMethodCalculate.markStartTimeMs("doFavMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        ((com.tencent.mm.pluginsdk.model.y1) ((vz1.d4) bv4.n0.c(vz1.d4.class))).getClass();
        com.tencent.mm.pluginsdk.model.x1.l(doFavoriteEvent, intent);
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212569m = i16;
        doFavoriteEvent.e();
        int i17 = d4Var.f212568l;
        SnsMethodCalculate.markEndTimeMs("doFavMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return i17;
    }

    public void doFavOfficialItemScene(String str, t tVar) {
        SnsMethodCalculate.markStartTimeMs("doFavOfficialItemScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "doFavOfficialItemScene with empty itemBuff, interrupted!", null);
            SnsMethodCalculate.markEndTimeMs("doFavOfficialItemScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
        REMOTE_CALL("doFavOfficialItemSceneMM", Long.valueOf(jCurrentTimeMillis), str);
        SnsMethodCalculate.markEndTimeMs("doFavOfficialItemScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void doFavOfficialItemSceneMM(long j16, String str) {
        SnsMethodCalculate.markStartTimeMs("doFavOfficialItemSceneMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        vx3.k kVar = new vx3.k(str);
        ((HashMap) this.f154224g).put(kVar, Long.valueOf(j16));
        rg0.j1.i();
        rg0.j1.n().f345592b.g(kVar);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(2874, this.f154227m);
        SnsMethodCalculate.markEndTimeMs("doFavOfficialItemSceneMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void doGetHbCoverState(String str, t tVar) {
        SnsMethodCalculate.markStartTimeMs("doGetHbCoverState", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
        REMOTE_CALL("doGetHbCoverStateMM", Long.valueOf(jCurrentTimeMillis), str);
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "doGetHbCoverState, hbCoverId=" + str, null);
        SnsMethodCalculate.markEndTimeMs("doGetHbCoverState", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void doGetHbCoverStateMM(long j16, String str) {
        SnsMethodCalculate.markStartTimeMs("doGetHbCoverStateMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        vx3.d dVar = new vx3.d(str);
        ((HashMap) this.f154224g).put(dVar, Long.valueOf(j16));
        rg0.j1.i();
        rg0.j1.n().f345592b.g(dVar);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(2944, this.f154227m);
        SnsMethodCalculate.markEndTimeMs("doGetHbCoverStateMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void doGetSmartPhoneScene(long j16, int i16, String str, String str2, int i17, String str3, t tVar) {
        SnsMethodCalculate.markStartTimeMs("doGetSmartPhoneScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
        REMOTE_CALL("doGetSmartPhoneSceneMM", Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16), Integer.valueOf(i16), str, str2, Integer.valueOf(i17), str3);
        SnsMethodCalculate.markEndTimeMs("doGetSmartPhoneScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void doGetSmartPhoneSceneMM(long j16, long j17, int i16, String str, String str2, int i17, String str3) {
        SnsMethodCalculate.markStartTimeMs("doGetSmartPhoneSceneMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        vx3.e eVar = new vx3.e(j17, i16, str, str2, i17, str3);
        ((HashMap) this.f154224g).put(eVar, Long.valueOf(j16));
        rg0.j1.i();
        rg0.j1.n().f345592b.g(eVar);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(2605, this.f154227m);
        SnsMethodCalculate.markEndTimeMs("doGetSmartPhoneSceneMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void doJumpToFinderFeedsDetailUI(String str, String str2, String str3, String str4, String str5, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("doJumpToFinderFeedsDetailUI", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            REMOTE_CALL("doJumpToFinderFeedsDetailUIMM", str, str2, str3, str4, str5, Integer.valueOf(i16), Integer.valueOf(i17));
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "doJumpToFinderFeedsDetailUI remote call has an exception!", null);
        }
        SnsMethodCalculate.markEndTimeMs("doJumpToFinderFeedsDetailUI", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void doJumpToFinderFeedsDetailUIMM(String str, String str2, String str3, String str4, String str5, int i16, int i17) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("doJumpToFinderFeedsDetailUIMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            SnsInfo snsInfoG1 = l4.ic().g1(str5);
            if (snsInfoG1 == null) {
                z16 = false;
            } else {
                z16 = (i16 == 16 ? snsInfoG1.getAtAdInfo() : snsInfoG1.getAdInfo()).preloadFinderFeed;
            }
            nr3.u4.e(com.tencent.mm.sdk.platformtools.a3.f181960a, str4, str, str2, str3, pw3.l0.u0(str5), z16, i17);
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "doJumpToFinderFeedsDetailUI call has an exception", null);
        }
        SnsMethodCalculate.markEndTimeMs("doJumpToFinderFeedsDetailUIMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public boolean doJumpToFinderProfileUI(Context context, String str, String str2, String str3, int i16) {
        Context context2;
        SnsMethodCalculate.markStartTimeMs("doJumpToFinderProfileUI", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        if (context == null) {
            try {
                com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "doJumpToFinderProfileUI, context==null", null);
                context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "doJumpToFinderProfileUI, exp=" + th6.toString(), null);
                SnsMethodCalculate.markEndTimeMs("doJumpToFinderProfileUI", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
                return false;
            }
        } else {
            context2 = context;
        }
        Intent intent = new Intent(context2, (Class<?>) SnsAdProxyUI.class);
        intent.putExtra("action_type", 4);
        boolean z16 = x8.f182599a;
        String str4 = "";
        intent.putExtra("finderUsername", str == null ? "" : str);
        intent.putExtra("uxInfo", str2 == null ? "" : str2);
        if (str3 != null) {
            str4 = str3;
        }
        intent.putExtra("snsIdStr", str4);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/sns/model/AdLandingPagesProxy", "doJumpToFinderProfileUI", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context2, "com/tencent/mm/plugin/sns/model/AdLandingPagesProxy", "doJumpToFinderProfileUI", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        SnsMethodCalculate.markEndTimeMs("doJumpToFinderProfileUI", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return true;
    }

    public void doPreloadAdCanvas(long j16, String str, String str2, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("doPreloadAdCanvas", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        REMOTE_CALL("doPreloadAdCanvasMM", Long.valueOf(j16), str, str2, Boolean.valueOf(z16));
        SnsMethodCalculate.markEndTimeMs("doPreloadAdCanvas", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void doPreloadAdCanvasMM(long j16, String str, String str2, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("doPreloadAdCanvasMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        SnsMethodCalculate.markStartTimeMs("doPreloadAdCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        mx3.o0.c(j16, z16, str, str2);
        SnsMethodCalculate.markEndTimeMs("doPreloadAdCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageResPreloader");
        SnsMethodCalculate.markEndTimeMs("doPreloadAdCanvasMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void doPreloadTextStatusResource(js3.b0 b0Var) {
        SnsMethodCalculate.markStartTimeMs("doPreloadTextStatusResource", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        REMOTE_CALL("doPreloadTextStatusResourceMM", b0Var);
        SnsMethodCalculate.markEndTimeMs("doPreloadTextStatusResource", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void doPreloadTextStatusResourceMM(js3.b0 b0Var) {
        SnsMethodCalculate.markStartTimeMs("doPreloadTextStatusResourceMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            b0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getEmoticonUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
            SnsMethodCalculate.markEndTimeMs("getEmoticonUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
            String str = b0Var.f283930z1;
            SnsMethodCalculate.markStartTimeMs("getImageUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
            SnsMethodCalculate.markEndTimeMs("getImageUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
            String str2 = b0Var.f283923s1;
            SnsMethodCalculate.markStartTimeMs("getVideoUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
            SnsMethodCalculate.markEndTimeMs("getVideoUrl", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingPageJumpTextStatusBtnInfo");
            au3.t.e(str, str2, b0Var.f283924t1);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "doPreloadTextStatusMM, exp is " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("doPreloadTextStatusResourceMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void doSearchContactMM(long j16, String str) {
        SnsMethodCalculate.markStartTimeMs("doSearchContactMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "doSearchContactMM, userName=" + str, null);
        ((y40.l) ((z40.k) bv4.n0.c(z40.k.class))).getClass();
        p53.q1 q1Var = new p53.q1(str, 1);
        ((HashMap) this.f154224g).put(q1Var, Long.valueOf(j16));
        rg0.j1.d().a(106, this.f154227m);
        rg0.j1.d().g(q1Var);
        SnsMethodCalculate.markEndTimeMs("doSearchContactMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void doSearchDynamicUpdateScene(String str, t tVar) {
        SnsMethodCalculate.markStartTimeMs("doSearchDynamicUpdateScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
        REMOTE_CALL("doSearchDynamicUpdateSceneMM", Long.valueOf(jCurrentTimeMillis), str);
        SnsMethodCalculate.markEndTimeMs("doSearchDynamicUpdateScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void doSearchDynamicUpdateSceneMM(long j16, String str) {
        SnsMethodCalculate.markStartTimeMs("doSearchDynamicUpdateSceneMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        vx3.l lVar = new vx3.l(str);
        ((HashMap) this.f154224g).put(lVar, Long.valueOf(j16));
        rg0.j1.i();
        rg0.j1.n().f345592b.g(lVar);
        rg0.j1.i();
        com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
        com.tencent.mm.modelbase.u0 u0Var = this.f154227m;
        s1Var.a(1337, u0Var);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(2721, u0Var);
        SnsMethodCalculate.markEndTimeMs("doSearchDynamicUpdateSceneMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void doTransimt(Activity activity, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        SnsMethodCalculate.markStartTimeMs("doTransimt", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Intent intent = new Intent(com.tencent.mm.sdk.platformtools.a3.f181960a, (Class<?>) SnsTransparentUI.class);
        intent.putExtra("adlandingXml", str);
        intent.putExtra("shareTitle", str2);
        intent.putExtra("shareThumbUrl", str3);
        intent.putExtra("shareDesc", str4);
        intent.putExtra("shareUrl", str5);
        intent.putExtra("statExtStr", str6);
        intent.putExtra("uxInfo", str7);
        intent.putExtra("canvasId", str8);
        intent.putExtra("op", 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/sns/model/AdLandingPagesProxy", "doTransimt", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/sns/model/AdLandingPagesProxy", "doTransimt", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        SnsMethodCalculate.markEndTimeMs("doTransimt", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void doTransimtMM(String str, String str2, String str3, String str4, String str5) {
        SnsMethodCalculate.markStartTimeMs("doTransimtMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        SnsMethodCalculate.markEndTimeMs("doTransimtMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void doUpdateUxInfoScene(String str, int i16, t tVar) {
        SnsMethodCalculate.markStartTimeMs("doUpdateUxInfoScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
        REMOTE_CALL("doUpdateUxInfoSceneMM", Long.valueOf(jCurrentTimeMillis), str, Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("doUpdateUxInfoScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void doUpdateUxInfoSceneMM(long j16, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("doUpdateUxInfoSceneMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        vx3.n nVar = new vx3.n(str, i16);
        ((HashMap) this.f154224g).put(nVar, Long.valueOf(j16));
        rg0.j1.i();
        rg0.j1.n().f345592b.g(nVar);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(2883, this.f154227m);
        SnsMethodCalculate.markEndTimeMs("doUpdateUxInfoSceneMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void downloadLandingPageVideo(String str, String str2, String str3, int i16, boolean z16, int i17, boolean z17, dm.m mVar) {
        SnsMethodCalculate.markStartTimeMs("downloadLandingPageVideo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        if (x8.N0(str, str2, str3)) {
            if (mVar != null) {
                mVar.e(str, -1, null);
            }
            SnsMethodCalculate.markEndTimeMs("downloadLandingPageVideo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.y(j61.h0.CTRL_INDEX, 20);
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("sns_ad_download_resource_preferences", 0);
        boolean z18 = sharedPreferences.getBoolean(str, false);
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "downloadLandingPageVideo, mediaId is %s, finish is %s, isPreload=%s", str, Boolean.valueOf(z18), String.valueOf(z16));
        if (com.tencent.mm.vfs.w6.k(str3)) {
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "downloadLandingPageVideo, %s is already download, and finished is %s", str, Boolean.valueOf(z18));
            if (z18) {
                g0Var.y(j61.h0.CTRL_INDEX, 21);
                mVar.e(str, 0, null);
                SnsMethodCalculate.markEndTimeMs("downloadLandingPageVideo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
                return;
            }
            g0Var.y(j61.h0.CTRL_INDEX, 22);
        } else if (z18) {
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "downloadLandingPageVideo, %s last download file was deleted, and finished is %s", str, Boolean.valueOf(z18));
            g0Var.y(j61.h0.CTRL_INDEX, 23);
            sharedPreferences.edit().putBoolean(str, false).commit();
        } else {
            g0Var.y(j61.h0.CTRL_INDEX, 24);
        }
        Map map = this.f154231q;
        if (z16 && ((HashMap) map).containsKey(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "downloadLandingPageVideo, %s, %s is already in downloading, preload=true", str2, str);
            SnsMethodCalculate.markEndTimeMs("downloadLandingPageVideo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        } else {
            if (mVar != null) {
                ((HashMap) map).put(str, mVar);
            }
            REMOTE_CALL("downloadLandingPageVideoMM", str, str2, str3, Integer.valueOf(i16), Boolean.valueOf(z16), Integer.valueOf(i17), Boolean.valueOf(z17));
            SnsMethodCalculate.markEndTimeMs("downloadLandingPageVideo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        }
    }

    @or4.m
    public void downloadLandingPageVideoMM(String str, String str2, String str3, int i16, boolean z16, int i17, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("downloadLandingPageVideoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "add online video task [%s] url[%s] path[%s]", str, str2, str3);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(j61.h0.CTRL_INDEX, 25);
        com.tencent.mm.sdk.platformtools.x3.h(new i(this, str, str2, str3, i16, z16, i17, z17));
        SnsMethodCalculate.markEndTimeMs("downloadLandingPageVideoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void downloadLandingPagesCDNFile(String str, String str2, String str3, int i16, r90.s3 s3Var) {
        SnsMethodCalculate.markStartTimeMs("downloadLandingPagesCDNFile", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        if (x8.K0(str) || x8.K0(str2) || x8.K0(str3)) {
            if (s3Var != null) {
                s3Var.d();
            }
            return;
        }
        if (s3Var != null) {
            synchronized (this.f154230p) {
                try {
                    if (!((HashMap) this.f154230p).containsKey(str2)) {
                        ((HashMap) this.f154230p).put(str2, new ArrayList());
                    }
                    List list = (List) ((HashMap) this.f154230p).get(str2);
                    if (list != null) {
                        list.add(s3Var);
                    }
                } finally {
                    SnsMethodCalculate.markEndTimeMs("downloadLandingPagesCDNFile", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
                }
            }
        }
        REMOTE_CALL("downloadLandingPagesCDNFileMM", str, str2, str3, Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("downloadLandingPagesCDNFile", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void downloadLandingPagesCDNFileMM(String str, String str2, String str3, int i16) {
        SnsMethodCalculate.markStartTimeMs("downloadLandingPagesCDNFileMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        if (i16 == 0) {
            downloadLandingPagesImageMMImpl(str, str2, str3);
        } else if (i16 == 1) {
            downloadLandingPagesSightMMImpl(str, str2, str3);
        }
        SnsMethodCalculate.markEndTimeMs("downloadLandingPagesCDNFileMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void downloadLandingPagesImageMMImpl(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("downloadLandingPagesImageMMImpl", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "downloadLandingPagesImageMMImpl, mediaId=" + str2, null);
        q84 q84VarG = tv0.y.g(str2, 2, str3, str3, 1, 1, "");
        pw3.q0 q0Var = new pw3.q0(q84VarG);
        q0Var.d(3);
        q0Var.e(q84VarG.f408099d);
        com.tencent.mm.sdk.platformtools.x3.h(new f(this, q84VarG, q0Var, str, str2));
        SnsMethodCalculate.markEndTimeMs("downloadLandingPagesImageMMImpl", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void downloadLandingPagesSightMMImpl(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("downloadLandingPagesSightMMImpl", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "downloadLandingPagesSightMMImpl, mediaId=" + str2, null);
        q84 q84VarG = tv0.y.g(str2, 6, str3, str3, 1, 1, "");
        q84VarG.N = true;
        com.tencent.mm.sdk.platformtools.x3.h(new g(this, q84VarG, str, str2));
        SnsMethodCalculate.markEndTimeMs("downloadLandingPagesSightMMImpl", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void downloadPagFile(String str) {
        SnsMethodCalculate.markStartTimeMs("downloadPagFile", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        REMOTE_CALL("downloadPagFileMM", str);
        SnsMethodCalculate.markEndTimeMs("downloadPagFile", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public boolean downloadPagFileMM(String str) {
        SnsMethodCalculate.markStartTimeMs("downloadPagFileMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.l0.a(str);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "downloadPagFileMM exp=" + Log.getStackTraceString(th6), null);
        }
        SnsMethodCalculate.markEndTimeMs("downloadPagFileMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return false;
    }

    @or4.l
    public void failed(long j16) {
        SnsMethodCalculate.markStartTimeMs(StateEvent.ProcessResult.FAILED, "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        ConcurrentHashMap concurrentHashMap = this.f154228n;
        Iterator it = ((ArrayList) concurrentHashMap.get(Long.valueOf(j16))).iterator();
        while (it.hasNext()) {
            n nVar = (n) it.next();
            if (nVar != null) {
                SnsMethodCalculate.markStartTimeMs(StateEvent.ProcessResult.FAILED, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$MyDownloadCallback");
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.s4 s4Var = ((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z3) nVar).f156142a;
                int i16 = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.u4.T(s4Var.f155749r).O1;
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.u4.S(s4Var.f155749r).k(8);
                SnsMethodCalculate.markEndTimeMs(StateEvent.ProcessResult.FAILED, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$MyDownloadCallback");
            }
        }
        concurrentHashMap.remove(Long.valueOf(j16));
        SnsMethodCalculate.markEndTimeMs(StateEvent.ProcessResult.FAILED, "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void favEditTag() {
        SnsMethodCalculate.markStartTimeMs("favEditTag", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        REMOTE_CALL("favEditTagMM", new Object[0]);
        SnsMethodCalculate.markEndTimeMs("favEditTag", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void favEditTagMM() {
        SnsMethodCalculate.markStartTimeMs("favEditTagMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        favoriteOperationEvent.f51591g.f212390a = 35;
        favoriteOperationEvent.e();
        SnsMethodCalculate.markEndTimeMs("favEditTagMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void fetchQRCodeInfo(int i16, String str, t tVar) {
        SnsMethodCalculate.markStartTimeMs("fetchQRCodeInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
        REMOTE_CALL("fetchQRCodeInfoMM", Long.valueOf(jCurrentTimeMillis), Integer.valueOf(i16), str);
        SnsMethodCalculate.markEndTimeMs("fetchQRCodeInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void fetchQRCodeInfoMM(long j16, int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("fetchQRCodeInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        ((rd5.t0) rd5.t0.f344539d).g(new k(this, i16, str, j16));
        SnsMethodCalculate.markEndTimeMs("fetchQRCodeInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void geoLocation(String str, t tVar) {
        SnsMethodCalculate.markStartTimeMs("geoLocation", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
            REMOTE_CALL("geoLocationMM", Long.valueOf(jCurrentTimeMillis), str);
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "geoLocation catch one exception", null);
        }
        SnsMethodCalculate.markEndTimeMs("geoLocation", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void geoLocationMM(long j16, String str) {
        vs3.f fVar;
        SnsMethodCalculate.markStartTimeMs("geoLocationMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            SnsMethodCalculate.markStartTimeMs("makeRequester", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoServerRequester");
            if (j16 <= 0) {
                SnsMethodCalculate.markEndTimeMs("makeRequester", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoServerRequester");
                fVar = null;
            } else {
                try {
                    fVar = new vs3.f(this, "onGeoLocation", j16);
                } catch (Throwable unused) {
                    com.tencent.mm.sdk.platformtools.m2.e("GeoServerRequester", "there is something wrong in makeRequester", null);
                    fVar = null;
                }
                SnsMethodCalculate.markEndTimeMs("makeRequester", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoServerRequester");
            }
            if (fVar != null) {
                SnsMethodCalculate.markStartTimeMs("request", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoServerRequester");
                try {
                    SnsMethodCalculate.markStartTimeMs("requestGeo", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoServerRequester");
                    boolean zEqualsIgnoreCase = "GCJ02".equalsIgnoreCase(str);
                    ru0.e eVar = fVar.f385904g;
                    if (zEqualsIgnoreCase) {
                        ((ru0.p) eVar).h(fVar, false);
                    } else {
                        ((ru0.p) eVar).i(fVar, false);
                    }
                    com.tencent.mm.plugin.report.service.c1.e(12, 10);
                    SnsMethodCalculate.markEndTimeMs("requestGeo", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoServerRequester");
                } catch (Throwable unused2) {
                    com.tencent.mm.sdk.platformtools.m2.e("GeoServerRequester", "there is something wrong in request", null);
                }
                SnsMethodCalculate.markEndTimeMs("request", "com.tencent.mm.plugin.sns.ad.landingpage.helper.geo.GeoServerRequester");
            }
        } catch (Throwable unused3) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "geoLocationMM catch one exception", null);
        }
        SnsMethodCalculate.markEndTimeMs("geoLocationMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public String getAccSnsPath() {
        SnsMethodCalculate.markStartTimeMs("getAccSnsPath", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        String str = (String) REMOTE_CALL("getAccSnsPathMM", new Object[0]);
        SnsMethodCalculate.markEndTimeMs("getAccSnsPath", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return str;
    }

    @or4.m
    public String getAccSnsPathMM() {
        SnsMethodCalculate.markStartTimeMs("getAccSnsPathMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        String strGa = l4.ga();
        SnsMethodCalculate.markEndTimeMs("getAccSnsPathMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return strGa;
    }

    public void getAdFinderContact(String str, t tVar) {
        SnsMethodCalculate.markStartTimeMs("getAdFinderContact", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
        REMOTE_CALL("getAdFinderContactMM", Long.valueOf(jCurrentTimeMillis), str);
        SnsMethodCalculate.markEndTimeMs("getAdFinderContact", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void getAdFinderContactMM(long j16, String str) {
        SnsMethodCalculate.markStartTimeMs("getAdFinderContactMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        ((com.tencent.mm.plugin.finder.service.t1) ((pp2.i5) bv4.n0.c(pp2.i5.class))).ya(str, new a(this, j16), 4);
        SnsMethodCalculate.markEndTimeMs("getAdFinderContactMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public String getAdValue(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getAdValue", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        if (TextUtils.isEmpty(str2)) {
            SnsMethodCalculate.markEndTimeMs("getAdValue", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return "";
        }
        try {
            Object objREMOTE_CALL = REMOTE_CALL("getAdValueMM", str, str2);
            if (objREMOTE_CALL instanceof String) {
                String str3 = (String) objREMOTE_CALL;
                SnsMethodCalculate.markEndTimeMs("getAdValue", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
                return str3;
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "getAdValue exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("getAdValue", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return "";
    }

    @or4.m
    public String getAdValueMM(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getAdValueMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            String strD = rq3.o.d(str, str2);
            SnsMethodCalculate.markEndTimeMs("getAdValueMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return strD;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "getAdValueMM exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("getAdValueMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return "";
        }
    }

    public int getAdVoteIndex(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("getAdVoteIndex", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        int iIntValue = ((Integer) REMOTE_CALL("getAdVoteIndexMM", str, str2, str3)).intValue();
        SnsMethodCalculate.markEndTimeMs("getAdVoteIndex", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return iIntValue;
    }

    @or4.m
    public int getAdVoteIndexMM(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("getAdVoteIndexMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        int iC = com.tencent.mm.plugin.sns.storage.r2.c(str, str2, str3);
        SnsMethodCalculate.markEndTimeMs("getAdVoteIndexMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return iC;
    }

    public String getAdVoteInfo(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("getAdVoteInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        String str4 = (String) REMOTE_CALL("getAdVoteInfoMM", str, str2, str3);
        SnsMethodCalculate.markEndTimeMs("getAdVoteInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return str4;
    }

    @or4.m
    public String getAdVoteInfoMM(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("getAdVoteInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        String strD = com.tencent.mm.plugin.sns.storage.r2.d(str, str2, str3);
        SnsMethodCalculate.markEndTimeMs("getAdVoteInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return strD;
    }

    public String getAdWuid() {
        SnsMethodCalculate.markStartTimeMs("getAdWuid", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("getAdWuidMM", new Object[0]);
        String str = objREMOTE_CALL == null ? "" : (String) objREMOTE_CALL;
        SnsMethodCalculate.markEndTimeMs("getAdWuid", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return str;
    }

    @or4.m
    public String getAdWuidMM() {
        SnsMethodCalculate.markStartTimeMs("getAdWuidMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        String strC = qu3.x0.c();
        SnsMethodCalculate.markEndTimeMs("getAdWuidMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return strC;
    }

    public Bitmap getAvatarByUserName(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getAvatarByUserName", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("getAvatarByUserNameMM", str, Boolean.valueOf(z16));
        if (!(objREMOTE_CALL instanceof Bitmap)) {
            SnsMethodCalculate.markEndTimeMs("getAvatarByUserName", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return null;
        }
        Bitmap bitmap = (Bitmap) objREMOTE_CALL;
        SnsMethodCalculate.markEndTimeMs("getAvatarByUserName", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return bitmap;
    }

    @or4.m
    public Bitmap getAvatarByUserNameMM(String str, boolean z16) {
        String str2;
        zq4.f fVarA;
        Bitmap bitmapDa;
        SnsMethodCalculate.markStartTimeMs("getAvatarByUserNameMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            str2 = str + "-1.0";
            fVarA = zq4.e.a();
            bitmapDa = fVarA != null ? ((x03.m0) zq4.e.a()).da(str2) : null;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "getAvatarByUserNameMM name=" + str + ", exp=" + Log.getStackTraceString(th6), null);
        }
        if (bitmapDa != null && !bitmapDa.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "getAvatarByUserNameMM, useCache, name=" + str, null);
            SnsMethodCalculate.markEndTimeMs("getAvatarByUserNameMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return bitmapDa;
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).getClass();
        com.tencent.mm.pluginsdk.ui.p1 p1VarC = com.tencent.mm.pluginsdk.ui.u.c();
        if (p1VarC != null) {
            bitmapDa = p1VarC.loadBitmap(str);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "getAvatarByUserNameMM, loader==null", null);
        }
        if (bitmapDa != null) {
            Bitmap bitmapO0 = com.tencent.mm.sdk.platformtools.x.o0(bitmapDa, false, bitmapDa.getWidth() * 1.0f);
            if (fVarA != null) {
                ((x03.m0) fVarA).fa(str2, bitmapO0);
            }
            if (bitmapO0 != null && !bitmapO0.isRecycled()) {
                SnsMethodCalculate.markEndTimeMs("getAvatarByUserNameMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
                return bitmapO0;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "getAvatarByUserNameMM, loader return null", null);
        }
        SnsMethodCalculate.markEndTimeMs("getAvatarByUserNameMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return null;
    }

    public void getBtnPersonalWxUserName(String str, String str2, t tVar) {
        SnsMethodCalculate.markStartTimeMs("getBtnPersonalWxUserName", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
        REMOTE_CALL("getBtnPersonalWxUserNameMM", Long.valueOf(jCurrentTimeMillis), str, str2);
        SnsMethodCalculate.markEndTimeMs("getBtnPersonalWxUserName", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void getBtnPersonalWxUserNameMM(long j16, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("getBtnPersonalWxUserNameMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        vx3.c cVar = new vx3.c(str, str2);
        rg0.j1.i();
        rg0.j1.n().f345592b.g(cVar);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(4353, new d(this, j16));
        SnsMethodCalculate.markEndTimeMs("getBtnPersonalWxUserNameMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public Object getCfg(int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("getCfg", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("getCfgMM", Integer.valueOf(i16), obj);
        if (objREMOTE_CALL != null) {
            obj = objREMOTE_CALL;
        }
        SnsMethodCalculate.markEndTimeMs("getCfg", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return obj;
    }

    @or4.m
    public Object getCfgMM(int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("getCfgMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        rg0.j1.i();
        Object objL = rg0.j1.u().d().l(i16, obj);
        SnsMethodCalculate.markEndTimeMs("getCfgMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return objL;
    }

    public String getDisplayName(String str) {
        SnsMethodCalculate.markStartTimeMs("getDisplayName", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("getDisplayNameMM", str);
        String str2 = objREMOTE_CALL == null ? "" : (String) objREMOTE_CALL;
        SnsMethodCalculate.markEndTimeMs("getDisplayName", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return str2;
    }

    @or4.m
    public String getDisplayNameMM(String str) {
        String strL2 = "";
        SnsMethodCalculate.markStartTimeMs("getDisplayNameMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            rg0.j1.i();
            com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
            com.tencent.mm.storage.d3 d3VarF0 = o3VarFa == null ? null : o3VarFa.f0(str);
            if (d3VarF0 != null) {
                strL2 = d3VarF0.l2();
            }
            SnsMethodCalculate.markEndTimeMs("getDisplayNameMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return strL2;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "getDisplayNameMM, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("getDisplayNameMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return "";
        }
    }

    public void getOpenSdkAppInfo(String str, t tVar) {
        SnsMethodCalculate.markStartTimeMs("getOpenSdkAppInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "getOpenSdkAppInfo, appId=" + str, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
        REMOTE_CALL("getOpenSdkAppInfoMM", str, Long.valueOf(jCurrentTimeMillis));
        SnsMethodCalculate.markEndTimeMs("getOpenSdkAppInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void getOpenSdkAppInfoMM(String str, long j16) {
        SnsMethodCalculate.markStartTimeMs("getOpenSdkAppInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        ((rd5.t0) rd5.t0.f344539d).g(new m(this, str, j16));
        SnsMethodCalculate.markEndTimeMs("getOpenSdkAppInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public String getPhoneNumber() {
        SnsMethodCalculate.markStartTimeMs("getPhoneNumber", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("getPhoneNumberMM", new Object[0]);
        if (!(objREMOTE_CALL instanceof String)) {
            SnsMethodCalculate.markEndTimeMs("getPhoneNumber", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return "";
        }
        String str = (String) objREMOTE_CALL;
        SnsMethodCalculate.markEndTimeMs("getPhoneNumber", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return str;
    }

    @or4.m
    public String getPhoneNumberMM() {
        String str;
        SnsMethodCalculate.markStartTimeMs("getPhoneNumberMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            str = (String) rg0.j1.u().d().l(6, null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "getPhoneNumberMM exp=" + Log.getStackTraceString(th6), null);
            str = "";
        }
        SnsMethodCalculate.markEndTimeMs("getPhoneNumberMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return str;
    }

    public or4.k getRemoteServiceProxy() {
        SnsMethodCalculate.markStartTimeMs("getRemoteServiceProxy", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        SnsMethodCalculate.markEndTimeMs("getRemoteServiceProxy", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return this.f154225h;
    }

    public String getSelfNickName() {
        SnsMethodCalculate.markStartTimeMs("getSelfNickName", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("getSelfNickNameMM", new Object[0]);
        String str = objREMOTE_CALL == null ? "" : (String) objREMOTE_CALL;
        SnsMethodCalculate.markEndTimeMs("getSelfNickName", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return str;
    }

    @or4.m
    public String getSelfNickNameMM() {
        SnsMethodCalculate.markStartTimeMs("getSelfNickNameMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            String strM = nt0.w1.m();
            SnsMethodCalculate.markEndTimeMs("getSelfNickNameMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return strM;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "getSelfNickNameMM, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("getSelfNickNameMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return "";
        }
    }

    public String getSelfUserName() {
        SnsMethodCalculate.markStartTimeMs("getSelfUserName", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("getSelfUserNameMM", new Object[0]);
        String str = objREMOTE_CALL == null ? "" : (String) objREMOTE_CALL;
        SnsMethodCalculate.markEndTimeMs("getSelfUserName", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return str;
    }

    @or4.m
    public String getSelfUserNameMM() {
        SnsMethodCalculate.markStartTimeMs("getSelfUserNameMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            String strS = nt0.w1.s();
            SnsMethodCalculate.markEndTimeMs("getSelfUserNameMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return strS;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "getSelfUserNameMM, exp=" + th6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("getSelfUserNameMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return "";
        }
    }

    public String getSnsAdCanvasExtXml(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsAdCanvasExtXml", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        String str2 = (String) REMOTE_CALL("getSnsAdCanvasExtXmlMM", str);
        SnsMethodCalculate.markEndTimeMs("getSnsAdCanvasExtXml", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return str2;
    }

    @or4.m
    public String getSnsAdCanvasExtXmlMM(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsAdCanvasExtXmlMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        SnsInfo snsInfoG1 = l4.ic().g1(str);
        if (snsInfoG1 == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsAdCanvasExtXmlMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return "";
        }
        String str2 = snsInfoG1.getAdInfo().adCanvasExtXml;
        SnsMethodCalculate.markEndTimeMs("getSnsAdCanvasExtXmlMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return str2;
    }

    public int getSnsAdType(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsAdType", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("getSnsAdTypeMM", str);
        if (!(objREMOTE_CALL instanceof Number)) {
            SnsMethodCalculate.markEndTimeMs("getSnsAdType", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return 0;
        }
        int iIntValue = ((Number) objREMOTE_CALL).intValue();
        SnsMethodCalculate.markEndTimeMs("getSnsAdType", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return iIntValue;
    }

    @or4.m
    public int getSnsAdTypeMM(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsAdTypeMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        SnsInfo snsInfoG1 = l4.ic().g1(str);
        if (snsInfoG1 == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsAdTypeMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return 0;
        }
        int adType = snsInfoG1.getAdType();
        SnsMethodCalculate.markEndTimeMs("getSnsAdTypeMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return adType;
    }

    public String getSnsAid(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsAid", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        String str2 = (String) REMOTE_CALL("getSnsAidMM", str);
        SnsMethodCalculate.markEndTimeMs("getSnsAid", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return str2;
    }

    @or4.m
    public String getSnsAidMM(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsAidMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        SnsInfo snsInfoG1 = l4.ic().g1(str);
        if (snsInfoG1 == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsAidMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return "";
        }
        String aid = snsInfoG1.getAid();
        SnsMethodCalculate.markEndTimeMs("getSnsAidMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return aid;
    }

    public SnsInfo getSnsInfo(String str) {
        Bundle bundle;
        SnsMethodCalculate.markStartTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Bundle bundle2 = null;
        try {
            bundle = (Bundle) REMOTE_CALL("getSnsInfoMM", str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("AdLandingPagesProxy", e16, "", new Object[0]);
        }
        if (bundle == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return null;
        }
        bundle2 = bundle;
        SnsInfo snsInfo = new SnsInfo();
        snsInfo.readFromBundle(bundle2);
        SnsMethodCalculate.markEndTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return snsInfo;
    }

    @or4.m
    public Bundle getSnsInfoMM(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        SnsInfo snsInfoG1 = l4.ic().g1(str);
        if (snsInfoG1 == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return null;
        }
        Bundle bundleWriteToBundle = snsInfoG1.writeToBundle();
        SnsMethodCalculate.markEndTimeMs("getSnsInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return bundleWriteToBundle;
    }

    public String getSnsStatExtBySnsId(long j16) {
        SnsMethodCalculate.markStartTimeMs("getSnsStatExtBySnsId", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        String str = (String) REMOTE_CALL("getSnsStatExtBySnsIdMM", Long.valueOf(j16));
        SnsMethodCalculate.markEndTimeMs("getSnsStatExtBySnsId", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return str;
    }

    @or4.m
    public String getSnsStatExtBySnsIdMM(long j16) {
        String strD;
        SnsMethodCalculate.markStartTimeMs("getSnsStatExtBySnsIdMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        SnsMethodCalculate.markStartTimeMs("getSnsStatExtBySnsId", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
        AdSnsInfo adSnsInfoX0 = l4.Ba().x0(j16);
        if (adSnsInfoX0 != null) {
            strD = mt3.p0.d(adSnsInfoX0.getTimeLine());
            SnsMethodCalculate.markEndTimeMs("getSnsStatExtBySnsId", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
        } else {
            SnsMethodCalculate.markEndTimeMs("getSnsStatExtBySnsId", "com.tencent.mm.plugin.sns.ad.model.SnsAdExtUtil");
            strD = "";
        }
        SnsMethodCalculate.markEndTimeMs("getSnsStatExtBySnsIdMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return strD;
    }

    public String getSnsTraceid(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsTraceid", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        String str2 = (String) REMOTE_CALL("getSnsTraceidMM", str);
        SnsMethodCalculate.markEndTimeMs("getSnsTraceid", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return str2;
    }

    @or4.m
    public String getSnsTraceidMM(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsTraceidMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        SnsInfo snsInfoG1 = l4.ic().g1(str);
        if (snsInfoG1 == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsTraceidMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return "";
        }
        String traceid = snsInfoG1.getTraceid();
        SnsMethodCalculate.markEndTimeMs("getSnsTraceidMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return traceid;
    }

    public String getSnsUxInfo(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsUxInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        String str2 = (String) REMOTE_CALL("getSnsUxInfoMM", str);
        SnsMethodCalculate.markEndTimeMs("getSnsUxInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return str2;
    }

    @or4.m
    public String getSnsUxInfoMM(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsUxInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        SnsInfo snsInfoG1 = l4.ic().g1(str);
        if (snsInfoG1 == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsUxInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return "";
        }
        String uxinfo = snsInfoG1.getUxinfo();
        SnsMethodCalculate.markEndTimeMs("getSnsUxInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return uxinfo;
    }

    public int getSyncServerTimeSecond() {
        SnsMethodCalculate.markStartTimeMs("getSyncServerTimeSecond", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("getSyncServerTimeSecondMM", new Object[0]);
        if (objREMOTE_CALL instanceof Integer) {
            int iIntValue = ((Integer) objREMOTE_CALL).intValue();
            SnsMethodCalculate.markEndTimeMs("getSyncServerTimeSecond", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return iIntValue;
        }
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        SnsMethodCalculate.markEndTimeMs("getSyncServerTimeSecond", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return iCurrentTimeMillis;
    }

    @or4.m
    public int getSyncServerTimeSecondMM() {
        SnsMethodCalculate.markStartTimeMs("getSyncServerTimeSecondMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            int iE = kc.e();
            SnsMethodCalculate.markEndTimeMs("getSyncServerTimeSecondMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return iE;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "getSyncServerTimeSecondMM, exp=" + th6.toString(), null);
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            SnsMethodCalculate.markEndTimeMs("getSyncServerTimeSecondMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return iCurrentTimeMillis;
        }
    }

    public int getTaskProgress(String str) {
        SnsMethodCalculate.markStartTimeMs("getTaskProgress", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("getTaskProgressMM", str);
        int iIntValue = objREMOTE_CALL == null ? -1 : ((Integer) objREMOTE_CALL).intValue();
        SnsMethodCalculate.markEndTimeMs("getTaskProgress", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return iIntValue;
    }

    @or4.m
    public int getTaskProgressMM(String str) {
        SnsMethodCalculate.markStartTimeMs("getTaskProgressMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        int i16 = mx3.k.g().i(str);
        SnsMethodCalculate.markEndTimeMs("getTaskProgressMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return i16;
    }

    public long getTwistAdCard(String str, String str2, int i16, String str3, String str4, String str5, t tVar) {
        SnsMethodCalculate.markStartTimeMs("getTwistAdCard", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
        REMOTE_CALL("getTwistAdCardMM", Long.valueOf(jCurrentTimeMillis), str, str2, Integer.valueOf(i16), str3, str4, str5);
        SnsMethodCalculate.markEndTimeMs("getTwistAdCard", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return jCurrentTimeMillis;
    }

    @or4.m
    public void getTwistAdCardMM(long j16, String str, String str2, int i16, String str3, String str4, String str5) {
        SnsMethodCalculate.markStartTimeMs("getTwistAdCardMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        vx3.f fVar = new vx3.f(str, str2, i16, str3, str4, str5);
        ((HashMap) this.f154224g).put(fVar, Long.valueOf(j16));
        rg0.j1.i();
        rg0.j1.n().f345592b.g(fVar);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(4729, this.f154227m);
        SnsMethodCalculate.markEndTimeMs("getTwistAdCardMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void getTwistAdCardStatus(String str, int i16, String str2, String str3, String str4, int i17, t tVar) {
        SnsMethodCalculate.markStartTimeMs("getTwistAdCardStatus", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
        REMOTE_CALL("getTwistAdCardStatusMM", Long.valueOf(jCurrentTimeMillis), str, Integer.valueOf(i16), str2, str3, str4, Integer.valueOf(i17));
        SnsMethodCalculate.markEndTimeMs("getTwistAdCardStatus", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void getTwistAdCardStatusMM(long j16, String str, int i16, String str2, String str3, String str4, int i17) {
        SnsMethodCalculate.markStartTimeMs("getTwistAdCardStatusMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        vx3.g gVar = new vx3.g(str, i16, str2, str3, str4, i17);
        ((HashMap) this.f154224g).put(gVar, Long.valueOf(j16));
        rg0.j1.i();
        rg0.j1.n().f345592b.g(gVar);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(4689, this.f154227m);
        SnsMethodCalculate.markEndTimeMs("getTwistAdCardStatusMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public String getUin() {
        SnsMethodCalculate.markStartTimeMs("getUin", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("getUinMM", new Object[0]);
        String str = objREMOTE_CALL == null ? "" : (String) objREMOTE_CALL;
        SnsMethodCalculate.markEndTimeMs("getUin", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return str;
    }

    @or4.m
    public String getUinMM() {
        SnsMethodCalculate.markStartTimeMs("getUinMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        String strJ = rg0.j1.b().j();
        SnsMethodCalculate.markEndTimeMs("getUinMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return strJ;
    }

    public boolean installApp(Context context, String str, String str2, String str3, String str4, int i16, String str5) {
        SnsMethodCalculate.markStartTimeMs("installApp", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("installAppMM", str, str2, str3, str4, Integer.valueOf(i16), str5);
        boolean zBooleanValue = objREMOTE_CALL == null ? false : ((Boolean) objREMOTE_CALL).booleanValue();
        SnsMethodCalculate.markEndTimeMs("installApp", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return zBooleanValue;
    }

    @or4.m
    public boolean installAppMM(String str, String str2, String str3, String str4, int i16, String str5) {
        SnsMethodCalculate.markStartTimeMs("installAppMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        boolean zJ = mx3.k.g().j(com.tencent.mm.sdk.platformtools.a3.f181960a, str, str2, new o(this, str, str2, false, 1, i16), str5);
        SnsMethodCalculate.markEndTimeMs("installAppMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return zJ;
    }

    @or4.l
    public boolean isApkExist(String str) {
        SnsMethodCalculate.markStartTimeMs("isApkExist", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("isApkExistMM", str);
        boolean zBooleanValue = objREMOTE_CALL == null ? false : ((Boolean) objREMOTE_CALL).booleanValue();
        SnsMethodCalculate.markEndTimeMs("isApkExist", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return zBooleanValue;
    }

    @or4.m
    public boolean isApkExistMM(String str) {
        SnsMethodCalculate.markStartTimeMs("isApkExistMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        boolean zK = mx3.k.g().k(str);
        SnsMethodCalculate.markEndTimeMs("isApkExistMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return zK;
    }

    public int isAutoAdDownload() {
        SnsMethodCalculate.markStartTimeMs("isAutoAdDownload", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("isAutoAdDownloadMM", new Object[0]);
        int iIntValue = objREMOTE_CALL != null ? ((Integer) objREMOTE_CALL).intValue() : 0;
        SnsMethodCalculate.markEndTimeMs("isAutoAdDownload", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return iIntValue;
    }

    @or4.m
    public int isAutoAdDownloadMM() {
        SnsMethodCalculate.markStartTimeMs("isAutoAdDownloadMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        i1 i1VarNa = l4.Na();
        i1VarNa.getClass();
        SnsMethodCalculate.markStartTimeMs("isAutoAdDownload", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        int iV = i1VarNa.v(null);
        SnsMethodCalculate.markEndTimeMs("isAutoAdDownload", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
        SnsMethodCalculate.markEndTimeMs("isAutoAdDownloadMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return iV;
    }

    public boolean isBrandAdded(String str) {
        SnsMethodCalculate.markStartTimeMs("isBrandAdded", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("selectBrandAdd", str);
        if (!(objREMOTE_CALL instanceof Boolean)) {
            SnsMethodCalculate.markEndTimeMs("isBrandAdded", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return false;
        }
        boolean zBooleanValue = ((Boolean) objREMOTE_CALL).booleanValue();
        SnsMethodCalculate.markEndTimeMs("isBrandAdded", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return zBooleanValue;
    }

    public boolean isConnected() {
        SnsMethodCalculate.markStartTimeMs("isConnected", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        or4.k kVar = this.f154225h;
        boolean zC = kVar == null ? false : kVar.c();
        SnsMethodCalculate.markEndTimeMs("isConnected", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return zC;
    }

    public boolean isDownloading(String str) {
        SnsMethodCalculate.markStartTimeMs("isDownloading", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("isDownloadingMM", str);
        boolean zBooleanValue = objREMOTE_CALL == null ? false : ((Boolean) objREMOTE_CALL).booleanValue();
        SnsMethodCalculate.markEndTimeMs("isDownloading", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return zBooleanValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    @or4.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean isDownloadingMM(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "isDownloadingMM"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            mx3.k r2 = mx3.k.g()
            r2.getClass()
            java.lang.String r2 = "isDownloading"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            java.lang.Class<hx.v1> r4 = hx.v1.class
            bv4.m r4 = bv4.n0.c(r4)
            hx.v1 r4 = (hx.v1) r4
            gx.v1 r4 = (gx.v1) r4
            r4.getClass()
            com.tencent.mm.plugin.downloader.model.r0 r4 = com.tencent.mm.plugin.downloader.model.r0.i()
            com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo r6 = r4.q(r6)
            if (r6 == 0) goto L32
            int r6 = r6.f91602f
            r4 = 1
            if (r6 != r4) goto L32
            goto L33
        L32:
            r4 = 0
        L33:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.AdLandingPagesProxy.isDownloadingMM(java.lang.String):boolean");
    }

    public boolean isFreeSimCard() {
        SnsMethodCalculate.markStartTimeMs("isFreeSimCard", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("isFreeSimCardMM", new Object[0]);
        if (!(objREMOTE_CALL instanceof Boolean)) {
            SnsMethodCalculate.markEndTimeMs("isFreeSimCard", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return false;
        }
        boolean zBooleanValue = ((Boolean) objREMOTE_CALL).booleanValue();
        SnsMethodCalculate.markEndTimeMs("isFreeSimCard", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return zBooleanValue;
    }

    @or4.m
    public boolean isFreeSimCardMM() {
        SnsMethodCalculate.markStartTimeMs("isFreeSimCardMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        int iFa = ((d63.n) ((c63.f) bv4.n0.c(c63.f.class))).fa();
        boolean z16 = iFa == 3 || iFa == 4 || iFa == 5;
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "isFreeSimCard, simType=" + iFa + ", isFree=" + z16, null);
        SnsMethodCalculate.markEndTimeMs("isFreeSimCardMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return z16;
    }

    public String isFriend(String str) {
        SnsMethodCalculate.markStartTimeMs("isFriend", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("isFriendMM", str);
        if (!(objREMOTE_CALL instanceof String)) {
            SnsMethodCalculate.markEndTimeMs("isFriend", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return "";
        }
        String str2 = (String) objREMOTE_CALL;
        SnsMethodCalculate.markEndTimeMs("isFriend", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return str2;
    }

    @or4.m
    public String isFriendMM(String str) {
        SnsMethodCalculate.markStartTimeMs("isFriendMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            String strGa = ((vx2.q) ((wx2.e) bv4.n0.c(wx2.e.class))).ga(str, 2);
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "isFriendMM, hashName=" + str + ", userName=" + strGa, null);
            if (!TextUtils.isEmpty(strGa)) {
                str = strGa;
            }
            if (!TextUtils.isEmpty(str)) {
                rg0.j1.i();
                com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
                if (o3VarFa != null) {
                    boolean zH = o3VarFa.h(str);
                    com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "userName=" + str + ", isFriend=" + zH, null);
                    if (zH) {
                        SnsMethodCalculate.markEndTimeMs("isFriendMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
                        return str;
                    }
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "isFriendMM exp=" + Log.getStackTraceString(th6), null);
        }
        SnsMethodCalculate.markEndTimeMs("isFriendMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return "";
    }

    public boolean isPaused(String str) {
        SnsMethodCalculate.markStartTimeMs("isPaused", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("isPausedMM", str);
        boolean zBooleanValue = objREMOTE_CALL == null ? false : ((Boolean) objREMOTE_CALL).booleanValue();
        SnsMethodCalculate.markEndTimeMs("isPaused", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return zBooleanValue;
    }

    @or4.m
    public boolean isPausedMM(String str) {
        SnsMethodCalculate.markStartTimeMs("isPausedMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        mx3.k.g().getClass();
        SnsMethodCalculate.markStartTimeMs("isPaused", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        FileDownloadTaskInfo fileDownloadTaskInfoQ = com.tencent.mm.plugin.downloader.model.r0.i().q(str);
        boolean z16 = fileDownloadTaskInfoQ != null && fileDownloadTaskInfoQ.f91602f == 2;
        SnsMethodCalculate.markEndTimeMs("isPaused", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        SnsMethodCalculate.markEndTimeMs("isPausedMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return z16;
    }

    public boolean isPkgInstalled(String str) {
        SnsMethodCalculate.markStartTimeMs("isPkgInstalled", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("isPkgInstalledMM", str);
        boolean zBooleanValue = objREMOTE_CALL == null ? false : ((Boolean) objREMOTE_CALL).booleanValue();
        SnsMethodCalculate.markEndTimeMs("isPkgInstalled", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return zBooleanValue;
    }

    @or4.m
    public boolean isPkgInstalledMM(String str) {
        SnsMethodCalculate.markStartTimeMs("isPkgInstalledMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        boolean zM = mx3.k.g().m(com.tencent.mm.sdk.platformtools.a3.f181960a, str);
        SnsMethodCalculate.markEndTimeMs("isPkgInstalledMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return zM;
    }

    public boolean isRecExpAd(String str) {
        SnsMethodCalculate.markStartTimeMs("isRecExpAd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("isRecExpAdMM", str);
        boolean zBooleanValue = objREMOTE_CALL == null ? false : ((Boolean) objREMOTE_CALL).booleanValue();
        SnsMethodCalculate.markEndTimeMs("isRecExpAd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return zBooleanValue;
    }

    @or4.m
    public boolean isRecExpAdMM(String str) {
        SnsMethodCalculate.markStartTimeMs("isRecExpAdMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        SnsInfo snsInfoG1 = l4.ic().g1(str);
        if (snsInfoG1 == null) {
            SnsMethodCalculate.markEndTimeMs("isRecExpAdMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return false;
        }
        boolean zIsRecExpAd = snsInfoG1.isRecExpAd();
        SnsMethodCalculate.markEndTimeMs("isRecExpAdMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return zIsRecExpAd;
    }

    public boolean isVideoDataAvailable(String str, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("isVideoDataAvailable", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("isVideoDataAvailableMM", str, Integer.valueOf(i16), Integer.valueOf(i17));
        boolean zBooleanValue = objREMOTE_CALL == null ? false : ((Boolean) objREMOTE_CALL).booleanValue();
        SnsMethodCalculate.markEndTimeMs("isVideoDataAvailable", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return zBooleanValue;
    }

    @or4.m
    public boolean isVideoDataAvailableMM(String str, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("isVideoDataAvailableMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        boolean zM = aw0.m2.ga().m(str, i16, i17);
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "is video data avaiable %s %d %d %s", str, Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(zM));
        SnsMethodCalculate.markEndTimeMs("isVideoDataAvailableMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return zM;
    }

    public boolean isWeAppAppendClickTime(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("isWeAppAppendClickTime", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        boolean z16 = false;
        try {
            Object objREMOTE_CALL = REMOTE_CALL("isWeAppAppendClickTimeMM", str, Integer.valueOf(i16));
            if (objREMOTE_CALL instanceof Boolean) {
                if (((Boolean) objREMOTE_CALL).booleanValue()) {
                    z16 = true;
                }
            }
            SnsMethodCalculate.markEndTimeMs("isWeAppAppendClickTime", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return z16;
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "isWeAppAppendClickTime remote call has an exception!", null);
            SnsMethodCalculate.markEndTimeMs("isWeAppAppendClickTime", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return false;
        }
    }

    @or4.m
    public boolean isWeAppAppendClickTimeMM(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("isWeAppAppendClickTimeMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        boolean z16 = false;
        try {
            SnsInfo snsInfoG1 = l4.ic().g1(str);
            if (snsInfoG1 != null) {
                z16 = (i16 == 16 ? snsInfoG1.getAtAdInfo() : snsInfoG1.getAdInfo()).addClickTimeToWeAppPath;
            }
            SnsMethodCalculate.markEndTimeMs("isWeAppAppendClickTimeMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return z16;
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "isWeAppAppendClickTimeMM call has an exception", null);
            SnsMethodCalculate.markEndTimeMs("isWeAppAppendClickTimeMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return false;
        }
    }

    public final SharedPreferences j() {
        SnsMethodCalculate.markStartTimeMs("getSP", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.f181961b + "_comm_preferences", 0);
        SnsMethodCalculate.markEndTimeMs("getSP", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return sharedPreferences;
    }

    public void jumpToTextStatus(js3.b0 b0Var, au3.o oVar) {
        SnsMethodCalculate.markStartTimeMs("jumpToTextStatus", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        REMOTE_CALL("jumpToTextStatusMM", b0Var, oVar);
        SnsMethodCalculate.markEndTimeMs("jumpToTextStatus", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void jumpToTextStatusMM(js3.b0 b0Var, au3.o oVar) {
        SnsMethodCalculate.markStartTimeMs("jumpToTextStatusMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            au3.t.c(com.tencent.mm.sdk.platformtools.a3.f181960a, b0Var, oVar);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "jumpToTextStatusMM, exp is " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("jumpToTextStatusMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void launchBackApp(String str) {
        SnsMethodCalculate.markStartTimeMs("launchBackApp", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        REMOTE_CALL("launchBackAppMM", str);
        SnsMethodCalculate.markEndTimeMs("launchBackApp", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void launchBackAppMM(String str) {
        SnsMethodCalculate.markStartTimeMs("launchBackAppMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        ((cs.s0) ((ds.r0) bv4.n0.c(ds.r0.class))).da("nativeOpenAdCanvas", "", str, 0, "");
        SnsMethodCalculate.markEndTimeMs("launchBackAppMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void notifyFinderCnyEggCardResult(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("notifyFinderCnyEggCardResult", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "notifyFinderCnyEggCardResult, pageId=" + str + ", cardId=" + str2, null);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            SnsMethodCalculate.markEndTimeMs("notifyFinderCnyEggCardResult", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        } else {
            REMOTE_CALL("notifyFinderCnyEggCardResultMM", str, str2);
            SnsMethodCalculate.markEndTimeMs("notifyFinderCnyEggCardResult", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        }
    }

    @or4.m
    public void notifyFinderCnyEggCardResultMM(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("notifyFinderCnyEggCardResultMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "notifyFinderCnyEggCardResultMM, pageId=" + str + ", cardId=" + str2, null);
        FinderCnyEggCardEvent finderCnyEggCardEvent = new FinderCnyEggCardEvent();
        sa saVar = finderCnyEggCardEvent.f51608g;
        saVar.getClass();
        saVar.getClass();
        saVar.getClass();
        finderCnyEggCardEvent.e();
        SnsMethodCalculate.markEndTimeMs("notifyFinderCnyEggCardResultMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void notifyFinderVideoPlayStateToChange(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("notifyFinderVideoPlayStateToChange", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "notifyFinderVideoPlayStateToChange tools, shouldPlay=" + z16, null);
        REMOTE_CALL("notifyFinderVideoPlayStateToChangeMM", Boolean.valueOf(z16));
        SnsMethodCalculate.markEndTimeMs("notifyFinderVideoPlayStateToChange", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void notifyFinderVideoPlayStateToChangeMM(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("notifyFinderVideoPlayStateToChangeMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).zf(z16, 0, false);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "notifyFinderVideoPlayStateToChangeMM, shouldPlay=" + z16 + ", exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("notifyFinderVideoPlayStateToChangeMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onAdChannelEnd(long j16, int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onAdChannelEnd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        t tVar = (t) ((HashMap) this.f154223f).remove(Long.valueOf(j16));
        if (tVar != null) {
            tVar.b(i16, i17, obj);
        }
        SnsMethodCalculate.markEndTimeMs("onAdChannelEnd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void onAdLandingPageClick(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onAdLandingPageClick", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        System.currentTimeMillis();
        REMOTE_CALL("onAdLandingPageClickMM", str, str2);
        SnsMethodCalculate.markEndTimeMs("onAdLandingPageClick", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void onAdLandingPageClickMM(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("onAdLandingPageClickMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        vx3.i iVar = new vx3.i(str, str2);
        rg0.j1.i();
        rg0.j1.n().f345592b.g(iVar);
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "NetSceneAdLadingPageClick, adChannelCgiReport, main, channel=" + str + ", content=" + str2, null);
        SnsMethodCalculate.markEndTimeMs("onAdLandingPageClickMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onAdNativeAntiAbuse(long j16, int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onAdNativeAntiAbuse", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        t tVar = (t) ((HashMap) this.f154223f).remove(Long.valueOf(j16));
        if (tVar != null) {
            tVar.b(i16, i17, obj);
        }
        SnsMethodCalculate.markEndTimeMs("onAdNativeAntiAbuse", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onAdUpdateQrUrlEnd(long j16, int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onAdUpdateQrUrlEnd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        t tVar = (t) ((HashMap) this.f154223f).remove(Long.valueOf(j16));
        if (tVar != null) {
            tVar.b(i16, i17, obj);
        }
        SnsMethodCalculate.markEndTimeMs("onAdUpdateQrUrlEnd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onAddBrandSceneEnd(long j16, int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onAddBrandSceneEnd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        t tVar = (t) ((HashMap) this.f154223f).remove(Long.valueOf(j16));
        if (tVar != null) {
            tVar.b(i16, i17, obj);
        }
        SnsMethodCalculate.markEndTimeMs("onAddBrandSceneEnd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onBulletCommentEvent(long j16, long j17, String str, boolean z16) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onBulletCommentEvent", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy.BulletCommentEvent", "onBulletCommentEvent, feedId=" + j17 + ", isSucc=" + z16 + ", comment=" + str + ", id=" + j16 + ", proxy.hash=" + hashCode(), null);
        t tVar = (t) ((HashMap) this.f154223f).remove(Long.valueOf(j16));
        if (tVar != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("finderFeedId", j17);
                jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_COMMENT, str);
                jSONObject.put("isSuccess", z16);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "onBulletCommentEvent, exp=" + e16, null);
            }
            tVar.a(jSONObject);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy.BulletCommentEvent", "onBulletCommentEvent, callback==null", null);
        }
        SnsMethodCalculate.markEndTimeMs("onBulletCommentEvent", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @Override // or4.b, or4.e
    public void onCallback(String str, Bundle bundle, boolean z16) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method method;
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            Method[] methods = getClass().getMethods();
            int length = methods.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    method = null;
                    break;
                }
                method = methods[i16];
                if (method.getName().equalsIgnoreCase(str)) {
                    break;
                } else {
                    i16++;
                }
            }
            if (method != null) {
                if (method.isAnnotationPresent(z16 ? or4.l.class : or4.m.class)) {
                    Object objInvoke = method.invoke(this, getArgs(bundle));
                    if (method.getReturnType() != Void.TYPE) {
                        if (objInvoke instanceof Parcelable) {
                            bundle.putParcelable("result_key", (Parcelable) objInvoke);
                        } else {
                            bundle.putSerializable("result_key", (Serializable) objInvoke);
                        }
                    }
                }
            }
        } catch (Exception e16) {
            boolean z17 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onCdnVideoDataAvailable(String str, long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("onCdnVideoDataAvailable", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "cdn video data available %s %d %d", str, Long.valueOf(j16), Long.valueOf(j17));
        Map map = this.f154231q;
        if (((HashMap) map).containsKey(str)) {
            ((dm.m) ((HashMap) map).get(str)).onDataAvailable(str, j16, j17);
        }
        SnsMethodCalculate.markEndTimeMs("onCdnVideoDataAvailable", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onCdnVideoFinish(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("onCdnVideoFinish", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "cdn video finish %s, %d", str, Integer.valueOf(i16));
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("sns_ad_download_resource_preferences", 0).edit().putBoolean(str, true).commit();
        }
        Map map = this.f154231q;
        if (((HashMap) map).containsKey(str)) {
            ((dm.m) ((HashMap) map).remove(str)).e(str, i16, null);
        }
        SnsMethodCalculate.markEndTimeMs("onCdnVideoFinish", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onCdnVideoMoovReady(String str, long j16, long j17, String str2) {
        SnsMethodCalculate.markStartTimeMs("onCdnVideoMoovReady", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "cdn video moov ready %s %d %d", str, Long.valueOf(j16), Long.valueOf(j17));
        Map map = this.f154231q;
        if (((HashMap) map).containsKey(str)) {
            CdnLogic.VideoInfo videoInfo = new CdnLogic.VideoInfo();
            videoInfo.svrFlag = str2;
            ((dm.m) ((HashMap) map).get(str)).onMoovReady(str, j16, j17, videoInfo);
        }
        SnsMethodCalculate.markEndTimeMs("onCdnVideoMoovReady", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onCdnVideoProgress(String str, long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("onCdnVideoProgress", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "cdn video progress %s %d %d", str, Long.valueOf(j16), Long.valueOf(j17));
        Map map = this.f154231q;
        if (((HashMap) map).containsKey(str)) {
            ((dm.m) ((HashMap) map).get(str)).f(str, j16, j17);
        }
        SnsMethodCalculate.markEndTimeMs("onCdnVideoProgress", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onDynamicUpdateEnd(long j16, String str) {
        SnsMethodCalculate.markStartTimeMs("onDynamicUpdateEnd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        t tVar = (t) ((HashMap) this.f154223f).remove(Long.valueOf(j16));
        if (tVar != null && !x8.K0(str)) {
            tVar.a(str);
        }
        SnsMethodCalculate.markEndTimeMs("onDynamicUpdateEnd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onFavOfficialItemEnd(long j16, String str, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onFavOfficialItemEnd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        t tVar = (t) ((HashMap) this.f154223f).remove(Long.valueOf(j16));
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "FavOfficialItem succeed, item_buff[%s]", str);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "FavOfficialItem fail, errrType[%d], errCode[%d], item_buff[%s]", Integer.valueOf(i16), Integer.valueOf(i17), str);
        }
        if (tVar != null) {
            tVar.b(i16, i17, null);
        }
        SnsMethodCalculate.markEndTimeMs("onFavOfficialItemEnd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onFetchQRCodeInfo(long j16, int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onFetchQRCodeInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        t tVar = (t) ((HashMap) this.f154223f).remove(Long.valueOf(j16));
        if (tVar != null) {
            tVar.b(i16, i17, obj);
        }
        SnsMethodCalculate.markEndTimeMs("onFetchQRCodeInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onGeoLocation(long j16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onGeoLocation", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            t tVar = (t) ((HashMap) this.f154223f).remove(Long.valueOf(j16));
            if (tVar != null) {
                tVar.a(obj);
            }
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "onGeoLocation catch one exception", null);
        }
        SnsMethodCalculate.markEndTimeMs("onGeoLocation", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onGetAdCanvasXmlFromNet(long j16, boolean z16, String str) {
        SnsMethodCalculate.markStartTimeMs("onGetAdCanvasXmlFromNet", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        t tVar = (t) ((HashMap) this.f154223f).remove(Long.valueOf(j16));
        if (tVar != null) {
            tVar.a(str);
        }
        SnsMethodCalculate.markEndTimeMs("onGetAdCanvasXmlFromNet", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onGetBtnAdFinderContact(long j16, String str) {
        SnsMethodCalculate.markStartTimeMs("onGetBtnAdFinderContact", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        t tVar = (t) ((HashMap) this.f154223f).remove(Long.valueOf(j16));
        if (tVar != null) {
            tVar.a(str);
        }
        SnsMethodCalculate.markEndTimeMs("onGetBtnAdFinderContact", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onGetBtnPersonalWxUserName(long j16, String str, String str2) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onGetBtnPersonalWxUserName", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        t tVar = (t) ((HashMap) this.f154223f).get(Long.valueOf(j16));
        if (tVar != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(gl.d4.COL_USERNAME, str);
                jSONObject.put("aliasname", str2);
                tVar.a(jSONObject.toString());
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "onGetBtnPersonalWxUserName, exp=" + e16.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onGetBtnPersonalWxUserName", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onGetHbCoverStateScene(long j16, int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onGetHbCoverStateScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        t tVar = (t) ((HashMap) this.f154223f).remove(Long.valueOf(j16));
        if (tVar != null) {
            tVar.b(i16, i17, obj);
        }
        SnsMethodCalculate.markEndTimeMs("onGetHbCoverStateScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onGetOpenSdkAppInfo(String str, long j16) {
        SnsMethodCalculate.markStartTimeMs("onGetOpenSdkAppInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        t tVar = (t) ((HashMap) this.f154223f).remove(Long.valueOf(j16));
        if (tVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "onGetOpenSdkAppInfo", null);
            tVar.a(str);
        }
        SnsMethodCalculate.markEndTimeMs("onGetOpenSdkAppInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onGetSmartPhoneScene(long j16, int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onGetSmartPhoneScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        t tVar = (t) ((HashMap) this.f154223f).remove(Long.valueOf(j16));
        if (tVar != null) {
            tVar.b(i16, i17, obj);
        }
        SnsMethodCalculate.markEndTimeMs("onGetSmartPhoneScene", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void onHalfScreenAnimationChange(boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("onHalfScreenAnimationChange", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "onHalfScreenAnimationChange tools, isOpen=" + z16 + ", isAnimBegin=" + z17, null);
        REMOTE_CALL("onHalfScreenAnimationChangeMM", Boolean.valueOf(z16), Boolean.valueOf(z17));
        SnsMethodCalculate.markEndTimeMs("onHalfScreenAnimationChange", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void onHalfScreenAnimationChangeMM(boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("onHalfScreenAnimationChangeMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        rs3.i.b(z16, z17);
        SnsMethodCalculate.markEndTimeMs("onHalfScreenAnimationChangeMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void onHalfScreenHeightChange(float f16) {
        SnsMethodCalculate.markStartTimeMs("onHalfScreenHeightChange", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        REMOTE_CALL("onHalfScreenHeightChangeMM", Float.valueOf(f16));
        SnsMethodCalculate.markEndTimeMs("onHalfScreenHeightChange", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void onHalfScreenHeightChangeMM(float f16) {
        SnsMethodCalculate.markStartTimeMs("onHalfScreenHeightChangeMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        rs3.i.c(f16);
        SnsMethodCalculate.markEndTimeMs("onHalfScreenHeightChangeMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onImgDownloadCallback(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onImgDownloadCallback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "onImgDownloadCallback, id=" + str + ", isOk=" + z16, null);
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("onImgDownloadCallback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return;
        }
        synchronized (this.f154230p) {
            try {
                List list = (List) ((HashMap) this.f154230p).remove(str);
                if (list == null) {
                    SnsMethodCalculate.markEndTimeMs("onImgDownloadCallback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
                    return;
                }
                for (int i16 = 0; i16 < list.size(); i16++) {
                    r90.s3 s3Var = (r90.s3) list.get(i16);
                    if (s3Var != null) {
                        if (z16) {
                            s3Var.a();
                        } else {
                            s3Var.d();
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("onImgDownloadCallback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("onImgDownloadCallback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
                throw th6;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02b7  */
    @or4.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onRspCallbackCommon(long r25, int r27, int r28, java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 835
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.AdLandingPagesProxy.onRspCallbackCommon(long, int, int, java.lang.Object):void");
    }

    @or4.l
    public void onSearchContact(long j16, int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onSearchContact", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        t tVar = (t) ((HashMap) this.f154223f).remove(Long.valueOf(j16));
        if (tVar != null) {
            tVar.b(i16, i17, obj);
        }
        SnsMethodCalculate.markEndTimeMs("onSearchContact", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onSendAppointmentReq(long j16, int i16, int i17, int i18, String str) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onSendAppointmentReq", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        t tVar = (t) ((HashMap) this.f154223f).remove(Long.valueOf(j16));
        if (tVar != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", str);
                jSONObject.put("opType", i18);
                tVar.b(i16, i17, jSONObject.toString());
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "onSendAppointmentReq, exp=" + e16.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSendAppointmentReq", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void onSightDownloadCallback(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onSightDownloadCallback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "onSightDownloadCallback, id=" + str + ", isOk=" + z16, null);
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("onSightDownloadCallback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return;
        }
        synchronized (this.f154230p) {
            try {
                List list = (List) ((HashMap) this.f154230p).remove(str);
                if (list == null) {
                    SnsMethodCalculate.markEndTimeMs("onSightDownloadCallback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
                    return;
                }
                for (int i16 = 0; i16 < list.size(); i16++) {
                    r90.s3 s3Var = (r90.s3) list.get(i16);
                    if (s3Var != null) {
                        if (z16) {
                            s3Var.a();
                        } else {
                            s3Var.d();
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("onSightDownloadCallback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("onSightDownloadCallback", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
                throw th6;
            }
        }
    }

    @or4.l
    public void onUpdateUxInfo(long j16, int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onUpdateUxInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        t tVar = (t) ((HashMap) this.f154223f).remove(Long.valueOf(j16));
        if (tVar != null) {
            tVar.b(i16, i17, obj);
        }
        SnsMethodCalculate.markEndTimeMs("onUpdateUxInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public String openForAd(long j16, int i16, int i17, int i18, int i19, String str, String str2, mx3.a aVar) {
        SnsMethodCalculate.markStartTimeMs("openForAd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("openForAdMM", Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19), str, str2, aVar);
        if (!(objREMOTE_CALL instanceof String)) {
            SnsMethodCalculate.markEndTimeMs("openForAd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return "";
        }
        String str3 = (String) objREMOTE_CALL;
        SnsMethodCalculate.markEndTimeMs("openForAd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return str3;
    }

    @or4.m
    public String openForAdMM(long j16, int i16, int i17, int i18, int i19, String str, String str2, mx3.a aVar) {
        SnsMethodCalculate.markStartTimeMs("openForAdMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        String strC = mx3.s1.b().c(j16, i16, i17, i18, i19, str, str2, aVar);
        SnsMethodCalculate.markEndTimeMs("openForAdMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return strC;
    }

    public boolean pauseTask(String str) {
        SnsMethodCalculate.markStartTimeMs("pauseTask", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("pauseTaskMM", str);
        boolean zBooleanValue = objREMOTE_CALL == null ? false : ((Boolean) objREMOTE_CALL).booleanValue();
        SnsMethodCalculate.markEndTimeMs("pauseTask", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return zBooleanValue;
    }

    @or4.m
    public boolean pauseTaskMM(String str) {
        SnsMethodCalculate.markStartTimeMs("pauseTaskMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        boolean zN = mx3.k.g().n(str);
        SnsMethodCalculate.markEndTimeMs("pauseTaskMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return zN;
    }

    @or4.l
    public void paused(long j16) {
        SnsMethodCalculate.markStartTimeMs("paused", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Iterator it = ((ArrayList) this.f154228n.get(Long.valueOf(j16))).iterator();
        while (it.hasNext()) {
            n nVar = (n) it.next();
            if (nVar != null) {
                SnsMethodCalculate.markStartTimeMs("paused", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$MyDownloadCallback");
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.s4 s4Var = ((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z3) nVar).f156142a;
                int i16 = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.u4.T(s4Var.f155749r).O1;
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.u4.S(s4Var.f155749r).k(7);
                SnsMethodCalculate.markEndTimeMs("paused", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$MyDownloadCallback");
            }
        }
        SnsMethodCalculate.markEndTimeMs("paused", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void playTimelineBackAnimation(long j16) {
        SnsMethodCalculate.markStartTimeMs("playTimelineBackAnimation", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), null);
        REMOTE_CALL("playTimelineBackAnimationMM", Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16));
        SnsMethodCalculate.markEndTimeMs("playTimelineBackAnimation", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void playTimelineBackAnimationMM(long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("playTimelineBackAnimationMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        TimelinePlayBackAnimEvent timelinePlayBackAnimEvent = new TimelinePlayBackAnimEvent();
        timelinePlayBackAnimEvent.f52230g.f214188a = j17;
        timelinePlayBackAnimEvent.e();
        SnsMethodCalculate.markEndTimeMs("playTimelineBackAnimationMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void playTimelineClickAnimation(long j16) {
        SnsMethodCalculate.markStartTimeMs("playTimelineClickAnimation", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), null);
        REMOTE_CALL("playTimelineClickAnimationMM", Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16));
        SnsMethodCalculate.markEndTimeMs("playTimelineClickAnimation", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void playTimelineClickAnimationMM(long j16, long j17) {
        SnsMethodCalculate.markStartTimeMs("playTimelineClickAnimationMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        TimelinePlayClickAnimEvent timelinePlayClickAnimEvent = new TimelinePlayClickAnimEvent();
        timelinePlayClickAnimEvent.f52231g.f214303a = j17;
        timelinePlayClickAnimEvent.e();
        SnsMethodCalculate.markEndTimeMs("playTimelineClickAnimationMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void postBulletComment(long j16, String str, t tVar) {
        SnsMethodCalculate.markStartTimeMs("postBulletComment", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy.BulletCommentEvent", "postBulletComment, feedId=" + j16 + ", comment=" + str + ", proxy.hash=" + hashCode(), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
        REMOTE_CALL("postBulletCommentMM", Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16), str);
        SnsMethodCalculate.markEndTimeMs("postBulletComment", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void postBulletCommentMM(long j16, long j17, String str) {
        SnsMethodCalculate.markStartTimeMs("postBulletCommentMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy.BulletCommentEvent", "postBulletCommentMM, feedId=" + j17 + ", comment=" + str + ", id=" + j16 + ", proxy.hash=" + hashCode(), null);
        new BulletCommentEventListener(j16, j17, str, 15000).alive();
        FinderCnyPostDanmakuEvent finderCnyPostDanmakuEvent = new FinderCnyPostDanmakuEvent();
        ta taVar = finderCnyPostDanmakuEvent.f51609g;
        taVar.f214147a = 100;
        taVar.f214149c = j17;
        taVar.f214148b = str;
        finderCnyPostDanmakuEvent.e();
        SnsMethodCalculate.markEndTimeMs("postBulletCommentMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void prefetchH5Url(String str, String[] strArr) {
        SnsMethodCalculate.markStartTimeMs("prefetchH5Url", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            REMOTE_CALL("prefetchH5UrlMM", str, strArr);
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "prefetchH5Url remote call has an exception!", null);
        }
        SnsMethodCalculate.markEndTimeMs("prefetchH5Url", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void prefetchH5UrlMM(String str, String[] strArr) {
        SnsMethodCalculate.markStartTimeMs("prefetchH5UrlMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        if (!TextUtils.isEmpty(str) && !bv3.b0.d(strArr)) {
            try {
                gr3.a aVar = gr3.a.f255494b;
                SnsMethodCalculate.markStartTimeMs("instance", "com.tencent.mm.plugin.sns.ad.h5.H5PrefetchManager");
                SnsMethodCalculate.markEndTimeMs("instance", "com.tencent.mm.plugin.sns.ad.h5.H5PrefetchManager");
                gr3.a.f255494b.a(str, strArr);
            } catch (Throwable unused) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "prefetchH5UrlMM call has an exception!", null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("prefetchH5UrlMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void preloadFinderFeeds(String str, int i16, String str2) {
        SnsMethodCalculate.markStartTimeMs("preloadFinderFeeds", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            REMOTE_CALL("preloadFinderFeedsMM", str, Integer.valueOf(i16), str2);
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "preloadFinderFeeds remote call has an exception!", null);
        }
        SnsMethodCalculate.markEndTimeMs("preloadFinderFeeds", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void preloadFinderFeedsMM(String str, int i16, String str2) {
        SnsInfo snsInfoG1;
        SnsMethodCalculate.markStartTimeMs("preloadFinderFeedsMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            snsInfoG1 = l4.ic().g1(str);
        } catch (Throwable unused) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "preloadFinderFeeds call has an exception!", null);
        }
        if (snsInfoG1 == null) {
            SnsMethodCalculate.markEndTimeMs("preloadFinderFeedsMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return;
        }
        ADInfo atAdInfo = i16 == 16 ? snsInfoG1.getAtAdInfo() : snsInfoG1.getAdInfo();
        if (atAdInfo != null && atAdInfo.preloadFinderFeed) {
            nr3.c5.h(str2);
        }
        SnsMethodCalculate.markEndTimeMs("preloadFinderFeedsMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void progress(long j16, int i16) {
        SnsMethodCalculate.markStartTimeMs("progress", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Iterator it = ((ArrayList) this.f154228n.get(Long.valueOf(j16))).iterator();
        while (it.hasNext()) {
            n nVar = (n) it.next();
            if (nVar != null) {
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z3 z3Var = (com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z3) nVar;
                SnsMethodCalculate.markStartTimeMs("progress", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$MyDownloadCallback");
                if (i16 % 20 == 0) {
                    int i17 = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.u4.T(z3Var.f156142a.f155749r).O1;
                }
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.s4 s4VarS = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.u4.S(z3Var.f156142a.f155749r);
                gt4.j jVar = s4VarS.f255857e;
                if (jVar != null) {
                    jVar.sendMessage(Message.obtain(s4VarS.f255857e, 1, i16, 0));
                }
                SnsMethodCalculate.markEndTimeMs("progress", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$MyDownloadCallback");
            }
        }
        SnsMethodCalculate.markEndTimeMs("progress", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void publishEggCanvasEvent(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("publishEggCanvasEvent", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "publishEggCanvasEvent, eventType=" + i16 + ", pageId=" + str, null);
        REMOTE_CALL("publishEggCanvasEventMM", Integer.valueOf(i16), str);
        SnsMethodCalculate.markEndTimeMs("publishEggCanvasEvent", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void publishEggCanvasEventMM(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("publishEggCanvasEventMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "publishEggCanvasEventMM, eventType=" + i16 + ", pageId=" + str, null);
        SnsMethodCalculate.markStartTimeMs("publishEventMM", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.SnsAdEggCanvasEventHelper");
        SnsAdEggCanvasEvent snsAdEggCanvasEvent = new SnsAdEggCanvasEvent();
        wu wuVar = snsAdEggCanvasEvent.f52130g;
        wuVar.f214500a = i16;
        if (str == null) {
            str = "";
        }
        wuVar.f214501b = str;
        snsAdEggCanvasEvent.e();
        SnsMethodCalculate.markEndTimeMs("publishEventMM", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.SnsAdEggCanvasEventHelper");
        SnsMethodCalculate.markEndTimeMs("publishEggCanvasEventMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public long queryIdByAppid(String str) {
        SnsMethodCalculate.markStartTimeMs("queryIdByAppid", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("queryIdByAppidMM", str);
        long jLongValue = objREMOTE_CALL == null ? -1L : ((Long) objREMOTE_CALL).longValue();
        SnsMethodCalculate.markEndTimeMs("queryIdByAppid", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return jLongValue;
    }

    @or4.m
    public long queryIdByAppidMM(String str) {
        SnsMethodCalculate.markStartTimeMs("queryIdByAppidMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jO = mx3.k.g().o(str);
        SnsMethodCalculate.markEndTimeMs("queryIdByAppidMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return jO;
    }

    public long[] queryVideoMoov(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("queryVideoMoov", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "mediaId %s, path %s, url %s", str, str2, str3);
        if (x8.N0(str, str2, str3)) {
            SnsMethodCalculate.markEndTimeMs("queryVideoMoov", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return null;
        }
        long[] jArr = (long[]) REMOTE_CALL("queryVideoMoovMM", str, str2, str3);
        SnsMethodCalculate.markEndTimeMs("queryVideoMoov", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return jArr;
    }

    @or4.m
    public long[] queryVideoMoovMM(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("queryVideoMoovMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        CdnLogic.C2CDownloadRequest c2CDownloadRequest = new CdnLogic.C2CDownloadRequest();
        c2CDownloadRequest.fileKey = str;
        c2CDownloadRequest.fileType = 100;
        c2CDownloadRequest.url = str3;
        c2CDownloadRequest.setSavePath(str2);
        long[] jArr = new long[2];
        if (CdnLogic.queryVideoMoovInfo(c2CDownloadRequest, jArr)) {
            SnsMethodCalculate.markEndTimeMs("queryVideoMoovMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return jArr;
        }
        SnsMethodCalculate.markEndTimeMs("queryVideoMoovMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return null;
    }

    public void reportOpenAppInfo(int i16, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("reportOpenAppInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        REMOTE_CALL("reportOpenAppInfoMM", Integer.valueOf(i16), str, str2);
        SnsMethodCalculate.markEndTimeMs("reportOpenAppInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void reportOpenAppInfoMM(int i16, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("reportOpenAppInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        mx3.k kVarG = mx3.k.g();
        kVarG.getClass();
        SnsMethodCalculate.markStartTimeMs("reportOpenAppInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        kVarG.t(i16, str, str2, "", "");
        SnsMethodCalculate.markEndTimeMs("reportOpenAppInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdDownloadApkMgr");
        SnsMethodCalculate.markEndTimeMs("reportOpenAppInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void requestAdCanvasXmlFromNet(long j16, int i16, int i17, int i18, String str, String str2, mx3.a aVar, t tVar) {
        SnsMethodCalculate.markStartTimeMs("requestAdCanvasXmlFromNet", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
        REMOTE_CALL("requestAdCanvasXmlFromNetMM", Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str, str2, aVar);
        SnsMethodCalculate.markEndTimeMs("requestAdCanvasXmlFromNet", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void requestAdCanvasXmlFromNetMM(long j16, long j17, int i16, int i17, int i18, String str, String str2, mx3.a aVar) {
        SnsMethodCalculate.markStartTimeMs("requestAdCanvasXmlFromNetMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            mx3.s1.e(j17, i16, i17, i18, str, str2, aVar, new b(this, j17, j16), null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "doRequestDynamicCanvasXml, exp is " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("requestAdCanvasXmlFromNetMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void requestVideoData(String str, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("requestVideoData", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(j61.h0.CTRL_INDEX, 32);
        REMOTE_CALL("requestVideoDataMM", str, Integer.valueOf(i16), Integer.valueOf(i17));
        SnsMethodCalculate.markEndTimeMs("requestVideoData", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void requestVideoDataMM(String str, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("requestVideoDataMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(j61.h0.CTRL_INDEX, 33);
        aw0.m2.ga().n(str, i16, i17, 0);
        SnsMethodCalculate.markEndTimeMs("requestVideoDataMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public boolean resumeTask(String str, String str2, boolean z16, n nVar, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.j3 j3Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("resumeTask", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Object objREMOTE_CALL = REMOTE_CALL("resumeTaskMM", str, str2, Boolean.valueOf(z16), j3Var, Integer.valueOf(i16));
        boolean zBooleanValue = objREMOTE_CALL == null ? false : ((Boolean) objREMOTE_CALL).booleanValue();
        if (zBooleanValue) {
            long jQueryIdByAppid = queryIdByAppid(str);
            ConcurrentHashMap concurrentHashMap = this.f154228n;
            ArrayList arrayList = (ArrayList) concurrentHashMap.get(Long.valueOf(jQueryIdByAppid));
            if (arrayList == null) {
                arrayList = new ArrayList();
                arrayList.add(nVar);
            } else if (!arrayList.contains(nVar)) {
                arrayList.add(nVar);
            }
            concurrentHashMap.put(Long.valueOf(jQueryIdByAppid), arrayList);
        }
        SnsMethodCalculate.markEndTimeMs("resumeTask", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return zBooleanValue;
    }

    @or4.m
    public boolean resumeTaskMM(String str, String str2, boolean z16, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.j3 j3Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("resumeTaskMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        boolean zV = mx3.k.g().v(str, this.f154229o, str2, z16, new o(this, str, str2, z16, 2, i16), j3Var);
        SnsMethodCalculate.markEndTimeMs("resumeTaskMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return zV;
    }

    @or4.l
    public void resumed(long j16) {
        SnsMethodCalculate.markStartTimeMs("resumed", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Iterator it = ((ArrayList) this.f154228n.get(Long.valueOf(j16))).iterator();
        while (it.hasNext()) {
            n nVar = (n) it.next();
            if (nVar != null) {
                SnsMethodCalculate.markStartTimeMs("resumed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$MyDownloadCallback");
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.s4 s4Var = ((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z3) nVar).f156142a;
                int i16 = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.u4.T(s4Var.f155749r).O1;
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.u4.S(s4Var.f155749r).k(13);
                SnsMethodCalculate.markEndTimeMs("resumed", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$MyDownloadCallback");
            }
        }
        SnsMethodCalculate.markEndTimeMs("resumed", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void saveAdVoteInfo(String str, String str2, String str3, int i16, int i17, String str4) {
        SnsMethodCalculate.markStartTimeMs("saveAdVoteInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        REMOTE_CALL("saveAdVoteInfoMM", str, str2, str3, Integer.valueOf(i16), Integer.valueOf(i17), str4);
        SnsMethodCalculate.markEndTimeMs("saveAdVoteInfo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void saveAdVoteInfoMM(String str, String str2, String str3, int i16, int i17, String str4) {
        SnsMethodCalculate.markStartTimeMs("saveAdVoteInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.plugin.sns.storage.r2.l(str, str2, str3, i16, i17, str4);
        SnsMethodCalculate.markEndTimeMs("saveAdVoteInfoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public boolean selectBrandAdd(String str) {
        SnsMethodCalculate.markStartTimeMs("selectBrandAdd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        boolean z16 = false;
        if (o3VarFa == null || x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("selectBrandAdd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return false;
        }
        com.tencent.mm.storage.d3 d3VarN = o3VarFa.n(str, true);
        if (d3VarN != null && d3VarN.u2()) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("selectBrandAdd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return z16;
    }

    public void sendAppointmentReq(String str, long j16, int i16, String str2, t tVar) {
        SnsMethodCalculate.markStartTimeMs("sendAppointmentReq", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((HashMap) this.f154223f).put(Long.valueOf(jCurrentTimeMillis), tVar);
        REMOTE_CALL("sendAppointmentReqMM", Long.valueOf(jCurrentTimeMillis), str, Long.valueOf(j16), Integer.valueOf(i16), str2);
        SnsMethodCalculate.markEndTimeMs("sendAppointmentReq", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void sendAppointmentReqMM(long j16, String str, long j17, int i16, String str2) {
        SnsMethodCalculate.markStartTimeMs("sendAppointmentReqMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        ot3.o oVar = new ot3.o(str, j17, i16, str2);
        ((HashMap) this.f154224g).put(oVar, Long.valueOf(j16));
        rg0.j1.i();
        rg0.j1.n().f345592b.g(oVar);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(5159, this.f154227m);
        SnsMethodCalculate.markEndTimeMs("sendAppointmentReqMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void setAdValue(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("setAdValue", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        if (TextUtils.isEmpty(str2)) {
            SnsMethodCalculate.markEndTimeMs("setAdValue", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return;
        }
        try {
            REMOTE_CALL("setAdValueMM", str, str2, str3);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "setAdValue exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("setAdValue", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public String setAdValueMM(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("setAdValueMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        try {
            rq3.o.h(str, str2, str3);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "setAdValueMM exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("setAdValueMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return "";
    }

    public void setHalfScreenLandingPageShow(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setHalfScreenLandingPageShow", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "setHalfScreenLandingPageShow tools, isShow=" + z16, null);
        REMOTE_CALL("setHalfScreenLandingPageShowMM", Boolean.valueOf(z16));
        SnsMethodCalculate.markEndTimeMs("setHalfScreenLandingPageShow", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void setHalfScreenLandingPageShowMM(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setHalfScreenLandingPageShowMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        rs3.i.d(z16);
        SnsMethodCalculate.markEndTimeMs("setHalfScreenLandingPageShowMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void start(long j16) {
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Iterator it = ((ArrayList) this.f154228n.get(Long.valueOf(j16))).iterator();
        while (it.hasNext()) {
            n nVar = (n) it.next();
            if (nVar != null) {
                SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$MyDownloadCallback");
                int i16 = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.u4.T(((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z3) nVar).f156142a.f155749r).O1;
                SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$MyDownloadCallback");
            }
        }
        SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public long startDownload(String str, String str2, String str3, String str4, String str5, String str6, boolean z16, n nVar, boolean z17, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.j3 j3Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("startDownload", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "startDownload, appId=" + str + ", pkg=" + str3 + ", aid=" + j3Var.f155542d + ", fileName=" + str6 + ", isGameApp=" + z17 + ", url=" + str5 + ", uxinfo=" + j3Var.f155544f, null);
        Object objREMOTE_CALL = REMOTE_CALL("startDownloadMM", str, str2, str3, str4, str5, str6, Boolean.valueOf(z16), Boolean.valueOf(z17), j3Var, Integer.valueOf(i16));
        long jLongValue = objREMOTE_CALL == null ? -1L : ((Long) objREMOTE_CALL).longValue();
        ConcurrentHashMap concurrentHashMap = this.f154228n;
        ArrayList arrayList = (ArrayList) concurrentHashMap.get(Long.valueOf(jLongValue));
        if (arrayList == null) {
            arrayList = new ArrayList();
            arrayList.add(nVar);
        } else if (!arrayList.contains(nVar)) {
            arrayList.add(nVar);
        }
        concurrentHashMap.put(Long.valueOf(jLongValue), arrayList);
        SnsMethodCalculate.markEndTimeMs("startDownload", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return jLongValue;
    }

    @or4.m
    public long startDownloadMM(String str, String str2, String str3, String str4, String str5, String str6, boolean z16, boolean z17, com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.j3 j3Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("startDownloadMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jW = mx3.k.g().w(str, str2, str3, str4, str5, str6, z16, new o(this, str, str3, z16, 2, i16), this.f154229o, z17, j3Var);
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "startDownloadMM, id %d", Long.valueOf(jW));
        SnsMethodCalculate.markEndTimeMs("startDownloadMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        return jW;
    }

    public void stopDownloadLandingPageVideo(String str) {
        SnsMethodCalculate.markStartTimeMs("stopDownloadLandingPageVideo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Map map = this.f154231q;
        if (((HashMap) map).containsKey(str)) {
            ((HashMap) map).remove(str);
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "stop download video %s", str);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(j61.h0.CTRL_INDEX, 34);
            com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("sns_ad_download_resource_preferences", 0).edit().putBoolean(str, false).commit();
        }
        REMOTE_CALL("stopDownloadLandingPageVideoMM", str);
        SnsMethodCalculate.markEndTimeMs("stopDownloadLandingPageVideo", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void stopDownloadLandingPageVideoMM(String str) {
        SnsMethodCalculate.markStartTimeMs("stopDownloadLandingPageVideoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        l4.Zb().x(str, null);
        SnsMethodCalculate.markEndTimeMs("stopDownloadLandingPageVideoMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void stopTask(String str, n nVar) {
        SnsMethodCalculate.markStartTimeMs("stopTask", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        long jQueryIdByAppid = queryIdByAppid(str);
        ConcurrentHashMap concurrentHashMap = this.f154228n;
        ArrayList arrayList = (ArrayList) concurrentHashMap.get(Long.valueOf(jQueryIdByAppid));
        if (arrayList == null) {
            arrayList = new ArrayList();
            arrayList.add(nVar);
        } else if (!arrayList.contains(nVar)) {
            arrayList.add(nVar);
        }
        concurrentHashMap.put(Long.valueOf(jQueryIdByAppid), arrayList);
        REMOTE_CALL("stopTaskMM", str);
        SnsMethodCalculate.markEndTimeMs("stopTask", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void stopTaskMM(String str) {
        SnsMethodCalculate.markStartTimeMs("stopTaskMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        mx3.k.g().x(str, this.f154229o);
        SnsMethodCalculate.markEndTimeMs("stopTaskMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void stopped(long j16) {
        SnsMethodCalculate.markStartTimeMs("stopped", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        Iterator it = ((ArrayList) this.f154228n.get(Long.valueOf(j16))).iterator();
        while (it.hasNext()) {
            n nVar = (n) it.next();
            if (nVar != null) {
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z3 z3Var = (com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z3) nVar;
                SnsMethodCalculate.markStartTimeMs("stopped", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$MyDownloadCallback");
                int i16 = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.u4.T(z3Var.f156142a.f155749r).O1;
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.u4.S(z3Var.f156142a.f155749r).k(14);
                ((rd5.t0) rd5.t0.f344539d).B(new com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.y3(z3Var));
                SnsMethodCalculate.markEndTimeMs("stopped", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$MyDownloadCallback");
            }
        }
        this.f154228n.remove(Long.valueOf(j16));
        SnsMethodCalculate.markEndTimeMs("stopped", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.l
    public void succeed(long j16) {
        SnsMethodCalculate.markStartTimeMs(StateEvent.ProcessResult.SUCCEED, "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        ConcurrentHashMap concurrentHashMap = this.f154228n;
        Iterator it = ((ArrayList) concurrentHashMap.get(Long.valueOf(j16))).iterator();
        while (it.hasNext()) {
            n nVar = (n) it.next();
            if (nVar != null) {
                SnsMethodCalculate.markStartTimeMs(StateEvent.ProcessResult.SUCCEED, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$MyDownloadCallback");
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.s4 s4Var = ((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z3) nVar).f156142a;
                int i16 = com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.u4.T(s4Var.f155749r).O1;
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.u4.S(s4Var.f155749r).k(9);
                SnsMethodCalculate.markEndTimeMs(StateEvent.ProcessResult.SUCCEED, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$MyDownloadCallback");
            }
        }
        concurrentHashMap.remove(Long.valueOf(j16));
        SnsMethodCalculate.markEndTimeMs(StateEvent.ProcessResult.SUCCEED, "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void updateContact(String str) {
        SnsMethodCalculate.markStartTimeMs("updateContact", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        REMOTE_CALL("updateContactMM", str);
        SnsMethodCalculate.markEndTimeMs("updateContact", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void updateContactMM(String str) {
        SnsMethodCalculate.markStartTimeMs("updateContactMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        if (o3VarFa == null || x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("updateContactMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
            return;
        }
        com.tencent.mm.storage.d3 d3VarN = o3VarFa.n(str, true);
        d3VarN.Q2();
        d3VarN.c2(str);
        ((rd5.t0) rd5.t0.f344539d).g(new l(this, d3VarN, o3VarFa));
        SnsMethodCalculate.markEndTimeMs("updateContactMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    public void writeDeferredDeepLink(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("writeDeferredDeepLink", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        REMOTE_CALL("writeDeferredDeepLinkMM", str, str2);
        SnsMethodCalculate.markEndTimeMs("writeDeferredDeepLink", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }

    @or4.m
    public void writeDeferredDeepLinkMM(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("writeDeferredDeepLinkMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
        j().edit().putString(str, str2).commit();
        SnsMethodCalculate.markEndTimeMs("writeDeferredDeepLinkMM", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy");
    }
}
