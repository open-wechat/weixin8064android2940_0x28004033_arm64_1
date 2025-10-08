package com.tencent.mm.plugin.topstory.ui.home;

import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes9.dex */
public class g2 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ TopStoryUploadUI f164995d;

    public g2(TopStoryUploadUI topStoryUploadUI) {
        this.f164995d = topStoryUploadUI;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        boolean z17 = r4.H(a3.e()).getBoolean("tophitory_show_comment_dialog", false);
        if (!z16 || z17) {
            return;
        }
        TopStoryUploadUI topStoryUploadUI = this.f164995d;
        topStoryUploadUI.f164951y.clearFocus();
        ti4.k0.f364830a.c(topStoryUploadUI.f164951y.getContext(), new f2(this), true);
    }
}
