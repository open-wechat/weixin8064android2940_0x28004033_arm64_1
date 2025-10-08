package com.tencent.mm.plugin.recordvideo.plugin.professional;

import ah0.v;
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
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout;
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
import je0.c;
import ki3.b;
import ki3.r2;
import ki3.z2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import li3.a;
import oh5.f0;
import oh5.g;
import oh5.h;
import oh5.l;
import oh5.n;
import pp4.u;
import si3.n0;
import uh3.y;
import ui3.z;
import vi3.a1;
import vi3.b1;
import vi3.c6;
import vi3.d1;
import vi3.e3;
import vi3.h1;
import vi3.i0;
import vi3.i1;
import vi3.i5;
import vi3.j1;
import vi3.k1;
import vi3.l5;
import vi3.m0;
import vi3.m1;
import vi3.m4;
import vi3.n2;
import vi3.o0;
import vi3.o1;
import vi3.p0;
import vi3.q0;
import vi3.r0;
import vi3.r5;
import vi3.s;
import vi3.s0;
import vi3.s4;
import vi3.t0;
import vi3.u0;
import vi3.v0;
import vi3.w0;
import vi3.w3;
import vi3.y0;
import vi3.y3;
import vi3.z0;
import vi3.z1;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010+\u001a\u00020*\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u00a2\u0006\u0004\b.\u0010/J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0014R\u001a\u0010\u000e\u001a\u00020\t8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0014\u001a\u00020\u000f8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001d\u001a\u00020\u00158DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u001b\u0010 \u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u001b\u0010#\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019R\u001b\u0010&\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u0017\u001a\u0004\b%\u0010\u0019R\u001b\u0010)\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\u0017\u001a\u0004\b(\u0010\u0019\u00a8\u00060"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/professional/ProfessionalCameraKitPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/CameraKitPluginLayout;", "Lem0/e;", "", "visible", "Loh5/f0;", "setProfessionalPluginVisible", "setBasicPluginVisible", "getLayoutId", "Lli3/a;", "B", "Lli3/a;", "getKitContext", "()Lli3/a;", "kitContext", "Lvi3/i0;", "C", "Lvi3/i0;", "getMenuPlugin", "()Lvi3/i0;", "menuPlugin", "Landroid/view/View;", "R", "Loh5/g;", "getCaptureLayout", "()Landroid/view/View;", "captureLayout", ExifInterface.LATITUDE_SOUTH, "getCameraView", "cameraView", ExifInterface.GPS_DIRECTION_TRUE, "getIndicatorBarParent", "indicatorBarParent", "U", "getMenuBarParent", "menuBarParent", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "getTopParentLayout", "topParentLayout", ExifInterface.LONGITUDE_WEST, "getFrameShadeIv", "frameShadeIv", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public class ProfessionalCameraKitPluginLayout extends CameraKitPluginLayout implements e {

    /* renamed from: p1, reason: collision with root package name */
    public static final /* synthetic */ int f146637p1 = 0;

    /* renamed from: B, reason: from kotlin metadata */
    public final a kitContext;

    /* renamed from: C, reason: from kotlin metadata */
    public final i0 menuPlugin;
    public final l5 D;
    public final m0 E;
    public final c6 F;
    public final y3 G;
    public final s H;
    public final n2 I;

    /* renamed from: J, reason: collision with root package name */
    public final e3 f146638J;
    public final i5 K;
    public final z1 L;
    public final m4 M;
    public final n0 N;
    public final r5 P;
    public final s4 Q;

    /* renamed from: R, reason: from kotlin metadata */
    public final g captureLayout;

    /* renamed from: S, reason: from kotlin metadata */
    public final g cameraView;

    /* renamed from: T, reason: from kotlin metadata */
    public final g indicatorBarParent;

    /* renamed from: U, reason: from kotlin metadata */
    public final g menuBarParent;

    /* renamed from: V, reason: from kotlin metadata */
    public final g topParentLayout;

    /* renamed from: W, reason: from kotlin metadata */
    public final g frameShadeIv;

    /* renamed from: l1, reason: collision with root package name */
    public q2 f146639l1;

    /* renamed from: p0, reason: collision with root package name */
    public int f146640p0;

    /* renamed from: x0, reason: collision with root package name */
    public int f146641x0;

    /* renamed from: y0, reason: collision with root package name */
    public int f146642y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfessionalCameraKitPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        a aVar = new a(this, getCameraUsage());
        this.kitContext = aVar;
        this.menuPlugin = new i0(this, this, aVar);
        this.D = new l5(aVar, this);
        this.E = new m0(aVar, this, this);
        this.F = new c6(aVar, this);
        this.G = new y3(aVar, this, this);
        this.H = new s(this, this, aVar);
        this.I = new n2(this, this, aVar);
        this.f146638J = new e3(aVar, this, this);
        this.K = new i5(aVar, this, this);
        this.L = new z1(this, this, aVar);
        this.M = new m4(aVar, this, this);
        this.N = new n0(this, this, aVar);
        this.P = new r5(aVar, this, this);
        this.Q = new s4(aVar, this, this);
        this.captureLayout = h.a(new p0(this));
        this.cameraView = h.a(new o0(this));
        this.indicatorBarParent = h.a(new w0(this));
        this.menuBarParent = h.a(new z0(this));
        this.topParentLayout = h.a(new m1(this));
        this.frameShadeIv = h.a(new v0(this));
        this.f146640p0 = -1;
        this.f146641x0 = -1;
        this.f146642y0 = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object G(com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout r35, kotlin.coroutines.Continuation r36) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout.G(com.tencent.mm.plugin.recordvideo.plugin.professional.ProfessionalCameraKitPluginLayout, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void H(ProfessionalCameraKitPluginLayout professionalCameraKitPluginLayout) {
        professionalCameraKitPluginLayout.setBasicPluginVisible(4);
    }

    private final View getFrameShadeIv() {
        Object value = ((n) this.frameShadeIv).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final View getIndicatorBarParent() {
        Object value = ((n) this.indicatorBarParent).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final View getMenuBarParent() {
        Object value = ((n) this.menuBarParent).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final View getTopParentLayout() {
        Object value = ((n) this.topParentLayout).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    private final void setBasicPluginVisible(int i16) {
        getClosePlugin().setVisibility(i16);
        i0 i0Var = this.menuPlugin;
        Object value = ((n) i0Var.f382562g).getValue();
        o.f(value, "getValue(...)");
        View view = (View) value;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitMenuPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/professional/CameraKitMenuPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Object value2 = ((n) i0Var.f382561f).getValue();
        o.f(value2, "getValue(...)");
        ((WeImageView) value2).setVisibility(i16);
        View viewC = this.F.c();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(viewC, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordTopOutsideMenuPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewC.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewC, "com/tencent/mm/plugin/recordvideo/plugin/professional/RecordTopOutsideMenuPlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    private final void setProfessionalPluginVisible(int i16) {
        setBasicPluginVisible(i16);
        getCameraSwitchPlugin().setVisibility(i16);
        this.H.setVisibility(i16);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout
    public void A(boolean z16) {
        boolean z17 = !z16;
        getRecorder().i(z17);
        n0 n0Var = this.N;
        n0Var.getClass();
        m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "setMutePcm:" + z17, null);
        n0Var.f356608v = z17;
        if (z16) {
            m2.j("MicroMsg.ProfessionalCameraKitPluginLayout", "updateRecordTipByAudioPermission >> to hide", null);
            this.kitContext.L3(new vi3.n0(2, 1, null, 4, null));
        } else {
            m2.j("MicroMsg.ProfessionalCameraKitPluginLayout", "updateRecordTipByAudioPermission >> to show", null);
            this.I.d(new o1(this));
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout
    public Object C(l lVar, Continuation continuation) {
        Object objG;
        int iOrdinal = ((em0.g) lVar.f319907d).ordinal();
        f0 f0Var = f0.f319900a;
        if (iOrdinal == 2) {
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            objG = kotlinx.coroutines.l.g(b0.f293133a, new q0(lVar, this, null), continuation);
            if (objG != uh5.a.f373049d) {
                return f0Var;
            }
        } else if (iOrdinal == 3) {
            kotlinx.coroutines.o0 o0Var2 = p1.f293214a;
            objG = kotlinx.coroutines.l.g(b0.f293133a, new t0(this, null), continuation);
            if (objG != uh5.a.f373049d) {
                return f0Var;
            }
        } else if (iOrdinal == 4) {
            kotlinx.coroutines.o0 o0Var3 = p1.f293214a;
            objG = kotlinx.coroutines.l.g(b0.f293133a, new r0(lVar, this, null), continuation);
            if (objG != uh5.a.f373049d) {
                return f0Var;
            }
        } else {
            if (iOrdinal == 5) {
                kotlinx.coroutines.o0 o0Var4 = p1.f293214a;
                return kotlinx.coroutines.l.g(b0.f293133a, new s0(lVar, this, null), continuation);
            }
            if (iOrdinal != 6) {
                objG = super.C(lVar, continuation);
                if (objG != uh5.a.f373049d) {
                    return f0Var;
                }
            } else {
                kotlinx.coroutines.o0 o0Var5 = p1.f293214a;
                objG = kotlinx.coroutines.l.g(b0.f293133a, new u0(this, null), continuation);
                if (objG != uh5.a.f373049d) {
                    return f0Var;
                }
            }
        }
        return objG;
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
        cameraUsage.n(context, new am0.h(null, new am0.c(i19, 0, 0, null, null, z16, 30, null), new am0.g(i17, i18), new am0.b(true, true, true, false, false, 24, null), 1, null));
    }

    public final void I() {
        Bundle bundle;
        Bundle bundle2;
        boolean zA = getOrientationPlugin().a();
        if (!getEnableLandscape() && zA) {
            RecordConfigProvider configProvider = getConfigProvider();
            if (configProvider == null || (bundle2 = configProvider.M) == null) {
                return;
            }
            bundle2.putInt("key_preview_location_type", 2);
            bundle2.putInt("key_preview_margin_top", 0);
            return;
        }
        RecordConfigProvider configProvider2 = getConfigProvider();
        if (configProvider2 == null || (bundle = configProvider2.M) == null) {
            return;
        }
        z1 z1Var = this.L;
        bundle.putInt("key_preview_location_type", z1Var.f382809o);
        bundle.putInt("key_preview_margin_top", z1Var.f382810p);
        bundle.putInt("key_back_margin_top", this.f146641x0);
        bundle.putInt("key_edit_control_margin_bottom", this.f146642y0);
    }

    public final boolean J() {
        a aVar = this.kitContext;
        return aVar.B3(6) || aVar.B3(5);
    }

    public final void K(int i16, int i17) {
        yi3.e eVar = yi3.e.f437068a;
        eVar.a(i16);
        View cameraView = getCameraView();
        o.e(cameraView, "null cannot be cast to non-null type com.tencent.mm.media.camera.view.CameraKitView");
        eVar.b(((CameraKitView) cameraView).getCurrentExpo());
        eVar.g(this.kitContext.B3(1) ? 1 : 2);
        eVar.f(getCameraSwitchPlugin().f290328h ? 1 : 2);
        eVar.e(i17);
    }

    public final void L(RecordConfigProvider recordConfigProvider, int i16) {
        VideoTransPara videoTransPara;
        float f16 = i16 != 2 ? i16 != 3 ? 1.0f : 1.7777778f : 1.3333334f;
        m2.j("MicroMsg.ProfessionalCameraKitPluginLayout", "updateOutputSize >> scale: " + f16, null);
        if (recordConfigProvider == null || (videoTransPara = recordConfigProvider.f146462n) == null) {
            return;
        }
        videoTransPara.f66754e = (int) (videoTransPara.f66753d * f16);
        m2.j("MicroMsg.ProfessionalCameraKitPluginLayout", "updateRecordVideoParams width:" + videoTransPara.f66753d + " height:" + videoTransPara.f66754e, null);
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

    public final View getCaptureLayout() {
        Object value = ((n) this.captureLayout).getValue();
        o.f(value, "getValue(...)");
        return (View) value;
    }

    public final a getKitContext() {
        return this.kitContext;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout
    public int getLayoutId() {
        return R.layout.cau;
    }

    public final i0 getMenuPlugin() {
        return this.menuPlugin;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void k(y navigator, RecordConfigProvider configProvider) {
        int iA;
        int iA2;
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        getPluginList().add(this.D);
        getPluginList().add(this.E);
        getPluginList().add(this.menuPlugin);
        getPluginList().add(this.F);
        getPluginList().add(this.H);
        ArrayList<r2> pluginList = getPluginList();
        y3 y3Var = this.G;
        pluginList.add(y3Var);
        getPluginList().add(this.I);
        getPluginList().add(this.f146638J);
        getPluginList().add(this.K);
        getPluginList().add(this.M);
        getPluginList().add(this.N);
        getPluginList().add(this.P);
        getPluginList().add(this.Q);
        ArrayList<r2> pluginList2 = getPluginList();
        z1 z1Var = this.L;
        pluginList2.add(z1Var);
        super.k(navigator, configProvider);
        ((WeImageView) findViewById(R.id.ntp)).s(R.raw.icons_filled_improve_switch_camera, R.color.BW_100_Alpha_0_9);
        p.a(p.f221652a, 0, lk.a(a3.f181960a, 116), 1, null);
        q qVar = p.f221655d;
        m2.j("MicroMsg.ProfessionalCameraKitPluginLayout", "initViewWithRadioStrategy >> " + qVar, null);
        if (qVar != null) {
            int iOrdinal = qVar.ordinal();
            if (iOrdinal == 0) {
                int i16 = p.f221656e;
                int iA3 = i16 - lk.a(a3.f181960a, 108);
                int i17 = p.f221659h;
                if (iA3 < 0) {
                    m2.e("MicroMsg.ProfessionalCameraKitPluginLayout", "gotoTopRatioHandler xStrategy is small than xToRealHeight >> " + i16 + ", " + iA3, null);
                } else {
                    int i18 = p.f221654c;
                    float f16 = i18 + (iA3 / 2.0f);
                    ViewGroup.LayoutParams layoutParams = getCaptureLayout().getLayoutParams();
                    o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                    int i19 = (int) f16;
                    layoutParams2.bottomMargin = i19;
                    getCaptureLayout().setLayoutParams(layoutParams2);
                    int iB = (p.f221657f - i17) + is4.a.b(getContext(), 8);
                    if (iB > 0) {
                        ViewGroup.LayoutParams layoutParams3 = getMenuBarParent().getLayoutParams();
                        o.e(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                        layoutParams4.removeRule(2);
                        layoutParams4.addRule(12);
                        layoutParams4.bottomMargin = iB;
                        getMenuBarParent().setLayoutParams(layoutParams4);
                        ViewGroup.LayoutParams layoutParams5 = getIndicatorBarParent().getLayoutParams();
                        o.e(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
                        layoutParams6.removeRule(2);
                        layoutParams6.addRule(12);
                        layoutParams6.bottomMargin = iB;
                        getIndicatorBarParent().setLayoutParams(layoutParams6);
                        ViewGroup.LayoutParams layoutParams7 = getFrameShadeIv().getLayoutParams();
                        o.e(layoutParams7, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) layoutParams7;
                        layoutParams8.height = i17;
                        getFrameShadeIv().setLayoutParams(layoutParams8);
                    }
                    m2.j("MicroMsg.ProfessionalCameraKitPluginLayout", "gotoTopRatioHandler >> " + i18 + ", " + i16 + ", " + iA3 + ", " + f16 + ", " + iB, null);
                    this.f146640p0 = 1;
                    this.f146641x0 = lk.a(getContext(), 56);
                    this.f146642y0 = i19 + ((lk.a(a3.f181960a, 108) - lk.a(getContext(), 30)) / 2);
                    y3Var.b(this.f146640p0, 0, p.f221659h);
                    q qVar2 = q.f221660d;
                    z1Var.getClass();
                    z1Var.f382807m = qVar2;
                    z1Var.f382808n = 0;
                    z1Var.f382810p = 0;
                    z1Var.f382809o = 1;
                }
            } else if (iOrdinal == 1) {
                int i26 = p.f221657f;
                int iA4 = lk.a(a3.f181960a, 88);
                int i27 = p.f221654c;
                int i28 = p.f221659h;
                if (i26 == 0 || iA4 == 0 || i28 == 0) {
                    m2.e("MicroMsg.ProfessionalCameraKitPluginLayout", "gotoCenterRatioHandler data is error " + i26 + ", " + iA4 + ", " + i27 + ", " + i28, null);
                } else {
                    float f17 = (i26 - i28) / 2.0f;
                    float fA = (lk.a(a3.f181960a, 116) - lk.a(a3.f181960a, 108)) / 2.0f;
                    if (f17 > 0.0f) {
                        ViewGroup.LayoutParams layoutParams9 = getCameraView().getLayoutParams();
                        o.e(layoutParams9, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        RelativeLayout.LayoutParams layoutParams10 = (RelativeLayout.LayoutParams) layoutParams9;
                        int i29 = (int) f17;
                        layoutParams10.topMargin = i29;
                        getCameraView().setLayoutParams(layoutParams10);
                        int iA5 = lk.a(getContext(), 24) + i29;
                        iA2 = lk.a(getContext(), 24) + ((int) fA) + i29;
                        iA = iA5;
                    } else {
                        iA = lk.a(getContext(), 24);
                        iA2 = lk.a(getContext(), 24) + ((int) fA);
                    }
                    ViewGroup.LayoutParams layoutParams11 = getFrameShadeIv().getLayoutParams();
                    o.e(layoutParams11, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams12 = (RelativeLayout.LayoutParams) layoutParams11;
                    if (f17 > 0.0f) {
                        layoutParams12.topMargin = (int) f17;
                    }
                    layoutParams12.height = i28;
                    getFrameShadeIv().setLayoutParams(layoutParams12);
                    ViewGroup.LayoutParams layoutParams13 = getTopParentLayout().getLayoutParams();
                    o.e(layoutParams13, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams14 = (RelativeLayout.LayoutParams) layoutParams13;
                    layoutParams14.topMargin = iA;
                    getTopParentLayout().setLayoutParams(layoutParams14);
                    boolean z16 = iA2 < i27;
                    if (z16) {
                        iA2 = ((int) fA) + i27;
                    }
                    ViewGroup.LayoutParams layoutParams15 = getCaptureLayout().getLayoutParams();
                    o.e(layoutParams15, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams16 = (RelativeLayout.LayoutParams) layoutParams15;
                    layoutParams16.bottomMargin = iA2;
                    getCaptureLayout().setLayoutParams(layoutParams16);
                    m2.j("MicroMsg.ProfessionalCameraKitPluginLayout", "gotoCenterRatioHandler >> " + i26 + ", " + iA4 + ", " + i27 + ", " + f17 + ", " + fA + ", " + iA + ", " + iA2 + ", " + z16 + ", " + i28 + ' ', null);
                    this.f146640p0 = 2;
                    this.f146641x0 = iA;
                    this.f146642y0 = ((lk.a(a3.f181960a, 108) - lk.a(getContext(), 30)) / 2) + iA2;
                    y3Var.b(this.f146640p0, iA2, p.f221659h);
                    q qVar3 = q.f221661e;
                    int i36 = (int) f17;
                    z1Var.getClass();
                    z1Var.f382807m = qVar3;
                    z1Var.f382808n = i36;
                    z1Var.f382810p = i36;
                    z1Var.f382809o = 2;
                }
            } else if (iOrdinal == 2) {
                int i37 = p.f221657f;
                int i38 = p.f221654c;
                int i39 = p.f221659h;
                int i46 = (i37 - i38) - i39;
                if (i37 == 0 || i39 == 0 || i46 < 0) {
                    m2.e("MicroMsg.ProfessionalCameraKitPluginLayout", "gotoBottomRatioHandler data is error >> " + i38 + ", " + i37 + ", " + i39, null);
                } else {
                    ViewGroup.LayoutParams layoutParams17 = getCameraView().getLayoutParams();
                    o.e(layoutParams17, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams18 = (RelativeLayout.LayoutParams) layoutParams17;
                    layoutParams18.topMargin = i46;
                    getCameraView().setLayoutParams(layoutParams18);
                    int iA6 = lk.a(getContext(), 24) + i38;
                    ViewGroup.LayoutParams layoutParams19 = getCaptureLayout().getLayoutParams();
                    o.e(layoutParams19, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams20 = (RelativeLayout.LayoutParams) layoutParams19;
                    layoutParams20.bottomMargin = iA6;
                    getCaptureLayout().setLayoutParams(layoutParams20);
                    ViewGroup.LayoutParams layoutParams21 = getFrameShadeIv().getLayoutParams();
                    o.e(layoutParams21, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                    RelativeLayout.LayoutParams layoutParams22 = (RelativeLayout.LayoutParams) layoutParams21;
                    layoutParams22.topMargin = i46;
                    layoutParams22.height = i39;
                    getFrameShadeIv().setLayoutParams(layoutParams22);
                    m2.j("MicroMsg.ProfessionalCameraKitPluginLayout", "gotoBottomRatioHandler >> " + i38 + ", " + i37 + ", " + iA6 + ", " + i46, null);
                    this.f146640p0 = 3;
                    this.f146641x0 = lk.a(getContext(), 56);
                    this.f146642y0 = ((lk.a(a3.f181960a, 108) - lk.a(getContext(), 30)) / 2) + iA6;
                    y3Var.b(this.f146640p0, iA6, p.f221659h);
                    q qVar4 = q.f221662f;
                    z1Var.getClass();
                    z1Var.f382807m = qVar4;
                    z1Var.f382808n = i46;
                    z1Var.f382810p = i46;
                    z1Var.f382809o = 3;
                }
            }
        }
        L(getConfigProvider(), 3);
        View cameraView = getCameraView();
        o.e(cameraView, "null cannot be cast to non-null type com.tencent.mm.media.camera.view.CameraKitView");
        ((CameraKitView) cameraView).setDoubleClickCallback(this);
        this.kitContext.E3(new y0(this, configProvider));
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, ui3.z
    public void l(ui3.y status, Bundle bundle) {
        o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 5) {
            this.f146639l1 = kotlinx.coroutines.l.d(getScope(), null, null, new d1(this, null), 3, null);
        }
        if (iOrdinal == 6) {
            getCameraSwitchPlugin().setVisibility(4);
            this.H.setVisibility(4);
            kotlinx.coroutines.l.d(getScope(), null, null, new h1(this, null), 3, null);
            return;
        }
        if (iOrdinal == 8) {
            kotlinx.coroutines.l.d(getScope(), null, null, new k1(this, null), 3, null);
            return;
        }
        if (iOrdinal == 15) {
            setProfessionalPluginVisible(4);
            a aVar = this.kitContext;
            if (aVar.B3(2)) {
                b recordPlugin = getRecordPlugin();
                if (recordPlugin != null) {
                    recordPlugin.e(0);
                }
                aVar.L3(new vi3.n0(1, 2, is4.a.r(getContext(), R.string.hmj)));
            }
            yi3.h hVar = yi3.h.f437076a;
            hVar.n("KEY_CAMERA_SESSION_ID", yi3.e.f437070c);
            hVar.n("KEY_MEDIA_SOURCE_INT", Integer.valueOf(getCameraSwitchPlugin().f290328h ? 1 : 2));
            K(1, 2);
            I();
            b recordPlugin2 = getRecordPlugin();
            if (recordPlugin2 != null) {
                recordPlugin2.f(false);
            }
            performHapticFeedback(0, 3);
            if (!J()) {
                kotlinx.coroutines.l.d(getScope(), null, null, new j1(this, null), 3, null);
                return;
            } else {
                m2.j("MicroMsg.ProfessionalCameraKitPluginLayout", "take picture when in maas", null);
                kotlinx.coroutines.l.d(getScope(), null, null, new i1(this, null), 3, null);
                return;
            }
        }
        y3 y3Var = this.G;
        switch (iOrdinal) {
            case 146:
                m2.j("MicroMsg.RecordMenuCountDownPlugin", "startCountDown >> " + y3Var.B, null);
                q2 q2Var = y3Var.A;
                if (q2Var != null) {
                    o2.a(q2Var, null, 1, null);
                }
                y3Var.g().setVisibility(0);
                y3Var.g().setText(String.valueOf(y3Var.B));
                y3Var.A = kotlinx.coroutines.l.d(y3Var.f382796z, null, null, new w3(y3Var, null), 3, null);
                setProfessionalPluginVisible(4);
                break;
            case 147:
                q2 q2Var2 = y3Var.A;
                if (q2Var2 != null) {
                    o2.a(q2Var2, null, 1, null);
                }
                y3Var.A = null;
                y3Var.g().setVisibility(8);
                setProfessionalPluginVisible(0);
                break;
            case 148:
                b recordPlugin3 = getRecordPlugin();
                if (recordPlugin3 != null) {
                    recordPlugin3.h(3, y3Var.B);
                }
                z.p(this, ui3.y.f373241s, null, 2, null);
                break;
            default:
                super.l(status, bundle);
                break;
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onAttach() {
        VideoCaptureReportInfo videoCaptureReportInfo;
        m2.j("MicroMsg.ProfessionalCameraKitPluginLayout", "onAttach: ", null);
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
        setProfessionalPluginVisible(0);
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
        m2.j("MicroMsg.ProfessionalCameraKitPluginLayout", sb6.toString(), null);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onDetach() {
        m2.j("MicroMsg.ProfessionalCameraKitPluginLayout", "onDetach: ", null);
        super.onDetach();
        setProfessionalPluginVisible(4);
        if (this.kitContext.A3(10) == 0) {
            a.I3(this.kitContext, 10, 4, null, 4, null);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, f50.j
    public void onOrientationChange(int i16) {
        v.V(new a1(this, i16));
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
            m2.j("MicroMsg.ProfessionalCameraKitPluginLayout", "reset >> to show", null);
            this.I.d(new b1(this));
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout
    public boolean z() {
        boolean z16 = super.z();
        boolean z17 = !z16;
        n0 n0Var = this.N;
        n0Var.getClass();
        m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "setMutePcm:" + z17, null);
        n0Var.f356608v = z17;
        return z16;
    }
}
