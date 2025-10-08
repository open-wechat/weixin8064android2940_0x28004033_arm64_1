package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class zb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePrecheckLicenseUI f104959d;

    public zb(FinderLivePrecheckLicenseUI finderLivePrecheckLicenseUI) {
        this.f104959d = finderLivePrecheckLicenseUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLivePrecheckLicenseUI$initLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLivePrecheckLicenseUI finderLivePrecheckLicenseUI = this.f104959d;
        String str = finderLivePrecheckLicenseUI.f103619y;
        int i16 = kotlin.jvm.internal.o.b(str, "TYPE_LICENSE") ? 9 : kotlin.jvm.internal.o.b(str, "TYPE_STANDARD") ? 11 : 0;
        if (finderLivePrecheckLicenseUI.C != 0 && finderLivePrecheckLicenseUI.D != 0 && i16 != 0) {
            bv4.m mVarC = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.te((pp2.qa) mVarC, i16, finderLivePrecheckLicenseUI.C, finderLivePrecheckLicenseUI.D, null, 8, null);
        }
        String str2 = finderLivePrecheckLicenseUI.f103619y;
        if (kotlin.jvm.internal.o.b(str2, "TYPE_LICENSE")) {
            Intent intent = new Intent();
            intent.putExtra("KEY_PATH", "https://weixin.qq.com/cgi-bin/readtemplate?t=finder_live_up_privacy");
            intent.putExtra("KEY_TYPE", "TYPE_STANDARD");
            intent.putExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_TYPE", finderLivePrecheckLicenseUI.C);
            intent.putExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_ID", finderLivePrecheckLicenseUI.D);
            intent.putExtra("KEY_COUNTDOWN_FINISH", finderLivePrecheckLicenseUI.B);
            ((com.tencent.mm.plugin.finder.assist.j0) ((dz0.na) bv4.n0.c(dz0.na.class))).Nc(finderLivePrecheckLicenseUI, intent, 1001);
        } else if (kotlin.jvm.internal.o.b(str2, "TYPE_STANDARD")) {
            finderLivePrecheckLicenseUI.setResult(-1);
            finderLivePrecheckLicenseUI.finish();
        } else {
            finderLivePrecheckLicenseUI.V6();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLivePrecheckLicenseUI$initLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
