package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes9.dex */
public class w2 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PreviewHdHeadImg f152144d;

    public w2(PreviewHdHeadImg previewHdHeadImg) {
        this.f152144d = previewHdHeadImg;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        int itemId = menuItem.getItemId();
        PreviewHdHeadImg previewHdHeadImg = this.f152144d;
        if (itemId == 1) {
            ((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).ya(previewHdHeadImg);
            return;
        }
        if (itemId == 2) {
            int i17 = PreviewHdHeadImg.f150786m;
            previewHdHeadImg.getClass();
            ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).aa(previewHdHeadImg.getContext(), previewHdHeadImg.f150790h, new x2(previewHdHeadImg));
            return;
        }
        if (itemId != 3) {
            return;
        }
        Intent intent = new Intent();
        intent.setClass(previewHdHeadImg.getContext(), PreviewLastHdHeadImg.class);
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        intent.putExtra("CropImage_OutputPath", com.tencent.mm.modelavatar.b1.da().f(nt0.w1.s() + ".crop", true, false));
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        intent.putExtra("last_avatar_path", com.tencent.mm.modelavatar.b1.da().f(nt0.w1.s() + ".last", true, false));
        previewHdHeadImg.startActivityForResult(intent, 4);
    }
}
