package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class je implements ym3.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsBaseGalleryUI f159575a;

    public je(SnsBaseGalleryUI snsBaseGalleryUI) {
        this.f159575a = snsBaseGalleryUI;
    }

    @Override // ym3.e
    public void a(DialogInterface dialogInterface) {
        SnsMethodCalculate.markStartTimeMs("onDialogCancel", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$4");
        SnsMethodCalculate.markEndTimeMs("onDialogCancel", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$4");
    }

    @Override // ym3.e
    public void b(DialogInterface dialogInterface) {
        SnsMethodCalculate.markStartTimeMs("onDialogDismiss", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$4");
        int i16 = SnsBaseGalleryUI.R;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        this.f159575a.Z6();
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsMethodCalculate.markEndTimeMs("onDialogDismiss", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$4");
    }

    @Override // ym3.e
    public void c(long j16) {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$4");
        SnsBaseGalleryUI.L6(this.f159575a);
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$4");
    }

    @Override // ym3.e
    public void d(DialogInterface dialogInterface) {
        o3 o3Var;
        p3 p3Var;
        SnsMethodCalculate.markStartTimeMs("onDialogShow", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$4");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsBaseGalleryUI", "dealWithImageOcr onDialogShow", null);
        SnsBaseGalleryUI snsBaseGalleryUI = this.f159575a;
        SnsBaseGalleryUI.L6(snsBaseGalleryUI);
        snsBaseGalleryUI.getClass();
        SnsMethodCalculate.markStartTimeMs("titleBarGone", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        snsBaseGalleryUI.f157060o = false;
        snsBaseGalleryUI.setTitleVisibility(8);
        boolean z16 = snsBaseGalleryUI.f157053e;
        if (z16 && (p3Var = snsBaseGalleryUI.f157056h) != null) {
            p3Var.setVisibility(8);
        } else if (!z16 && (o3Var = snsBaseGalleryUI.f157055g) != null) {
            o3Var.setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("titleBarGone", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        snsBaseGalleryUI.e7();
        SnsMethodCalculate.markEndTimeMs("onDialogShow", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$4");
    }

    @Override // ym3.e
    public void onError(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onError", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$4");
        int i18 = SnsBaseGalleryUI.R;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsBaseGalleryUI snsBaseGalleryUI = this.f159575a;
        snsBaseGalleryUI.Z6();
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        snsBaseGalleryUI.e7();
        SnsMethodCalculate.markEndTimeMs("onError", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$4");
    }
}
