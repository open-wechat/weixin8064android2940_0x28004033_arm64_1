package com.tencent.mm.plugin.setting.ui.setting;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class x2 implements n70.a0 {

    /* renamed from: a */
    public final /* synthetic */ PreviewHdHeadImg f152174a;

    public x2(PreviewHdHeadImg previewHdHeadImg) {
        this.f152174a = previewHdHeadImg;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        PreviewHdHeadImg previewHdHeadImg = this.f152174a;
        mt4.c.f(str2, previewHdHeadImg.getContext());
        co.a.makeText(previewHdHeadImg.getContext(), previewHdHeadImg.getContext().getString(R.string.frx, mt4.c.d()), 1).show();
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        AppCompatActivity context;
        int i16;
        PreviewHdHeadImg previewHdHeadImg = this.f152174a;
        if (com.tencent.mm.vfs.w6.k(previewHdHeadImg.f150790h)) {
            context = previewHdHeadImg.getContext();
            i16 = R.string.i87;
        } else {
            context = previewHdHeadImg.getContext();
            i16 = R.string.ipv;
        }
        co.a.makeText(previewHdHeadImg.getContext(), context.getString(i16), 1).show();
    }
}
