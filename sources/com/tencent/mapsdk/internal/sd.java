package com.tencent.mapsdk.internal;

import android.text.TextUtils;
import com.tencent.map.lib.models.CommandFunctionModelClass;
import com.tencent.map.lib.models.EventParamsModelClass;
import com.tencent.map.lib.models.ReturnInfoModelClass;
import com.tencent.map.sdk.comps.vis.VisualLayer;
import com.tencent.map.sdk.comps.vis.VisualLayerOptions;
import com.tencent.map.sdk.utilities.visualization.BaseOverlayProvider;
import com.tencent.map.sdk.utilities.visualization.glmodel.GLModelOverlayProvider;
import com.tencent.map.tools.Callback;
import com.tencent.map.tools.json.JsonUtils;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.el;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.model.IAnimatorModel;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.VectorOverlay;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class sd implements VisualLayer {

    /* renamed from: c, reason: collision with root package name */
    private static final int f32749c = 15;

    /* renamed from: a, reason: collision with root package name */
    int f32750a;

    /* renamed from: b, reason: collision with root package name */
    se f32751b;

    /* renamed from: d, reason: collision with root package name */
    private ee f32752d;

    /* renamed from: e, reason: collision with root package name */
    private List<VisualLayer.OnLayerStatusChangedListener> f32753e;

    /* renamed from: f, reason: collision with root package name */
    private int f32754f;

    /* renamed from: g, reason: collision with root package name */
    private int f32755g;

    /* renamed from: h, reason: collision with root package name */
    private float f32756h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f32757i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f32758j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f32759k;

    /* renamed from: l, reason: collision with root package name */
    private final String f32760l;

    /* renamed from: m, reason: collision with root package name */
    private final String f32761m;

    /* renamed from: n, reason: collision with root package name */
    private VectorOverlay f32762n;

    /* renamed from: o, reason: collision with root package name */
    private el f32763o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f32764p = true;

    /* renamed from: q, reason: collision with root package name */
    private volatile int f32765q = -1;

    /* renamed from: com.tencent.mapsdk.internal.sd$3, reason: invalid class name */
    public class AnonymousClass3 implements VectorOverlay.OnVectorOverlayLoadListener {
        public AnonymousClass3() {
        }

        @Override // com.tencent.tencentmap.mapsdk.maps.model.VectorOverlay.OnVectorOverlayLoadListener
        public final void onVectorOverlayLoaded(boolean z16) {
            if (z16) {
                sd.this.a(0);
            } else {
                sd.this.a(20);
            }
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.sd$4, reason: invalid class name */
    public class AnonymousClass4 implements VectorOverlay.OnVectorOverlayClickListener {
        public AnonymousClass4() {
        }

        @Override // com.tencent.tencentmap.mapsdk.maps.model.VectorOverlay.OnVectorOverlayClickListener
        public final void onClicked(LatLng latLng, String str, String str2) {
            sd.this.a(VisualLayer.OnLayerStatusChangedListener.EventType.ON_CLICK, JsonUtils.modelToJsonString(new EventParamsModelClass.ClickEventParams(sd.this.f32760l, latLng, str, str2)));
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.sd$5, reason: invalid class name */
    public class AnonymousClass5 implements IAnimatorModel.IAnimatorEndListener {
        public AnonymousClass5() {
        }

        @Override // com.tencent.tencentmap.mapsdk.maps.model.IAnimatorModel.IAnimatorEndListener
        public final void onAnimatorEnd() {
            sd.this.a(VisualLayer.OnLayerStatusChangedListener.EventType.ON_TRANSLATEANIMATION_COMPLETE, JsonUtils.modelToJsonString(new EventParamsModelClass.TranslateAnimationCompleteEventParams(sd.this.f32760l)));
        }
    }

    public sd(VisualLayerOptions visualLayerOptions) {
        String strSubstring = visualLayerOptions.getLayerId().substring(0, visualLayerOptions.getLayerId().lastIndexOf("_") == -1 ? visualLayerOptions.getLayerId().length() : visualLayerOptions.getLayerId().lastIndexOf("_"));
        this.f32761m = strSubstring;
        int iIntValue = visualLayerOptions.getLayerId().lastIndexOf("_") != -1 ? Integer.valueOf(visualLayerOptions.getLayerId().substring(visualLayerOptions.getLayerId().lastIndexOf("_") + 1)).intValue() : 0;
        if (iIntValue == 0) {
            this.f32760l = strSubstring;
        } else {
            this.f32760l = strSubstring + "_" + iIntValue;
        }
        a(visualLayerOptions);
    }

    private <T extends el> T c() {
        return (T) this.f32763o;
    }

    private String d() {
        return this.f32761m;
    }

    @Override // com.tencent.map.sdk.comps.vis.VisualLayer
    public final void addLayerStatusChangedListener(VisualLayer.OnLayerStatusChangedListener onLayerStatusChangedListener) {
        if (this.f32753e == null) {
            this.f32753e = new ArrayList();
        }
        this.f32753e.remove(onLayerStatusChangedListener);
        this.f32753e.add(onLayerStatusChangedListener);
    }

    @Override // com.tencent.map.sdk.comps.vis.VisualLayer
    public final void clearCache() {
        ee eeVar;
        if (isRemoved() || TextUtils.isEmpty(this.f32760l) || (eeVar = this.f32752d) == null) {
            return;
        }
        eeVar.c(this.f32760l);
    }

    @Override // com.tencent.map.sdk.comps.vis.VisualLayer
    public final VisualLayer copy() {
        ee eeVar = this.f32752d;
        if (eeVar == null) {
            return null;
        }
        return this.f32752d.a(new VisualLayerOptions(this.f32761m + "_" + eeVar.a(this.f32761m)).newBuilder().setAlpha(this.f32756h).setZIndex(this.f32755g).setTimeInterval(this.f32750a).setClickEnable(this.f32759k).build());
    }

    @Override // com.tencent.map.sdk.comps.vis.VisualLayer, com.tencent.tencentmap.mapsdk.maps.model.VectorOverlay
    public final void enableClick(boolean z16) {
        if (this.f32759k != z16) {
            this.f32759k = z16;
            VectorOverlay vectorOverlay = this.f32762n;
            if (vectorOverlay != null) {
                vectorOverlay.enableClick(z16);
            }
        }
    }

    @Override // com.tencent.map.sdk.comps.vis.VisualLayer
    public final String executeCommand(TencentMap tencentMap, String str) {
        CommandFunctionModelClass.BaseCommandFunction baseCommandFunctionA = sh.a(str);
        if (baseCommandFunctionA == null) {
            return sh.a(new ReturnInfoModelClass.ErrorReturnInfo(ReturnInfoModelClass.ErrorReturnInfo.ErrorMsg.jsonparse));
        }
        String str2 = baseCommandFunctionA.commandFunction;
        if (TextUtils.isEmpty(str2)) {
            return sh.a(new ReturnInfoModelClass.ErrorReturnInfo(ReturnInfoModelClass.ErrorReturnInfo.ErrorMsg.unsupported));
        }
        LogUtil.b(kx.f31662y, "executeCommand functionType: [" + str2 + "]");
        CommandFunctionModelClass.BaseCommandFunction baseCommandFunctionA2 = sh.a(str, str2);
        VectorOverlay vectorOverlay = this.f32762n;
        if (vectorOverlay == null) {
            return sh.a(new ReturnInfoModelClass.ErrorReturnInfo(ReturnInfoModelClass.ErrorReturnInfo.ErrorMsg.internal.bindErrorMsg("mOverlay is null")));
        }
        ReturnInfoModelClass.ReturnStatus returnStatusExecuteCommandFunction = vectorOverlay.executeCommandFunction(baseCommandFunctionA2);
        LogUtil.b(kx.f31662y, "executeCommand returnJson:" + sh.a(returnStatusExecuteCommandFunction));
        return sh.a(returnStatusExecuteCommandFunction);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.VectorOverlay
    public final ReturnInfoModelClass.ReturnStatus executeCommandFunction(CommandFunctionModelClass.BaseCommandFunction baseCommandFunction) {
        VectorOverlay vectorOverlay = this.f32762n;
        if (vectorOverlay != null) {
            return vectorOverlay.executeCommandFunction(baseCommandFunction);
        }
        return null;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Alphable
    public final float getAlpha() {
        return this.f32756h;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.IOverlay
    public final String getId() {
        return this.f32760l;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Levelable
    public final int getLevel() {
        return this.f32754f;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.VectorOverlay
    public final String getType() {
        VectorOverlay vectorOverlay = this.f32762n;
        return vectorOverlay == null ? "" : vectorOverlay.getType();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Levelable
    public final int getZIndex() {
        return this.f32755g;
    }

    @Override // com.tencent.map.sdk.comps.vis.VisualLayer, com.tencent.tencentmap.mapsdk.maps.model.VectorOverlay
    public final boolean isClickEnabled() {
        VectorOverlay vectorOverlay = this.f32762n;
        if (vectorOverlay != null) {
            return vectorOverlay.isClickEnabled();
        }
        return false;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Removable
    public final boolean isRemoved() {
        return this.f32757i;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Visible
    public final boolean isVisible() {
        return this.f32758j;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Removable
    public final void releaseData() {
        if (isRemoved() || TextUtils.isEmpty(this.f32760l)) {
            return;
        }
        a();
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Removable
    public final void remove() {
        List<VisualLayer.OnLayerStatusChangedListener> list = this.f32753e;
        if (list != null) {
            list.clear();
            this.f32753e = null;
        }
        a();
        ee eeVar = this.f32752d;
        if (eeVar != null) {
            eeVar.b(this.f32760l);
            this.f32752d = null;
        }
        this.f32757i = true;
    }

    @Override // com.tencent.map.sdk.comps.vis.VisualLayer
    public final void removeLayerStatusChangedListener(VisualLayer.OnLayerStatusChangedListener onLayerStatusChangedListener) {
        List<VisualLayer.OnLayerStatusChangedListener> list = this.f32753e;
        if (list != null) {
            list.remove(onLayerStatusChangedListener);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Alphable
    public final void setAlpha(float f16) {
        if (this.f32756h != f16) {
            this.f32756h = f16;
            VectorOverlay vectorOverlay = this.f32762n;
            if (vectorOverlay != null) {
                vectorOverlay.setOpacity(f16);
            }
        }
    }

    @Override // com.tencent.map.sdk.comps.vis.VisualLayer, com.tencent.tencentmap.mapsdk.maps.interfaces.Levelable, com.tencent.tencentmap.mapsdk.maps.model.VectorOverlay
    public final void setLevel(int i16) {
        if (this.f32754f == i16 || i16 == 0) {
            return;
        }
        this.f32754f = i16;
        VectorOverlay vectorOverlay = this.f32762n;
        if (vectorOverlay != null) {
            vectorOverlay.setLevel(i16);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.VectorOverlay, com.tencent.tencentmap.mapsdk.maps.model.VectorHeatOverlay
    public final void setOpacity(float f16) {
        setAlpha(f16);
    }

    @Override // com.tencent.map.sdk.comps.vis.VisualLayer
    public final void setTimeInterval(int i16) {
        if (this.f32750a != i16) {
            this.f32764p = true;
            this.f32750a = i16;
            if (i16 > 0 && i16 < 15) {
                this.f32750a = 15;
            }
            c(this.f32752d);
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.model.VectorOverlay, com.tencent.tencentmap.mapsdk.maps.model.VectorHeatOverlay
    public final void setVisibility(boolean z16) {
        setVisible(z16);
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Visible
    public final void setVisible(boolean z16) {
        if (this.f32758j != z16) {
            this.f32758j = z16;
            VectorOverlay vectorOverlay = this.f32762n;
            if (vectorOverlay != null) {
                vectorOverlay.setVisibility(z16);
            }
        }
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Levelable
    public final void setZIndex(int i16) {
        if (this.f32755g != i16) {
            this.f32755g = i16;
            VectorOverlay vectorOverlay = this.f32762n;
            if (vectorOverlay != null) {
                vectorOverlay.setZIndex(i16);
            }
        }
    }

    private void a(se seVar) {
        this.f32751b = seVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(ee eeVar) {
        if (eeVar == null || !this.f32764p) {
            return;
        }
        this.f32764p = false;
        int i16 = this.f32750a;
        if (i16 <= 0) {
            eeVar.g(this.f32760l);
            return;
        }
        if (i16 < 15) {
            this.f32750a = 15;
        }
        eeVar.a(this.f32760l, this.f32750a);
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [com.tencent.tencentmap.mapsdk.maps.TencentMap] */
    /* JADX WARN: Type inference failed for: r6v8, types: [com.tencent.tencentmap.mapsdk.maps.TencentMap] */
    private void d(ee eeVar) {
        LogUtil.b(kx.f31662y, "\u56fe\u5c42id[" + this.f32760l + "] #drawLayer");
        el elVar = this.f32763o;
        if (elVar == null || !elVar.c() || eeVar == null) {
            return;
        }
        el elVar2 = this.f32763o;
        se seVar = this.f32751b;
        BaseOverlayProvider baseOverlayProviderA = seVar != null ? seVar.a(elVar2) : null;
        if (baseOverlayProviderA == null) {
            LogUtil.d(kx.f31662y, "\u56fe\u5c42id[" + this.f32760l + "] \u521b\u5efaOverlayProvider\u5931\u8d25");
            a(4);
            return;
        }
        LogUtil.b(kx.f31662y, "\u56fe\u5c42id[" + this.f32760l + "] \u521b\u5efaOverlayProvider:" + baseOverlayProviderA);
        baseOverlayProviderA.setVectorOverlayLoadedListener((VectorOverlay.OnVectorOverlayLoadListener) new AnonymousClass3());
        baseOverlayProviderA.setVectorOverlayClickListener(new AnonymousClass4());
        if (baseOverlayProviderA instanceof GLModelOverlayProvider) {
            ((GLModelOverlayProvider) baseOverlayProviderA).setTransAnimatorEndListener(new AnonymousClass5());
        }
        baseOverlayProviderA.enableClick(this.f32759k);
        if (this.f32762n == null) {
            this.f32762n = eeVar.n_().f30438c.getMap().addVectorOverlay(baseOverlayProviderA);
            LogUtil.b(kx.f31662y, "\u56fe\u5c42id[" + this.f32760l + "] \u521b\u5efaOverlay:" + this.f32762n);
            return;
        }
        eeVar.n_().f30438c.getMap().updateVectorOverlay(this.f32762n, baseOverlayProviderA);
        LogUtil.b(kx.f31662y, "\u56fe\u5c42id[" + this.f32760l + "] \u66f4\u65b0Overlay:" + this.f32762n);
    }

    private int b() {
        return this.f32750a;
    }

    public final void a() {
        VectorOverlay vectorOverlay = this.f32762n;
        if (vectorOverlay != null) {
            vectorOverlay.remove();
            this.f32762n = null;
        }
    }

    public final void b(final ee eeVar) {
        if (eeVar == null) {
            return;
        }
        eeVar.b(this.f32760l, new Callback<byte[]>() { // from class: com.tencent.mapsdk.internal.sd.2
            private void a(byte[] bArr) {
                if (bArr != null && bArr.length > 0) {
                    LogUtil.b(kx.f31662y, "\u56fe\u5c42id[" + sd.this.f32760l + "] \u5237\u65b0\u56fe\u5c42\u6570\u636e[" + bArr.length + "]");
                    if (sd.this.a(bArr, true)) {
                        sd.a(sd.this, eeVar);
                        eeVar.a(sd.this.f32760l, bArr);
                    }
                }
                sd.this.c(eeVar);
            }

            @Override // com.tencent.map.tools.Callback
            public final /* synthetic */ void callback(byte[] bArr) {
                byte[] bArr2 = bArr;
                if (bArr2 != null && bArr2.length > 0) {
                    LogUtil.b(kx.f31662y, "\u56fe\u5c42id[" + sd.this.f32760l + "] \u5237\u65b0\u56fe\u5c42\u6570\u636e[" + bArr2.length + "]");
                    if (sd.this.a(bArr2, true)) {
                        sd.a(sd.this, eeVar);
                        eeVar.a(sd.this.f32760l, bArr2);
                    }
                }
                sd.this.c(eeVar);
            }
        });
    }

    private boolean b(int i16) {
        if (this.f32765q == i16) {
            return false;
        }
        int i17 = this.f32765q;
        if (i17 == 0 ? i16 > this.f32765q : !(i17 != 1 && i17 != 2 && i17 != 3 && i17 != 4 && i17 != 20)) {
            i16 = this.f32765q;
        }
        if (this.f32765q == i16) {
            return false;
        }
        this.f32765q = i16;
        return true;
    }

    @Override // com.tencent.tencentmap.mapsdk.maps.interfaces.Levelable
    public final void setZIndex(float f16) {
        setZIndex((int) f16);
    }

    public final void a(final ee eeVar) {
        this.f32752d = eeVar;
        if (eeVar.e(this.f32760l)) {
            eeVar.a(this.f32760l, new Callback<byte[]>() { // from class: com.tencent.mapsdk.internal.sd.1
                private void a(byte[] bArr) {
                    StringBuilder sb6 = new StringBuilder("\u56fe\u5c42id[");
                    sb6.append(sd.this.f32760l);
                    sb6.append("] \u8bfb\u53d6\u672c\u5730\u56fe\u5c42\u6570\u636e[");
                    sb6.append(bArr != null ? bArr.length : 0);
                    sb6.append("]");
                    LogUtil.b(kx.f31662y, sb6.toString());
                    if (bArr != null && bArr.length > 0 && sd.this.a(bArr, false)) {
                        sd.a(sd.this, eeVar);
                    }
                    sd.this.b(eeVar);
                }

                @Override // com.tencent.map.tools.Callback
                public final /* synthetic */ void callback(byte[] bArr) {
                    byte[] bArr2 = bArr;
                    StringBuilder sb6 = new StringBuilder("\u56fe\u5c42id[");
                    sb6.append(sd.this.f32760l);
                    sb6.append("] \u8bfb\u53d6\u672c\u5730\u56fe\u5c42\u6570\u636e[");
                    sb6.append(bArr2 != null ? bArr2.length : 0);
                    sb6.append("]");
                    LogUtil.b(kx.f31662y, sb6.toString());
                    if (bArr2 != null && bArr2.length > 0 && sd.this.a(bArr2, false)) {
                        sd.a(sd.this, eeVar);
                    }
                    sd.this.b(eeVar);
                }
            });
        } else if (eeVar.a()) {
            a(2);
        } else {
            eeVar.f(this.f32760l);
        }
    }

    public final void a(VisualLayerOptions visualLayerOptions) {
        if (visualLayerOptions != null) {
            setAlpha(visualLayerOptions.getAlpha());
            setLevel(visualLayerOptions.getLevel());
            setTimeInterval(visualLayerOptions.getTimeInterval());
            setVisible(visualLayerOptions.isVisible());
            setZIndex(visualLayerOptions.getZIndex());
            enableClick(visualLayerOptions.isClickEnabled());
        }
    }

    public final boolean a(byte[] bArr, boolean z16) {
        el elVar;
        el.b bVar;
        StringBuilder sb6 = new StringBuilder("\u56fe\u5c42id[");
        sb6.append(this.f32760l);
        sb6.append("] #parseLayerData[");
        sb6.append(bArr != null ? bArr.length : 0);
        sb6.append("]");
        LogUtil.b(kx.f31662y, sb6.toString());
        se seVar = this.f32751b;
        el elVarA = seVar != null ? seVar.a(bArr) : null;
        this.f32763o = elVarA;
        if (elVarA != null && this.f32752d != null && elVarA.c()) {
            el elVar2 = this.f32763o;
            String strD = this.f32752d.d(this.f32760l);
            se seVar2 = this.f32751b;
            this.f32763o = seVar2 != null ? seVar2.a(elVar2, strD) : null;
            this.f32752d.a(getId(), this.f32763o.a(), this.f32763o.b());
            LogUtil.b(kx.f31662y, "\u56fe\u5c42id[" + this.f32760l + "] \u521b\u5efaProtocol\u5bf9\u8c61\uff1a\u6210\u529f");
            return true;
        }
        if (z16 && (elVar = this.f32763o) != null && (bVar = elVar.f30730b) != null && bVar.f30749a == 0) {
            LogUtil.b(kx.f31662y, "\u56fe\u5c42id[" + this.f32760l + "] \u521b\u5efaProtocol\u5bf9\u8c61\uff1a\u7f51\u7edc\u8fd4\u56de\u6570\u636e\u7248\u672c\u65e0\u53d8\u5316, \u65e0\u9700\u66f4\u65b0\u672c\u5730\u6570\u636e");
            return false;
        }
        a(3);
        LogUtil.d(kx.f31662y, "\u56fe\u5c42id[" + this.f32760l + "] \u521b\u5efaProtocol\u5bf9\u8c61\uff1a\u5931\u8d25");
        return false;
    }

    private el a(byte[] bArr) {
        se seVar = this.f32751b;
        if (seVar != null) {
            return seVar.a(bArr);
        }
        return null;
    }

    private el a(el elVar, String str) {
        se seVar = this.f32751b;
        if (seVar != null) {
            return seVar.a(elVar, str);
        }
        return null;
    }

    private BaseOverlayProvider a(el elVar) {
        se seVar = this.f32751b;
        if (seVar != null) {
            return seVar.a(elVar);
        }
        return null;
    }

    public final void a(final int i16) {
        LogUtil.b(kx.f31662y, "\u56fe\u5c42id[" + this.f32760l + "] notifyStatusChange want from[" + this.f32765q + "]to[" + i16 + "]");
        ko.a(new Runnable() { // from class: com.tencent.mapsdk.internal.sd.6
            @Override // java.lang.Runnable
            public final void run() {
                if (sd.a(sd.this, i16) && sd.this.f32753e != null) {
                    LogUtil.b(kx.f31662y, "\u56fe\u5c42id[" + sd.this.f32760l + "] notifyStatusChange do success");
                    ArrayList arrayList = new ArrayList(sd.this.f32753e);
                    sd.this.a(VisualLayer.OnLayerStatusChangedListener.EventType.ON_LAYER_LOAD_FINISH, JsonUtils.modelToJsonString(new EventParamsModelClass.LoadFinishEventParams(sd.this.f32760l, EventParamsModelClass.LoadFinishEventParams.LoadFinishInfo.getById(i16))));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        VisualLayer.OnLayerStatusChangedListener onLayerStatusChangedListener = (VisualLayer.OnLayerStatusChangedListener) it.next();
                        if (onLayerStatusChangedListener != null) {
                            onLayerStatusChangedListener.onLayerLoadFinish(i16);
                        }
                    }
                }
            }
        }, 10L);
    }

    public final void a(final String str, final String str2) {
        ko.a(new Runnable() { // from class: com.tencent.mapsdk.internal.sd.7
            @Override // java.lang.Runnable
            public final void run() {
                if (sd.this.f32753e == null) {
                    return;
                }
                Iterator it = new ArrayList(sd.this.f32753e).iterator();
                while (it.hasNext()) {
                    VisualLayer.OnLayerStatusChangedListener onLayerStatusChangedListener = (VisualLayer.OnLayerStatusChangedListener) it.next();
                    if (onLayerStatusChangedListener != null) {
                        onLayerStatusChangedListener.onEvent(this, str, str2);
                    }
                }
            }
        }, 10L);
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [com.tencent.tencentmap.mapsdk.maps.TencentMap] */
    /* JADX WARN: Type inference failed for: r6v7, types: [com.tencent.tencentmap.mapsdk.maps.TencentMap] */
    public static /* synthetic */ void a(sd sdVar, ee eeVar) {
        LogUtil.b(kx.f31662y, "\u56fe\u5c42id[" + sdVar.f32760l + "] #drawLayer");
        el elVar = sdVar.f32763o;
        if (elVar == null || !elVar.c() || eeVar == null) {
            return;
        }
        el elVar2 = sdVar.f32763o;
        se seVar = sdVar.f32751b;
        BaseOverlayProvider baseOverlayProviderA = seVar != null ? seVar.a(elVar2) : null;
        if (baseOverlayProviderA == null) {
            LogUtil.d(kx.f31662y, "\u56fe\u5c42id[" + sdVar.f32760l + "] \u521b\u5efaOverlayProvider\u5931\u8d25");
            sdVar.a(4);
            return;
        }
        LogUtil.b(kx.f31662y, "\u56fe\u5c42id[" + sdVar.f32760l + "] \u521b\u5efaOverlayProvider:" + baseOverlayProviderA);
        baseOverlayProviderA.setVectorOverlayLoadedListener((VectorOverlay.OnVectorOverlayLoadListener) sdVar.new AnonymousClass3());
        baseOverlayProviderA.setVectorOverlayClickListener(sdVar.new AnonymousClass4());
        if (baseOverlayProviderA instanceof GLModelOverlayProvider) {
            ((GLModelOverlayProvider) baseOverlayProviderA).setTransAnimatorEndListener(sdVar.new AnonymousClass5());
        }
        baseOverlayProviderA.enableClick(sdVar.f32759k);
        if (sdVar.f32762n == null) {
            sdVar.f32762n = eeVar.n_().f30438c.getMap().addVectorOverlay(baseOverlayProviderA);
            LogUtil.b(kx.f31662y, "\u56fe\u5c42id[" + sdVar.f32760l + "] \u521b\u5efaOverlay:" + sdVar.f32762n);
            return;
        }
        eeVar.n_().f30438c.getMap().updateVectorOverlay(sdVar.f32762n, baseOverlayProviderA);
        LogUtil.b(kx.f31662y, "\u56fe\u5c42id[" + sdVar.f32760l + "] \u66f4\u65b0Overlay:" + sdVar.f32762n);
    }

    public static /* synthetic */ boolean a(sd sdVar, int i16) {
        if (sdVar.f32765q == i16) {
            return false;
        }
        int i17 = sdVar.f32765q;
        if (i17 == 0 ? i16 > sdVar.f32765q : !(i17 != 1 && i17 != 2 && i17 != 3 && i17 != 4 && i17 != 20)) {
            i16 = sdVar.f32765q;
        }
        if (sdVar.f32765q == i16) {
            return false;
        }
        sdVar.f32765q = i16;
        return true;
    }
}
