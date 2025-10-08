package com.tencent.mm.plugin.sns.ui.record;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.media.camera.view.CameraKitView;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l04.a;
import l04.b;
import l04.c;
import oh5.g;
import oh5.h;
import oh5.n;
import uh3.y;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0014R\u001d\u0010\t\u001a\u0004\u0018\u00010\u00048FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000e\u001a\u0004\u0018\u00010\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00048FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\b\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/record/SnsFixedResolutionCameraKitPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/CameraKitPluginLayout;", "", "getLayoutId", "Landroid/view/View;", "B", "Loh5/g;", "getOpBtnArea", "()Landroid/view/View;", "opBtnArea", "Lcom/tencent/mm/media/camera/view/CameraKitView;", "C", "getCameraView", "()Lcom/tencent/mm/media/camera/view/CameraKitView;", "cameraView", "D", "getRecordButton", "recordButton", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class SnsFixedResolutionCameraKitPluginLayout extends CameraKitPluginLayout {

    /* renamed from: B, reason: from kotlin metadata */
    public final g opBtnArea;

    /* renamed from: C, reason: from kotlin metadata */
    public final g cameraView;

    /* renamed from: D, reason: from kotlin metadata */
    public final g recordButton;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnsFixedResolutionCameraKitPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.opBtnArea = h.a(new b(this));
        this.cameraView = h.a(new a(this));
        this.recordButton = h.a(new c(this));
        G();
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout
    public boolean D() {
        SnsMethodCalculate.markStartTimeMs("enableRecordVideoFullScreen", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        SnsMethodCalculate.markEndTimeMs("enableRecordVideoFullScreen", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        return false;
    }

    public final void G() {
        RelativeLayout.LayoutParams layoutParams;
        SnsMethodCalculate.markStartTimeMs("initViewWithResolutionRadioConfig", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        SnsMethodCalculate.markStartTimeMs("getRadioConfig", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsResolutionRadioConfigManager");
        ax3.a aVar = ax3.g.f10276b;
        SnsMethodCalculate.markEndTimeMs("getRadioConfig", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsResolutionRadioConfigManager");
        SnsMethodCalculate.markStartTimeMs("initViewWithResolutionRadioConfig", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        if (aVar == null) {
            SnsMethodCalculate.markEndTimeMs("initViewWithResolutionRadioConfig", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        } else {
            m2.j("MicroMsg.SnsFixedResolutionCameraKitPluginLayout", "initViewWithResolutionRadioConfig: radioConfig=" + aVar, null);
            int iH = nk.h(getContext()) + is4.a.h(getContext(), R.dimen.f36506cn);
            SnsMethodCalculate.markStartTimeMs("getWillShowBehindStatusBar", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsRecordResolutionRatioConfig");
            SnsMethodCalculate.markEndTimeMs("getWillShowBehindStatusBar", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsRecordResolutionRatioConfig");
            if (aVar.f10274b) {
                SnsMethodCalculate.markStartTimeMs("updateOpButtonShowInsideCamera", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
                CameraKitView cameraView = getCameraView();
                ViewGroup.LayoutParams layoutParams2 = cameraView != null ? cameraView.getLayoutParams() : null;
                RelativeLayout.LayoutParams layoutParams3 = layoutParams2 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams2 : null;
                if (layoutParams3 != null) {
                    layoutParams3.removeRule(3);
                    layoutParams3.addRule(10);
                    CameraKitView cameraView2 = getCameraView();
                    if (cameraView2 != null) {
                        cameraView2.setLayoutParams(layoutParams3);
                    }
                }
                View opBtnArea = getOpBtnArea();
                ViewGroup.LayoutParams layoutParams4 = opBtnArea != null ? opBtnArea.getLayoutParams() : null;
                layoutParams = layoutParams4 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams4 : null;
                if (layoutParams != null) {
                    CameraKitView cameraView3 = getCameraView();
                    layoutParams.addRule(6, cameraView3 != null ? cameraView3.getId() : 0);
                    View opBtnArea2 = getOpBtnArea();
                    if (opBtnArea2 != null) {
                        opBtnArea2.setLayoutParams(layoutParams);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("updateOpButtonShowInsideCamera", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
                J(iH);
                H(true);
            } else {
                J(iH);
                SnsMethodCalculate.markStartTimeMs("updateOpButtonShowAboveCamera", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
                View opBtnArea3 = getOpBtnArea();
                ViewGroup.LayoutParams layoutParams5 = opBtnArea3 != null ? opBtnArea3.getLayoutParams() : null;
                RelativeLayout.LayoutParams layoutParams6 = layoutParams5 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams5 : null;
                if (layoutParams6 != null) {
                    layoutParams6.removeRule(6);
                    View opBtnArea4 = getOpBtnArea();
                    if (opBtnArea4 != null) {
                        opBtnArea4.setLayoutParams(layoutParams6);
                    }
                }
                CameraKitView cameraView4 = getCameraView();
                ViewGroup.LayoutParams layoutParams7 = cameraView4 != null ? cameraView4.getLayoutParams() : null;
                layoutParams = layoutParams7 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams7 : null;
                if (layoutParams != null) {
                    layoutParams.removeRule(10);
                    View opBtnArea5 = getOpBtnArea();
                    layoutParams.addRule(3, opBtnArea5 != null ? opBtnArea5.getId() : 0);
                    CameraKitView cameraView5 = getCameraView();
                    if (cameraView5 != null) {
                        cameraView5.setLayoutParams(layoutParams);
                    }
                }
                SnsMethodCalculate.markEndTimeMs("updateOpButtonShowAboveCamera", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
                H(false);
            }
            SnsMethodCalculate.markStartTimeMs("getWillShowBehindNavigationBar", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsRecordResolutionRatioConfig");
            SnsMethodCalculate.markEndTimeMs("getWillShowBehindNavigationBar", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsRecordResolutionRatioConfig");
            if (aVar.f10273a) {
                I(true);
            } else {
                I(false);
            }
            SnsMethodCalculate.markEndTimeMs("initViewWithResolutionRadioConfig", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        }
        SnsMethodCalculate.markEndTimeMs("initViewWithResolutionRadioConfig", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
    }

    public final void H(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("updateCameraMaskView", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        View viewFindViewById = findViewById(R.id.f40231b55);
        if (z16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/record/SnsFixedResolutionCameraKitPluginLayout", "updateCameraMaskView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/record/SnsFixedResolutionCameraKitPluginLayout", "updateCameraMaskView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/record/SnsFixedResolutionCameraKitPluginLayout", "updateCameraMaskView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/record/SnsFixedResolutionCameraKitPluginLayout", "updateCameraMaskView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("updateCameraMaskView", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
    }

    public final void I(boolean z16) {
        int iH;
        SnsMethodCalculate.markStartTimeMs("updateCaptureLayout", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        View recordButton = getRecordButton();
        ViewGroup.LayoutParams layoutParams = recordButton != null ? recordButton.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("getNavigationBarHeight", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsResolutionRadioConfigManager");
            int i16 = ax3.g.f10277c;
            SnsMethodCalculate.markEndTimeMs("getNavigationBarHeight", "com.tencent.mm.plugin.sns.model.resolutionratio.SnsResolutionRadioConfigManager");
            iH = is4.a.h(getContext(), R.dimen.f36532dd) + i16;
        } else {
            iH = is4.a.h(getContext(), R.dimen.f36532dd);
        }
        if (layoutParams2 != null) {
            layoutParams2.bottomMargin = iH;
        }
        View recordButton2 = getRecordButton();
        if (recordButton2 != null) {
            recordButton2.setLayoutParams(layoutParams2);
        }
        m2.j("MicroMsg.SnsFixedResolutionCameraKitPluginLayout", "updateCaptureLayout: willShowBehindNavigationBar:" + z16 + ", bottomMargin:" + iH, null);
        SnsMethodCalculate.markEndTimeMs("updateCaptureLayout", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
    }

    public final void J(int i16) {
        SnsMethodCalculate.markStartTimeMs("updateOpButtonLayoutParams", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        View opBtnArea = getOpBtnArea();
        ViewGroup.LayoutParams layoutParams = opBtnArea != null ? opBtnArea.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.topMargin = i16;
            View opBtnArea2 = getOpBtnArea();
            if (opBtnArea2 != null) {
                opBtnArea2.setLayoutParams(layoutParams2);
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateOpButtonLayoutParams", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
    }

    public final CameraKitView getCameraView() {
        SnsMethodCalculate.markStartTimeMs("getCameraView", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        CameraKitView cameraKitView = (CameraKitView) ((n) this.cameraView).getValue();
        SnsMethodCalculate.markEndTimeMs("getCameraView", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        return cameraKitView;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        return R.layout.crs;
    }

    public final View getOpBtnArea() {
        SnsMethodCalculate.markStartTimeMs("getOpBtnArea", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        View view = (View) ((n) this.opBtnArea).getValue();
        SnsMethodCalculate.markEndTimeMs("getOpBtnArea", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        return view;
    }

    public final View getRecordButton() {
        SnsMethodCalculate.markStartTimeMs("getRecordButton", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        View view = (View) ((n) this.recordButton).getValue();
        SnsMethodCalculate.markEndTimeMs("getRecordButton", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        return view;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void k(y navigator, RecordConfigProvider configProvider) {
        SnsMethodCalculate.markStartTimeMs("initLogic", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        m2.j("MicroMsg.SnsFixedResolutionCameraKitPluginLayout", "initLogic: ", null);
        super.k(navigator, configProvider);
        SnsMethodCalculate.markStartTimeMs("updateRecordVideoParams", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        VideoTransPara videoTransPara = configProvider.f146462n;
        videoTransPara.f66754e = (videoTransPara.f66753d * 16) / 9;
        m2.j("MicroMsg.SnsFixedResolutionCameraKitPluginLayout", "updateRecordVideoParams width:" + videoTransPara.f66753d + " height:" + videoTransPara.f66754e, null);
        SnsMethodCalculate.markEndTimeMs("updateRecordVideoParams", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        SnsMethodCalculate.markEndTimeMs("initLogic", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onConfigurationChanged(android.content.res.Configuration r6) {
        /*
            r5 = this;
            java.lang.String r0 = "onConfigurationChanged"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            super.onConfigurationChanged(r6)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "onConfigurationChanged: orientation="
            r2.<init>(r3)
            r3 = 0
            if (r6 == 0) goto L1d
            int r6 = r6.orientation
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L1e
        L1d:
            r6 = r3
        L1e:
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            java.lang.String r2 = "MicroMsg.SnsFixedResolutionCameraKitPluginLayout"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r3)
            android.view.View r6 = r5.getRecordButton()
            if (r6 == 0) goto L42
            java.util.WeakHashMap r2 = g4.o1.f235921a
            g4.v2 r6 = g4.e1.a(r6)
            if (r6 == 0) goto L3d
            r2 = 2
            x3.d r3 = r6.a(r2)
        L3d:
            if (r3 == 0) goto L42
            int r6 = r3.f419671d
            goto L43
        L42:
            r6 = -1
        L43:
            ax3.g r2 = ax3.g.f10275a
            java.lang.String r3 = "updateCurrentResolutionRadioConfig"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.model.resolutionratio.SnsResolutionRadioConfigManager"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            ax3.a r6 = r2.a(r6)
            java.lang.String r2 = "setRadioConfig"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r4)
            ax3.g.f10276b = r6
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r4)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            r5.G()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout.onConfigurationChanged(android.content.res.Configuration):void");
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
        m2.j("MicroMsg.SnsFixedResolutionCameraKitPluginLayout", "onResume: ", null);
        super.onResume();
        reset();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.record.SnsFixedResolutionCameraKitPluginLayout");
    }
}
