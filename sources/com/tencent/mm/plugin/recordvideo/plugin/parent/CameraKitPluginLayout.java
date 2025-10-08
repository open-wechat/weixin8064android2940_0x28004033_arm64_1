package com.tencent.mm.plugin.recordvideo.plugin.parent;

import ah0.v;
import am0.h;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.b0;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.ok;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import ei3.t;
import f50.j;
import jp1.u;
import ki3.b;
import ki3.r3;
import ki3.s3;
import ki3.x3;
import ki3.y3;
import kk3.c0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;
import oh5.f0;
import org.chromium.base.BaseSwitches;
import ql0.c;
import uh5.a;
import ui3.d;
import ui3.e;
import ui3.g;
import ui3.i;
import ui3.m;
import wi3.l;
import yt4.e1;
import yt4.h0;
import yt4.n0;

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001\u000bB\u001b\u0012\u0006\u0010S\u001a\u00020R\u0012\n\b\u0002\u0010U\u001a\u0004\u0018\u00010T\u00a2\u0006\u0004\bV\u0010WJ\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0014J\u0010\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\b\u0010\u000f\u001a\u00020\u000eH\u0016R\u001a\u0010\u0015\u001a\u00020\u00108\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\u00168\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR$\u0010#\u001a\u0004\u0018\u00010\u001c8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010)\u001a\u00020$8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010/\u001a\u00020*8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u00105\u001a\u0002008\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R$\u0010=\u001a\u0004\u0018\u0001068\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010E\u001a\u0004\u0018\u00010>8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010M\u001a\u00020F8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010Q\u001a\u00020F8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\bN\u0010H\u001a\u0004\bO\u0010J\"\u0004\bP\u0010L\u00a8\u0006X"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/parent/CameraKitPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/RecordCheckAudioPermissionPluginLayout;", "Lui3/z;", "Landroidx/lifecycle/y;", "Lf50/j;", "Lql0/c;", "", "visible", "Loh5/f0;", "setPluginVisibility", "getLayoutId", "Lui3/c;", "callback", "setMediaRecordSuccessDelegate", "Landroidx/lifecycle/o;", "getLifecycle", "Lwi3/l;", "o", "Lwi3/l;", "getRecorder", "()Lwi3/l;", "recorder", "Lem0/j;", "p", "Lem0/j;", "getCameraUsage", "()Lem0/j;", "cameraUsage", "Lki3/b;", "q", "Lki3/b;", "getRecordPlugin", "()Lki3/b;", "setRecordPlugin", "(Lki3/b;)V", "recordPlugin", "Lki3/y3;", "r", "Lki3/y3;", "getCameraSwitchPlugin", "()Lki3/y3;", "cameraSwitchPlugin", "Lki3/s3;", "s", "Lki3/s3;", "getClosePlugin", "()Lki3/s3;", "closePlugin", "Lki3/x3;", "t", "Lki3/x3;", "getOrientationPlugin", "()Lki3/x3;", "orientationPlugin", "Luh3/y;", "u", "Luh3/y;", "getNavigator", "()Luh3/y;", "setNavigator", "(Luh3/y;)V", "navigator", "Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", BaseSwitches.V, "Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "getConfigProvider", "()Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "setConfigProvider", "(Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;)V", "configProvider", "", "w", "Z", "getEnableLandscape", "()Z", "setEnableLandscape", "(Z)V", "enableLandscape", "z", "getIgnoreLifeCycle", "setIgnoreLifeCycle", "ignoreLifeCycle", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public class CameraKitPluginLayout extends RecordCheckAudioPermissionPluginLayout implements y, j, c {
    public static final /* synthetic */ int A = 0;

    /* renamed from: n */
    public final b0 f146573n;

    /* renamed from: o, reason: from kotlin metadata */
    public final l recorder;

    /* renamed from: p, reason: from kotlin metadata */
    public final em0.j cameraUsage;

    /* renamed from: q, reason: from kotlin metadata */
    public b recordPlugin;

    /* renamed from: r, reason: from kotlin metadata */
    public final y3 cameraSwitchPlugin;

    /* renamed from: s, reason: from kotlin metadata */
    public final s3 closePlugin;

    /* renamed from: t, reason: from kotlin metadata */
    public final x3 orientationPlugin;

    /* renamed from: u, reason: from kotlin metadata */
    public uh3.y navigator;

    /* renamed from: v */
    public RecordConfigProvider configProvider;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean enableLandscape;

    /* renamed from: x */
    public VideoTransPara f146583x;

    /* renamed from: y */
    public long f146584y;

    /* renamed from: z, reason: from kotlin metadata */
    public boolean ignoreLifeCycle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraKitPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f146573n = new b0(this);
        this.recorder = new l(false, 1, null);
        x3 x3Var = new x3(context);
        this.orientationPlugin = x3Var;
        LayoutInflater.from(context).inflate(getLayoutId(), (ViewGroup) this, true);
        KeyEvent.Callback callbackFindViewById = findViewById(R.id.b5a);
        o.f(callbackFindViewById, "findViewById(...)");
        em0.j jVar = (em0.j) callbackFindViewById;
        this.cameraUsage = jVar;
        jVar.m0(this);
        jVar.setCustomRender(this);
        kotlinx.coroutines.l.d(getScope(), null, null, new g(this, null), 3, null);
        View viewFindViewById = findViewById(R.id.ntp);
        o.f(viewFindViewById, "findViewById(...)");
        y3 y3Var = new y3((ImageView) viewFindViewById, this);
        this.cameraSwitchPlugin = y3Var;
        View viewFindViewById2 = findViewById(R.id.bzo);
        o.f(viewFindViewById2, "findViewById(...)");
        s3 s3Var = new s3((WeImageView) viewFindViewById2, this);
        this.closePlugin = s3Var;
        x3Var.f290317g = this;
        getPluginList().add(s3Var);
        getPluginList().add(y3Var);
        getPluginList().add(x3Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object B(com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout r32, kotlin.coroutines.Continuation r33) {
        /*
            r0 = r32
            r1 = r33
            r32.getClass()
            boolean r2 = r1 instanceof ui3.n
            if (r2 == 0) goto L1a
            r2 = r1
            ui3.n r2 = (ui3.n) r2
            int r3 = r2.f373159h
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1a
            int r3 = r3 - r4
            r2.f373159h = r3
            goto L1f
        L1a:
            ui3.n r2 = new ui3.n
            r2.<init>(r0, r1)
        L1f:
            r9 = r2
            java.lang.Object r1 = r9.f373157f
            uh5.a r2 = uh5.a.f373049d
            int r3 = r9.f373159h
            r12 = 1
            if (r3 == 0) goto L42
            if (r3 != r12) goto L3a
            java.lang.Object r0 = r9.f373156e
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r2 = r9.f373155d
            com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout r2 = (com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout) r2
            kotlin.ResultKt.throwOnFailure(r1)
            r23 = r0
            r0 = r2
            goto L6d
        L3a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L42:
            kotlin.ResultKt.throwOnFailure(r1)
            com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r1 = r0.configProvider
            kotlin.jvm.internal.o.d(r1)
            java.lang.String r1 = r1.D
            em0.j r3 = r0.cameraUsage
            r4 = 0
            r5 = 1920(0x780, float:2.69E-42)
            ki3.x3 r6 = r0.orientationPlugin
            int r6 = r6.f290316f
            kotlin.jvm.internal.o.d(r1)
            boolean r8 = r0.enableLandscape
            r10 = 1
            r11 = 0
            r9.f373155d = r0
            r9.f373156e = r1
            r9.f373159h = r12
            r7 = r1
            java.lang.Object r3 = em0.j.j0(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r3 != r2) goto L6a
            goto Lad
        L6a:
            r23 = r1
            r1 = r3
        L6d:
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            if (r1 != 0) goto Lab
            kotlin.jvm.internal.o.d(r23)
            fn0.b r1 = new fn0.b
            r13 = r1
            r14 = 0
            r15 = 0
            r16 = 1
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 65019(0xfdfb, float:9.1111E-41)
            r31 = 0
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            r0.getClass()
            uh3.y r0 = r0.navigator
            if (r0 == 0) goto Lab
            vh3.h r0 = (vh3.h) r0
            r0.e(r12, r1)
        Lab:
            oh5.f0 r2 = oh5.f0.f319900a
        Lad:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout.B(com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void setPluginVisibility(int i16) {
        this.closePlugin.setVisibility(i16);
        this.cameraSwitchPlugin.setVisibility(i16);
        b bVar = this.recordPlugin;
        if (bVar != null) {
            bVar.setVisibility(i16);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout
    public void A(boolean z16) {
        m2.j("MicroMsg.CameraKitPluginLayout", "updateRecordTipByAudioPermission: permission=" + z16, null);
        this.recorder.i(z16 ^ true);
        if (z16) {
            b bVar = this.recordPlugin;
            if (bVar != null) {
                bVar.a();
                return;
            }
            return;
        }
        b bVar2 = this.recordPlugin;
        if (bVar2 != null) {
            bVar2.i(new ui3.o(this));
        }
    }

    public Object C(oh5.l lVar, Continuation continuation) {
        Object objG;
        int iOrdinal = ((em0.g) lVar.f319907d).ordinal();
        f0 f0Var = f0.f319900a;
        if (iOrdinal == 1) {
            o0 o0Var = p1.f293214a;
            objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new e(this, null), continuation);
            if (objG != a.f373049d) {
                return f0Var;
            }
        } else {
            if (iOrdinal != 2) {
                return f0Var;
            }
            Bundle bundle = (Bundle) lVar.f319908e;
            boolean z16 = bundle != null ? bundle.getBoolean("camera_boolean") : false;
            o0 o0Var2 = p1.f293214a;
            objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new d(this, z16, null), continuation);
            if (objG != a.f373049d) {
                return f0Var;
            }
        }
        return objG;
    }

    public boolean D() {
        return !(this instanceof ProfessionalCameraKitPluginLayout);
    }

    public b E() {
        return new r3(this, this);
    }

    public void F() {
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        RecordConfigProvider recordConfigProvider = this.configProvider;
        int i16 = -1;
        int i17 = recordConfigProvider != null ? recordConfigProvider.F : -1;
        int i18 = (recordConfigProvider == null || (bundle3 = recordConfigProvider.M) == null) ? -1 : bundle3.getInt("key_sub_scene", -1);
        RecordConfigProvider recordConfigProvider2 = this.configProvider;
        boolean z16 = ((recordConfigProvider2 == null || (bundle2 = recordConfigProvider2.M) == null) ? 2 : bundle2.getInt("key_camera_select", 2)) == 2;
        RecordConfigProvider recordConfigProvider3 = this.configProvider;
        if (recordConfigProvider3 != null && (bundle = recordConfigProvider3.M) != null) {
            i16 = bundle.getInt("key_camera_instance", -1);
        }
        int i19 = i16;
        Context context = getContext();
        o.f(context, "getContext(...)");
        this.cameraUsage.n(context, new h(null, new am0.c(i19, 0, 0, null, null, z16, 30, null), new am0.g(i17, i18), new am0.b(false, false, false, false, false, 31, null), 1, null));
    }

    @Override // ql0.c
    public Object a(Continuation continuation) {
        Object objA = this.recorder.a(continuation);
        return objA == a.f373049d ? objA : f0.f319900a;
    }

    @Override // ql0.c
    public Object f(Continuation continuation) {
        Object objF = this.recorder.f(continuation);
        return objF == a.f373049d ? objF : f0.f319900a;
    }

    @Override // ql0.c
    public Object g(lm0.c cVar, Continuation continuation) {
        return this.recorder.g(cVar, continuation);
    }

    public final y3 getCameraSwitchPlugin() {
        return this.cameraSwitchPlugin;
    }

    public final em0.j getCameraUsage() {
        return this.cameraUsage;
    }

    public final s3 getClosePlugin() {
        return this.closePlugin;
    }

    public final RecordConfigProvider getConfigProvider() {
        return this.configProvider;
    }

    public final boolean getEnableLandscape() {
        return this.enableLandscape;
    }

    public final boolean getIgnoreLifeCycle() {
        return this.ignoreLifeCycle;
    }

    public int getLayoutId() {
        return R.layout.og;
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f146573n;
    }

    public final uh3.y getNavigator() {
        return this.navigator;
    }

    public final x3 getOrientationPlugin() {
        return this.orientationPlugin;
    }

    public final b getRecordPlugin() {
        return this.recordPlugin;
    }

    public final l getRecorder() {
        return this.recorder;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void k(uh3.y navigator, RecordConfigProvider configProvider) {
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        m2.j("MicroMsg.CameraKitPluginLayout", "initLogic: ", null);
        super.k(navigator, configProvider);
        this.f146583x = configProvider.f146462n;
        sh3.b.f356476a.a(configProvider);
        Boolean enableVideo = configProvider.f146468t;
        o.f(enableVideo, "enableVideo");
        boolean zBooleanValue = enableVideo.booleanValue();
        t tVar = t.f221688a;
        if (zBooleanValue) {
            VideoTransPara videoParam = configProvider.f146462n;
            o.f(videoParam, "videoParam");
            tVar.c(videoParam, configProvider.F, D());
        }
        if (this.f146583x == null) {
            this.f146583x = configProvider.f146462n;
        }
        this.navigator = navigator;
        this.configProvider = configProvider;
        if (D()) {
            Point pointD = ok.d(getContext());
            if (oj.j0(a3.f181960a)) {
                pointD = oj.i(a3.f181960a);
            }
            int i16 = pointD.x;
            int i17 = pointD.y;
            VideoTransPara videoTransPara = configProvider.f146462n;
            videoTransPara.f66754e = (i17 * videoTransPara.f66753d) / i16;
            m2.j("MicroMsg.CameraKitPluginLayout", "makeRecordVideoFullScreen width:" + videoTransPara.f66753d + " height:" + videoTransPara.f66754e, null);
        }
        this.recordPlugin = E();
        c0.f290904a.a(configProvider);
        b bVar = this.recordPlugin;
        if (bVar != null) {
            bVar.g(false);
        }
        b bVar2 = this.recordPlugin;
        if (bVar2 != null) {
            bVar2.b(configProvider);
        }
        this.recorder.e(configProvider, false);
        F();
        VideoTransPara videoTransPara2 = this.f146583x;
        if (videoTransPara2 != null) {
            m2.j("MicroMsg.CameraKitPluginLayout", "report info swEnableHevc:" + videoTransPara2.K + " hwEnableHevc:" + videoTransPara2.f66752J, null);
            if (videoTransPara2.K == 1) {
                yi3.j.f437087a.f(1);
            } else if (videoTransPara2.f66752J == 1) {
                yi3.j.f437087a.f(2);
            }
        }
        yi3.j jVar = yi3.j.f437087a;
        m2.j("MicroMsg.VideoWidgetReporter", "setRecordDaemon >> type: false", null);
        yi3.j.f437088b.f57473h = 1;
        boolean zB = tVar.b();
        m2.j("MicroMsg.VideoWidgetReporter", "setRecordCpuCrop >> type: " + zB, null);
        yi3.j.f437088b.f57472g = !zB ? 1 : 0;
    }

    public void l(ui3.y status, Bundle bundle) {
        o.g(status, "status");
        m2.j("MicroMsg.CameraKitPluginLayout", "status : " + status + "  param: " + bundle, null);
        kotlinx.coroutines.l.d(getScope(), p1.f293216c, null, new m(status, this, bundle, null), 2, null);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onAttach() {
        super.onAttach();
        setPluginVisibility(0);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        StringBuilder sb6 = new StringBuilder("onConfigurationChanged orientation:");
        sb6.append(configuration != null ? Integer.valueOf(configuration.orientation) : null);
        m2.j("MicroMsg.CameraKitPluginLayout", sb6.toString(), null);
        super.onConfigurationChanged(configuration);
        boolean z16 = false;
        if (configuration != null && configuration.orientation == 2) {
            z16 = true;
        }
        if (z16) {
            this.enableLandscape = true;
        }
        RecordConfigProvider recordConfigProvider = this.configProvider;
        if (recordConfigProvider == null) {
            return;
        }
        recordConfigProvider.f146462n = this.f146583x;
        sh3.b.f356476a.a(recordConfigProvider);
        this.recorder.e(recordConfigProvider, true);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onDetach() {
        m2.j("MicroMsg.CameraKitPluginLayout", "onDetach: ", null);
        super.onDetach();
        setPluginVisibility(4);
    }

    @Override // f50.j
    public void onOrientationChange(int i16) {
        v.V(new ui3.h(this, i16));
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onPause() {
        m2.j("MicroMsg.CameraKitPluginLayout", "onPause", null);
        super.onPause();
        try {
            this.f146573n.f(androidx.lifecycle.m.ON_PAUSE);
            lp1.g.f299044a.j("SnsPublishProcess", "cameraPageStaytime_", Long.valueOf(SystemClock.elapsedRealtime() - this.f146584y), u.f281697e);
        } catch (Exception e16) {
            m2.n("MicroMsg.CameraKitPluginLayout", e16, "handleLifecycleEvent error", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onResume() {
        m2.j("MicroMsg.CameraKitPluginLayout", "onResume", null);
        super.onResume();
        this.f146584y = SystemClock.elapsedRealtime();
        if (this.ignoreLifeCycle) {
            return;
        }
        n0 n0Var = (n0) bv4.n0.c(n0.class);
        h0 h0Var = h0.CAMERA;
        boolean zNa = ((e1) n0Var).Na(h0Var);
        if (((e1) ((n0) bv4.n0.c(n0.class))).ma(h0Var, new i(zNa, this))) {
            return;
        }
        try {
            if (this.ignoreLifeCycle) {
                return;
            }
            this.f146573n.f(androidx.lifecycle.m.ON_RESUME);
        } catch (Exception e16) {
            m2.n("MicroMsg.CameraKitPluginLayout", e16, "handleLifecycleEvent error", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void q(fn0.b bVar) {
        super.q(bVar);
        yi3.h.f437076a.n("KEY_MEDIA_SOURCE_INT", 2);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BaseScopePluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void release() {
        m2.j("MicroMsg.CameraKitPluginLayout", "release: ", null);
        super.release();
        try {
            this.f146573n.f(androidx.lifecycle.m.ON_DESTROY);
        } catch (Exception e16) {
            m2.n("MicroMsg.CameraKitPluginLayout", e16, "handleLifecycleEvent error", new Object[0]);
        }
        y0.d(getScope(), this + " release.", null, 2, null);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void reset() {
        m2.j("MicroMsg.CameraKitPluginLayout", "reset: ", null);
        super.reset();
        this.recorder.h();
        b bVar = this.recordPlugin;
        if (bVar != null) {
            bVar.reset();
        }
    }

    public final void setConfigProvider(RecordConfigProvider recordConfigProvider) {
        this.configProvider = recordConfigProvider;
    }

    public final void setEnableLandscape(boolean z16) {
        this.enableLandscape = z16;
    }

    public final void setIgnoreLifeCycle(boolean z16) {
        this.ignoreLifeCycle = z16;
    }

    public final void setMediaRecordSuccessDelegate(ui3.c cVar) {
    }

    public final void setNavigator(uh3.y yVar) {
        this.navigator = yVar;
    }

    public final void setRecordPlugin(b bVar) {
        this.recordPlugin = bVar;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout
    public boolean z() {
        boolean z16 = super.z();
        this.recorder.i(!z16);
        return z16;
    }
}
