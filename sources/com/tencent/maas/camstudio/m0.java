package com.tencent.maas.camstudio;

import com.tencent.maas.camstudio.MJCamSessionCallback$MJCamSessionCallbackArg;

/* loaded from: classes15.dex */
public class m0 extends MJCamSessionCallback$BaseCallback {

    /* renamed from: a */
    public final c0 f29473a;

    public m0(MJCamoSession mJCamoSession, c0 c0Var, boolean z16) {
        super(mJCamoSession, z16);
        this.f29473a = c0Var;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamSession mJCamSession, Object obj) {
        MJCamSessionCallback$MJCamSessionCallbackArg.FirstFrameDidPresentAfterSwitchTemplateArg firstFrameDidPresentAfterSwitchTemplateArg = (MJCamSessionCallback$MJCamSessionCallbackArg.FirstFrameDidPresentAfterSwitchTemplateArg) obj;
        c0 c0Var = this.f29473a;
        if (c0Var == null || firstFrameDidPresentAfterSwitchTemplateArg == null) {
            return;
        }
        c0Var.a(firstFrameDidPresentAfterSwitchTemplateArg.templateID);
    }

    public m0(MJCamSession mJCamSession, c0 c0Var, boolean z16) {
        super(mJCamSession, z16);
        this.f29473a = c0Var;
    }

    @Override // com.tencent.maas.camstudio.MJCamSessionCallback$BaseCallback
    public void onInvoke(MJCamoSession mJCamoSession, Object obj) {
        MJCamSessionCallback$MJCamSessionCallbackArg.FirstFrameDidPresentAfterSwitchTemplateArg firstFrameDidPresentAfterSwitchTemplateArg = (MJCamSessionCallback$MJCamSessionCallbackArg.FirstFrameDidPresentAfterSwitchTemplateArg) obj;
        c0 c0Var = this.f29473a;
        if (c0Var == null || firstFrameDidPresentAfterSwitchTemplateArg == null) {
            return;
        }
        c0Var.a(firstFrameDidPresentAfterSwitchTemplateArg.templateID);
    }
}
