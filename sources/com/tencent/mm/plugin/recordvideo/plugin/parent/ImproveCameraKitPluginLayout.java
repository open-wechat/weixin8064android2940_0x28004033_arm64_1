package com.tencent.mm.plugin.recordvideo.plugin.parent;

import ah0.v;
import am0.c;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.CameraActionsLogStruct;
import com.tencent.mm.media.camera.view.CameraKitView;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.activity.MMRecordUI;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import ei3.p;
import ei3.q;
import em0.e;
import em0.j;
import g70.f;
import java.util.ArrayList;
import java.util.Collections;
import ki3.a4;
import ki3.b;
import ki3.z2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import li3.a;
import oh5.g;
import oh5.h;
import oh5.l;
import oh5.n;
import pp4.u;
import uh3.y;
import ui3.a0;
import ui3.b0;
import ui3.c0;
import ui3.d0;
import ui3.e0;
import ui3.f0;
import ui3.g0;
import ui3.h0;
import ui3.i0;
import ui3.k0;
import ui3.q0;
import ui3.r0;
import ui3.u0;
import vi3.n0;
import vi3.n2;
import yi3.d;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010.\u001a\u00020-\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/\u00a2\u0006\u0004\b1\u00102J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0014J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016R\u001a\u0010\u000e\u001a\u00020\t8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0014\u001a\u00020\u000f8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001d\u001a\u00020\u00158DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u001b\u0010 \u001a\u00020\u00158DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u001b\u0010#\u001a\u00020\u00158DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019R\u001b\u0010&\u001a\u00020\u00158DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u0017\u001a\u0004\b%\u0010\u0019R\u001a\u0010,\u001a\u00020'8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\u00a8\u00063"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/parent/ImproveCameraKitPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/CameraKitPluginLayout;", "Lem0/e;", "", "visible", "Loh5/f0;", "setPluginVisibility", "getLayoutId", "setPluginViewVisible", "Lli3/a;", "B", "Lli3/a;", "getKitContext", "()Lli3/a;", "kitContext", "Lki3/a4;", "C", "Lki3/a4;", "getSwitchFlashPlugin", "()Lki3/a4;", "switchFlashPlugin", "Landroid/view/View;", "D", "Loh5/g;", "getCaptureLayout", "()Landroid/view/View;", "captureLayout", ExifInterface.LONGITUDE_EAST, "getCameraView", "cameraView", "F", "getCloseView", "closeView", "G", "getCaptureHintView", "captureHintView", "H", "getCapturePermissionJumperView", "capturePermissionJumperView", "Lvi3/n2;", "I", "Lvi3/n2;", "getHintPlugin", "()Lvi3/n2;", "hintPlugin", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public class ImproveCameraKitPluginLayout extends CameraKitPluginLayout implements e {
    public static final /* synthetic */ int P = 0;

    /* renamed from: B, reason: from kotlin metadata */
    public final a kitContext;

    /* renamed from: C, reason: from kotlin metadata */
    public final a4 switchFlashPlugin;

    /* renamed from: D, reason: from kotlin metadata */
    public final g captureLayout;

    /* renamed from: E, reason: from kotlin metadata */
    public final g cameraView;

    /* renamed from: F, reason: from kotlin metadata */
    public final g closeView;

    /* renamed from: G, reason: from kotlin metadata */
    public final g captureHintView;

    /* renamed from: H, reason: from kotlin metadata */
    public final g capturePermissionJumperView;

    /* renamed from: I, reason: from kotlin metadata */
    public final n2 hintPlugin;

    /* renamed from: J, reason: collision with root package name */
    public int f146608J;
    public int K;
    public int L;
    public int M;
    public q2 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImproveCameraKitPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        a aVar = new a(this, getCameraUsage());
        this.kitContext = aVar;
        View viewFindViewById = findViewById(R.id.g7z);
        o.f(viewFindViewById, "findViewById(...)");
        this.switchFlashPlugin = new a4((WeImageView) viewFindViewById, this);
        this.captureLayout = h.a(new d0(this));
        this.cameraView = h.a(new b0(this));
        this.closeView = h.a(new f0(this));
        this.captureHintView = h.a(new c0(this));
        this.capturePermissionJumperView = h.a(new e0(this));
        this.hintPlugin = new n2(this, this, aVar);
        this.f146608J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
    }

    public static final void G(ImproveCameraKitPluginLayout improveCameraKitPluginLayout) {
        Bundle bundle;
        Bundle bundle2;
        boolean zA = improveCameraKitPluginLayout.getOrientationPlugin().a();
        if (!improveCameraKitPluginLayout.getEnableLandscape() && zA) {
            RecordConfigProvider configProvider = improveCameraKitPluginLayout.getConfigProvider();
            if (configProvider == null || (bundle2 = configProvider.M) == null) {
                return;
            }
            bundle2.putInt("key_preview_location_type", 2);
            bundle2.putInt("key_preview_margin_top", 0);
            return;
        }
        RecordConfigProvider configProvider2 = improveCameraKitPluginLayout.getConfigProvider();
        if (configProvider2 == null || (bundle = configProvider2.M) == null) {
            return;
        }
        bundle.putInt("key_preview_location_type", improveCameraKitPluginLayout.f146608J);
        bundle.putInt("key_preview_margin_top", improveCameraKitPluginLayout.K);
        bundle.putInt("key_back_margin_top", improveCameraKitPluginLayout.L);
        bundle.putInt("key_edit_control_margin_bottom", improveCameraKitPluginLayout.M);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object H(com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout r35, kotlin.coroutines.Continuation r36) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout.H(com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout
    public void A(boolean z16) {
        getRecorder().i(!z16);
        if (z16) {
            m2.j("MicroMsg.ImproveCameraKitPluginLayout", "updateRecordTipByAudioPermission to hide", null);
            this.kitContext.L3(new n0(2, 1, null, 4, null));
        } else {
            m2.j("MicroMsg.ImproveCameraKitPluginLayout", "updateRecordTipByAudioPermission to show", null);
            this.hintPlugin.d(new u0(this));
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout
    public Object C(l lVar, Continuation continuation) {
        Object objC;
        int i16 = a0.f373088a[((em0.g) lVar.f319907d).ordinal()];
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 1) {
            o0 o0Var = p1.f293214a;
            objC = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new g0(lVar, this, null), continuation);
            if (objC != uh5.a.f373049d) {
                return f0Var;
            }
        } else {
            objC = super.C(lVar, continuation);
            if (objC != uh5.a.f373049d) {
                return f0Var;
            }
        }
        return objC;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout
    public boolean D() {
        return false;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout
    public b E() {
        return new z2(this, this, this.kitContext);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout
    public void F() {
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        RecordConfigProvider configProvider = getConfigProvider();
        int i16 = -1;
        int i17 = configProvider != null ? configProvider.F : -1;
        RecordConfigProvider configProvider2 = getConfigProvider();
        int i18 = (configProvider2 == null || (bundle3 = configProvider2.M) == null) ? -1 : bundle3.getInt("key_sub_scene", -1);
        RecordConfigProvider configProvider3 = getConfigProvider();
        boolean z16 = ((configProvider3 == null || (bundle2 = configProvider3.M) == null) ? 2 : bundle2.getInt("key_camera_select", 2)) == 2;
        RecordConfigProvider configProvider4 = getConfigProvider();
        if (configProvider4 != null && (bundle = configProvider4.M) != null) {
            i16 = bundle.getInt("key_camera_instance", -1);
        }
        int i19 = i16;
        j cameraUsage = getCameraUsage();
        Context context = getContext();
        o.f(context, "getContext(...)");
        cameraUsage.n(context, new am0.h(null, new c(i19, 0, 0, null, null, z16, 30, null), new am0.g(i17, i18), new am0.b(true, true, true, false, false, 24, null), 1, null));
    }

    public int I() {
        return 0;
    }

    public void J() {
        getPluginList().add(this.switchFlashPlugin);
        getPluginList().add(this.hintPlugin);
    }

    public final void K(int i16, int i17) {
        yi3.e eVar = yi3.e.f437068a;
        eVar.a(i16);
        View cameraView = getCameraView();
        o.e(cameraView, "null cannot be cast to non-null type com.tencent.mm.media.camera.view.CameraKitView");
        eVar.b(((CameraKitView) cameraView).getCurrentExpo());
        eVar.g(this.switchFlashPlugin.f289944f == ki3.c.f289970d ? 1 : 2);
        eVar.f(getCameraSwitchPlugin().f290328h ? 1 : 2);
        eVar.e(i17);
    }

    @Override // em0.e
    public void e() {
        StringBuilder sb6 = new StringBuilder("setSwitchCameraByDoubleClickCount >> ");
        CameraActionsLogStruct cameraActionsLogStruct = yi3.e.f437069b;
        sb6.append(cameraActionsLogStruct != null ? Long.valueOf(cameraActionsLogStruct.f52799l) : null);
        sb6.append(", ");
        CameraActionsLogStruct cameraActionsLogStruct2 = yi3.e.f437069b;
        sb6.append(cameraActionsLogStruct2 != null ? cameraActionsLogStruct2.f52802o : null);
        m2.j("MicroMsg.ImproveRecordReporter", sb6.toString(), null);
        CameraActionsLogStruct cameraActionsLogStruct3 = yi3.e.f437069b;
        if (cameraActionsLogStruct3 != null) {
            cameraActionsLogStruct3.f52799l++;
        }
    }

    public final View getCameraView() {
        Object value = ((n) this.cameraView).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View getCaptureHintView() {
        Object value = ((n) this.captureHintView).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View getCaptureLayout() {
        Object value = ((n) this.captureLayout).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View getCapturePermissionJumperView() {
        Object value = ((n) this.capturePermissionJumperView).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View getCloseView() {
        Object value = ((n) this.closeView).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    public final n2 getHintPlugin() {
        return this.hintPlugin;
    }

    public final a getKitContext() {
        return this.kitContext;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout
    public int getLayoutId() {
        return R.layout.bkn;
    }

    public final a4 getSwitchFlashPlugin() {
        return this.switchFlashPlugin;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void k(y navigator, RecordConfigProvider configProvider) {
        int i16;
        VideoTransPara videoTransPara;
        int iA;
        int iA2;
        int i17;
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        J();
        super.k(navigator, configProvider);
        ((WeImageView) findViewById(R.id.ntp)).s(R.raw.icons_filled_improve_switch_camera, R.color.BW_100_Alpha_0_9);
        p.a(p.f221652a, 0, lk.a(a3.f181960a, 116), 1, null);
        q qVar = p.f221655d;
        m2.j("MicroMsg.ImproveCameraKitPluginLayout", "initViewWithRadioStrategy >> " + qVar, null);
        if (qVar == null) {
            i16 = 0;
        } else {
            int iOrdinal = qVar.ordinal();
            if (iOrdinal == 0) {
                int I = p.f221656e - I();
                int iA3 = I - lk.a(a3.f181960a, 108);
                if (iA3 < 0) {
                    m2.e("MicroMsg.ImproveCameraKitPluginLayout", "gotoTopRatioHandler xStrategy is small than xToRealHeight >> " + I + ", " + iA3, null);
                } else {
                    int i18 = p.f221654c;
                    float f16 = i18 + (iA3 / 2.0f);
                    ViewGroup.LayoutParams layoutParams = getCaptureLayout().getLayoutParams();
                    o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                    int i19 = (int) f16;
                    layoutParams2.bottomMargin = i19;
                    getCaptureLayout().setLayoutParams(layoutParams2);
                    ViewGroup.LayoutParams layoutParams3 = getCaptureHintView().getLayoutParams();
                    o.e(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                    layoutParams4.bottomMargin = iA3;
                    getCaptureHintView().setLayoutParams(layoutParams4);
                    ViewGroup.LayoutParams layoutParams5 = getCapturePermissionJumperView().getLayoutParams();
                    o.e(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
                    layoutParams6.bottomMargin = iA3;
                    getCapturePermissionJumperView().setLayoutParams(layoutParams6);
                    m2.j("MicroMsg.ImproveCameraKitPluginLayout", "gotoTopRatioHandler >> " + i18 + ", " + I + ", " + iA3 + ", " + f16, null);
                    this.f146608J = 1;
                    i16 = 0;
                    this.K = 0;
                    this.L = lk.a(getContext(), 56);
                    this.M = i19 + ((lk.a(a3.f181960a, 108) - lk.a(getContext(), 30)) / 2);
                }
            } else if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    int I2 = p.f221657f - I();
                    int i26 = p.f221654c;
                    int i27 = p.f221659h;
                    int i28 = (I2 - i26) - i27;
                    if (I2 == 0 || i27 == 0 || i28 < 0) {
                        m2.e("MicroMsg.ImproveCameraKitPluginLayout", "gotoBottomRatioHandler data is error >> " + i26 + ", " + I2 + ", " + i27, null);
                    } else {
                        ViewGroup.LayoutParams layoutParams7 = getCameraView().getLayoutParams();
                        o.e(layoutParams7, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) layoutParams7;
                        layoutParams8.topMargin = i28;
                        getCameraView().setLayoutParams(layoutParams8);
                        int iA4 = lk.a(getContext(), 24) + i26;
                        ViewGroup.LayoutParams layoutParams9 = getCaptureLayout().getLayoutParams();
                        o.e(layoutParams9, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        RelativeLayout.LayoutParams layoutParams10 = (RelativeLayout.LayoutParams) layoutParams9;
                        layoutParams10.bottomMargin = iA4;
                        getCaptureLayout().setLayoutParams(layoutParams10);
                        m2.j("MicroMsg.ImproveCameraKitPluginLayout", "gotoBottomRatioHandler >> " + i26 + ", " + I2 + ", " + iA4 + ", " + i28, null);
                        this.f146608J = 3;
                        this.K = i28;
                        this.L = lk.a(getContext(), 56);
                        this.M = iA4 + ((lk.a(a3.f181960a, 108) - lk.a(getContext(), 30)) / 2);
                    }
                }
                i16 = 0;
            } else {
                int I3 = p.f221657f - I();
                int iA5 = lk.a(a3.f181960a, 88);
                int i29 = p.f221654c;
                int i36 = p.f221659h;
                if (I3 == 0 || iA5 == 0 || i36 == 0) {
                    m2.e("MicroMsg.ImproveCameraKitPluginLayout", "gotoCenterRatioHandler data is error " + I3 + ", " + iA5 + ", " + i29 + ", " + i36, null);
                } else {
                    float f17 = (I3 - i36) / 2.0f;
                    float fA = (lk.a(a3.f181960a, 116) - lk.a(a3.f181960a, 108)) / 2.0f;
                    if (f17 > 0.0f) {
                        ViewGroup.LayoutParams layoutParams11 = getCameraView().getLayoutParams();
                        o.e(layoutParams11, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        RelativeLayout.LayoutParams layoutParams12 = (RelativeLayout.LayoutParams) layoutParams11;
                        i17 = (int) f17;
                        layoutParams12.topMargin = i17;
                        getCameraView().setLayoutParams(layoutParams12);
                        iA = lk.a(getContext(), 24) + i17;
                        iA2 = lk.a(getContext(), 24) + ((int) fA);
                    } else {
                        iA = lk.a(getContext(), 24);
                        iA2 = lk.a(getContext(), 24);
                        i17 = (int) fA;
                    }
                    int i37 = iA2 + i17;
                    ViewGroup.LayoutParams layoutParams13 = getCloseView().getLayoutParams();
                    o.e(layoutParams13, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams14 = (RelativeLayout.LayoutParams) layoutParams13;
                    layoutParams14.topMargin = iA;
                    getCloseView().setLayoutParams(layoutParams14);
                    boolean z16 = i37 < i29;
                    if (z16) {
                        i37 = ((int) fA) + i29;
                    }
                    ViewGroup.LayoutParams layoutParams15 = getCaptureLayout().getLayoutParams();
                    o.e(layoutParams15, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams16 = (RelativeLayout.LayoutParams) layoutParams15;
                    layoutParams16.bottomMargin = i37;
                    getCaptureLayout().setLayoutParams(layoutParams16);
                    m2.j("MicroMsg.ImproveCameraKitPluginLayout", "gotoCenterRatioHandler >> " + I3 + ", " + iA5 + ", " + i29 + ", " + f17 + ", " + fA + ", " + iA + ", " + i37 + ", " + z16 + ", " + i36 + ' ', null);
                    this.f146608J = 2;
                    this.K = 0;
                    this.L = iA;
                    this.M = i37 + ((lk.a(a3.f181960a, 108) - lk.a(getContext(), 30)) / 2);
                }
            }
            i16 = 0;
        }
        RecordConfigProvider configProvider2 = getConfigProvider();
        if (configProvider2 != null && (videoTransPara = configProvider2.f146462n) != null) {
            videoTransPara.f66754e = (videoTransPara.f66753d * 16) / 9;
            m2.j("MicroMsg.ImproveCameraKitPluginLayout", "updateRecordVideoParams width:" + videoTransPara.f66753d + " height:" + videoTransPara.f66754e, null);
        }
        View cameraView = getCameraView();
        o.e(cameraView, "null cannot be cast to non-null type com.tencent.mm.media.camera.view.CameraKitView");
        ((CameraKitView) cameraView).setDoubleClickCallback(this);
        String strValueOf = String.valueOf(System.currentTimeMillis());
        o.g(strValueOf, "<set-?>");
        yi3.e.f437071d = strValueOf;
        VideoCaptureReportInfo videoCaptureReportInfo = configProvider.I;
        String str = videoCaptureReportInfo != null ? videoCaptureReportInfo.f146486q : null;
        if (str == null) {
            str = "";
        }
        yi3.e.f437072e = str;
        yi3.e.f437073f = videoCaptureReportInfo != null ? videoCaptureReportInfo.f146487r : i16;
        d.f437063b = true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, ui3.z
    public void l(ui3.y status, Bundle bundle) {
        o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 5) {
            Context context = getContext();
            o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.activity.MMRecordUI");
            ((MMRecordUI) context).P6(false);
            this.N = kotlinx.coroutines.l.d(getScope(), null, null, new k0(this, null), 3, null);
            return;
        }
        if (iOrdinal == 6) {
            kotlinx.coroutines.l.d(getScope(), null, null, new ui3.o0(this, null), 3, null);
            return;
        }
        if (iOrdinal == 8) {
            kotlinx.coroutines.l.d(getScope(), null, null, new r0(this, null), 3, null);
            return;
        }
        if (iOrdinal == 15) {
            Context context2 = getContext();
            o.e(context2, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.activity.MMRecordUI");
            ((MMRecordUI) context2).P6(false);
            kotlinx.coroutines.l.d(getScope(), null, null, new q0(this, null), 3, null);
            return;
        }
        if (iOrdinal != 30) {
            super.l(status, bundle);
            return;
        }
        Context context3 = getContext();
        o.e(context3, "null cannot be cast to non-null type com.tencent.mm.plugin.recordvideo.activity.MMRecordUI");
        ((MMRecordUI) context3).P6(false);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onAttach() {
        VideoCaptureReportInfo videoCaptureReportInfo;
        m2.j("MicroMsg.ImproveCameraKitPluginLayout", "onAttach: ", null);
        b recordPlugin = getRecordPlugin();
        if (recordPlugin != null) {
            recordPlugin.f(true);
        }
        super.onAttach();
        yi3.e eVar = yi3.e.f437068a;
        eVar.d();
        RecordConfigProvider configProvider = getConfigProvider();
        eVar.c((configProvider == null || (videoCaptureReportInfo = configProvider.I) == null) ? 0 : videoCaptureReportInfo.f146476d);
        CameraActionsLogStruct cameraActionsLogStruct = yi3.e.f437069b;
        if (cameraActionsLogStruct != null) {
            cameraActionsLogStruct.f52808u = 1;
        }
        setPluginVisibility(0);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public boolean onBackPress() {
        K(0, 1);
        return super.onBackPress();
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        StringBuilder sb6 = new StringBuilder("onConfigurationChanged >> ");
        sb6.append(configuration != null ? Integer.valueOf(configuration.orientation) : null);
        m2.j("MicroMsg.ImproveCameraKitPluginLayout", sb6.toString(), null);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onDetach() {
        m2.j("MicroMsg.ImproveCameraKitPluginLayout", "onDetach: ", null);
        super.onDetach();
        setPluginVisibility(4);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, f50.j
    public void onOrientationChange(int i16) {
        v.V(new h0(this, i16));
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void reset() {
        super.reset();
        RecordConfigProvider configProvider = getConfigProvider();
        if (configProvider != null ? o.b(configProvider.f146468t, Boolean.TRUE) : false) {
            ((f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            if (u.h(getContext(), "android.permission.RECORD_AUDIO")) {
                return;
            }
            m2.j("MicroMsg.ImproveCameraKitPluginLayout", "reset to show", null);
            this.hintPlugin.d(new i0(this));
        }
    }

    public void setPluginViewVisible(int i16) {
        getClosePlugin().setVisibility(i16);
        getCameraSwitchPlugin().setVisibility(i16);
        b recordPlugin = getRecordPlugin();
        if (recordPlugin != null) {
            recordPlugin.setVisibility(i16);
        }
        if (getCameraSwitchPlugin().f290328h) {
            return;
        }
        this.switchFlashPlugin.f289942d.setVisibility(i16);
    }

    public void setPluginVisibility(int i16) {
        if (!getCameraSwitchPlugin().f290328h) {
            this.switchFlashPlugin.f289942d.setVisibility(i16);
        }
        if (i16 == 0) {
            View cameraView = getCameraView();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(cameraView, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/parent/ImproveCameraKitPluginLayout", "setPluginVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            cameraView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(cameraView, "com/tencent/mm/plugin/recordvideo/plugin/parent/ImproveCameraKitPluginLayout", "setPluginVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
