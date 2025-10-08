package com.tencent.mm.plugin.topstory.ui.home;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import wq4.vi6;

/* loaded from: classes9.dex */
public class e1 implements g94.v {

    /* renamed from: a */
    public final /* synthetic */ TopStorySettingUI f164980a;

    public e1(TopStorySettingUI topStorySettingUI) {
        this.f164980a = topStorySettingUI;
    }

    @Override // g94.v
    public void a() {
        StringBuilder sb6 = new StringBuilder("showSafeDialogCheck, onFail, lastRecommendSwithIsChecked = ");
        TopStorySettingUI topStorySettingUI = this.f164980a;
        sb6.append(topStorySettingUI.f164917o);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStorySettingUI", sb6.toString(), null);
        topStorySettingUI.f164913h.Z(topStorySettingUI.f164917o);
    }

    @Override // g94.v
    public void b(vi6 vi6Var) {
        int i16 = vi6Var.f412564d;
        TopStorySettingUI topStorySettingUI = this.f164980a;
        if (i16 != 1 && i16 != 2) {
            topStorySettingUI.f164913h.Z(topStorySettingUI.f164917o);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStorySettingUI", "error happen, unkonw state.", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStorySettingUI", "showSafeDialogCheck, onSuccess, response.state = " + vi6Var.f412564d, null);
        topStorySettingUI.f164913h.Z(vi6Var.f412564d == 2);
        r4.H(a3.e()).putBoolean("TopStorySettingUI_settings_top_story_recommend", topStorySettingUI.f164913h.V());
    }
}
