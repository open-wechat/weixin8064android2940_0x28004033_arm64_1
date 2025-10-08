package com.tencent.mm.plugin.recordvideo.plugin.parent;

import am0.b;
import am0.c;
import am0.h;
import am0.i;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.CameraActionsLogStruct;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import em0.g;
import em0.j;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import oh5.f0;
import oh5.l;
import uh3.y;
import uh5.a;
import ui3.v0;
import ui3.w0;
import yi3.e;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/parent/ImproveShieldCameraKitPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/ImproveCameraKitPluginLayout;", "", "visible", "Loh5/f0;", "setPluginViewVisible", "setPluginVisibility", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class ImproveShieldCameraKitPluginLayout extends ImproveCameraKitPluginLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImproveShieldCameraKitPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout
    public Object C(l lVar, Continuation continuation) {
        int i16 = v0.f373197a[((g) lVar.f319907d).ordinal()];
        f0 f0Var = f0.f319900a;
        if (i16 != 1) {
            Object objC = super.C(lVar, continuation);
            return objC == a.f373049d ? objC : f0Var;
        }
        Bundle bundle = (Bundle) lVar.f319908e;
        boolean z16 = bundle != null ? bundle.getBoolean("camera_boolean") : false;
        o0 o0Var = p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(b0.f293133a, new w0(this, z16, null), continuation);
        return objG == a.f373049d ? objG : f0Var;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout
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
        cameraUsage.n(context, new h(new i(is4.a.d(getContext(), R.color.f35393an)), new c(i19, 0, 0, null, null, z16, 30, null), new am0.g(i17, i18), new b(false, false, false, false, false, 24, null)));
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout
    public void J() {
        getPluginList().add(getHintPlugin());
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.RecordCheckAudioPermissionPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void k(y navigator, RecordConfigProvider configProvider) {
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        super.k(navigator, configProvider);
        ((WeImageView) findViewById(R.id.g7z)).setVisibility(4);
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onAttach() {
        super.onAttach();
        CameraActionsLogStruct cameraActionsLogStruct = e.f437069b;
        if (cameraActionsLogStruct == null) {
            return;
        }
        cameraActionsLogStruct.f52808u = 2;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout
    public void setPluginViewVisible(int i16) {
        getClosePlugin().setVisibility(i16);
        getCameraSwitchPlugin().setVisibility(i16);
        ki3.b recordPlugin = getRecordPlugin();
        if (recordPlugin != null) {
            recordPlugin.setVisibility(i16);
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout
    public void setPluginVisibility(int i16) {
        if (i16 == 0) {
            View cameraView = getCameraView();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(cameraView, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/parent/ImproveShieldCameraKitPluginLayout", "setPluginVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            cameraView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(cameraView, "com/tencent/mm/plugin/recordvideo/plugin/parent/ImproveShieldCameraKitPluginLayout", "setPluginVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
