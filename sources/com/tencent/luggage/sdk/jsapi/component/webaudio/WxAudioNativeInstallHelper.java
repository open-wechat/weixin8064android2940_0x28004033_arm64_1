package com.tencent.luggage.sdk.jsapi.component.webaudio;

import com.tencent.mars.smc.IDKey;
import com.tencent.mm.autogen.events.CustomLoadingStateEvent;
import com.tencent.mm.libwxaudio.WxAudioNative;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.plugin.appbrand.jsruntime.f0;
import com.tencent.mm.plugin.appbrand.jsruntime.t;
import com.tencent.mm.plugin.appbrand.jsruntime.y;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;

/* loaded from: classes8.dex */
public class WxAudioNativeInstallHelper {
    private static final String TAG = "Luggage.WxAudioNativeInstallHelper";
    private static Vector<String> mAppIdList = new Vector<>();
    private byte _hellAccFlag_;
    private boolean bMuteOnBg;
    private final q destroyTask;
    private boolean isGame;
    private boolean isSupportWebAudio;
    private boolean loadSoResult;
    private v93.b mAudioOutputListener;
    private IListener<CustomLoadingStateEvent> mCustomLoadingStateEventListener;
    private WxAudioNative.NativeAudioPcmCallback nativeAudioPcmCallback;
    private Map<String, v93.a> sessionIdMap;
    protected WxAudioNative wxAudioNative;
    private boolean xLibUVSwitch;

    public WxAudioNativeInstallHelper() {
        this(false);
    }

    public static int audioHardwareBufferSize() {
        String str = z.f182616a;
        return qy1.d.g().i("clicfg_appbrand_android_webaudio_use_hw_buffer_size", 1, true, true) != 1 ? 0 : 1024;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pauseAudio() {
        WxAudioNative wxAudioNative = this.wxAudioNative;
        if (wxAudioNative != null) {
            if (this.bMuteOnBg) {
                wxAudioNative.setMute(true);
            } else {
                wxAudioNative.forcePauseAllPlayer();
            }
        }
        v93.i.s().a();
    }

    private static void printKeyLog(ArrayList<IDKey> arrayList) {
        Iterator<IDKey> it = arrayList.iterator();
        while (it.hasNext()) {
            IDKey next = it.next();
            StringBuilder sb6 = new StringBuilder(", key:");
            sb6.append(next.GetKey());
            sb6.append(" value:");
            sb6.append(next.GetValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resumeAudio() {
        WxAudioNative wxAudioNative = this.wxAudioNative;
        if (wxAudioNative != null) {
            if (this.bMuteOnBg) {
                wxAudioNative.setMute(false);
            } else {
                wxAudioNative.forceResumeAllPlayer(!this.isGame);
            }
        }
        v93.i.s().f();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003c  */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void createWxAudioBinding(com.tencent.mm.plugin.appbrand.jsruntime.t r25, com.tencent.mm.plugin.appbrand.jsapi.l r26) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.luggage.sdk.jsapi.component.webaudio.WxAudioNativeInstallHelper.createWxAudioBinding(com.tencent.mm.plugin.appbrand.jsruntime.t, com.tencent.mm.plugin.appbrand.jsapi.l):void");
    }

    public void destroyWxAudioBinding(t tVar) {
        m2.j(TAG, "destroyWxAudioBinding", null);
        IListener<CustomLoadingStateEvent> iListener = this.mCustomLoadingStateEventListener;
        if (iListener != null) {
            iListener.dead();
        }
        if (tVar == null) {
            m2.e(TAG, "destroyWxAudioBinding jsruntime is null", null);
        } else {
            ((y) tVar.r0(y.class)).r(this.destroyTask);
        }
    }

    public void initConfigWXAudio(t tVar, c0 c0Var) {
        if (tVar == null || c0Var == null) {
            m2.e(TAG, "jsruntime or service is null", null);
            return;
        }
        f0 f0Var = (f0) tVar.r0(f0.class);
        if (f0Var == null) {
            m2.e(TAG, "jsThreadHandler is null", null);
        } else if (this.bMuteOnBg) {
            c0Var.getRuntime().M.a(new m(this, f0Var));
        }
    }

    public void listenLifeCycle(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        if (!this.isSupportWebAudio) {
            m2.e(TAG, "listenLifeCycle now is not support webaudio", null);
            return;
        }
        if (!this.loadSoResult) {
            m2.e(TAG, "listenLifeCycle so load fail ", null);
            return;
        }
        String appId = lVar.getAppId();
        o oVar = new o(this, appId);
        m2.j(TAG, "listenLifeCycle appId:%s", appId);
        if (mAppIdList.contains(appId)) {
            return;
        }
        x0.a(appId, oVar);
        mAppIdList.add(appId);
    }

    public void removeAudioOutputListener() {
        this.mAudioOutputListener = null;
        if (!this.isSupportWebAudio) {
            m2.e(TAG, "listenLifeCycle now is not support webaudio", null);
            return;
        }
        if (!this.loadSoResult) {
            m2.e(TAG, "listenLifeCycle so load fail ", null);
            return;
        }
        WxAudioNative wxAudioNative = this.wxAudioNative;
        if (wxAudioNative != null) {
            wxAudioNative.unregisterAudioPcmCallback();
        }
        this.sessionIdMap.clear();
    }

    public void setAudioOutputListener(v93.b bVar) {
        this.mAudioOutputListener = bVar;
        if (!this.isSupportWebAudio) {
            m2.e(TAG, "listenLifeCycle now is not support webaudio", null);
            return;
        }
        if (!this.loadSoResult) {
            m2.e(TAG, "listenLifeCycle so load fail ", null);
            return;
        }
        WxAudioNative wxAudioNative = this.wxAudioNative;
        if (wxAudioNative != null && bVar != null) {
            wxAudioNative.registerAudioPcmCallback(this.nativeAudioPcmCallback);
        }
        this.sessionIdMap.clear();
    }

    public WxAudioNativeInstallHelper(boolean z16) {
        this.xLibUVSwitch = true;
        this.isSupportWebAudio = false;
        this.loadSoResult = false;
        this.isGame = false;
        this.mAudioOutputListener = null;
        this.bMuteOnBg = false;
        this.destroyTask = new q(this, new n(this));
        this.sessionIdMap = new HashMap();
        this.nativeAudioPcmCallback = new p(this);
        this.isGame = z16;
    }
}
