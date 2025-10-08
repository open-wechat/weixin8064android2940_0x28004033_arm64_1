package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class b2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f155337d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f155338e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f155339f;

    public b2(d2 d2Var, ImageView imageView, Context context) {
        this.f155337d = d2Var;
        this.f155338e = imageView;
        this.f155339f = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        d2 d2Var = this.f155337d;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent$initComp$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageBgmVoiceComponent$initComp$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            SnsMethodCalculate.markStartTimeMs("access$isFrontBgmPlaying$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
            boolean z16 = d2Var.f155407x;
            SnsMethodCalculate.markEndTimeMs("access$isFrontBgmPlaying$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
            ss3.n nVar = d2Var.f155405v;
            Context context = this.f155339f;
            ImageView imageView = this.f155338e;
            if (z16) {
                SnsMethodCalculate.markStartTimeMs("access$setFrontBgmPlaying$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                d2Var.f155407x = false;
                SnsMethodCalculate.markEndTimeMs("access$setFrontBgmPlaying$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                imageView.setImageDrawable(is4.a.i(context, R.raw.icon_volume_off));
                SnsMethodCalculate.markStartTimeMs("access$isPrepareEnd$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                boolean z17 = d2Var.f155408y;
                SnsMethodCalculate.markEndTimeMs("access$isPrepareEnd$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                if (z17) {
                    yt0.c.e(d2.N(d2Var));
                    SnsMethodCalculate.markStartTimeMs("onPausePlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                    nVar.a();
                    SnsMethodCalculate.markEndTimeMs("onPausePlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                    nt0.i iVarL = d2.L(d2Var);
                    if (iVarL != null) {
                        iVarL.a();
                    }
                }
            } else {
                SnsMethodCalculate.markStartTimeMs("access$setFrontBgmPlaying$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                d2Var.f155407x = true;
                SnsMethodCalculate.markEndTimeMs("access$setFrontBgmPlaying$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                imageView.setImageDrawable(is4.a.i(context, R.raw.icon_volume_on));
                SnsMethodCalculate.markStartTimeMs("access$isPrepareEnd$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                boolean z18 = d2Var.f155408y;
                SnsMethodCalculate.markEndTimeMs("access$isPrepareEnd$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                if (z18) {
                    String strN = d2.N(d2Var);
                    dl.f0 f0Var = new dl.f0();
                    dl.d0 d0Var = f0Var.f212764a;
                    d0Var.f212527a = 1;
                    d0Var.f212528b = strN;
                    d0Var.f212531e = null;
                    v93.c.a(f0Var);
                    boolean z19 = f0Var.f212765b.f212667a;
                    SnsMethodCalculate.markStartTimeMs("onResumePlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                    nVar.b();
                    SnsMethodCalculate.markEndTimeMs("onResumePlay", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                    SnsMethodCalculate.markStartTimeMs("access$getPlayCount$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                    int i16 = d2Var.C;
                    SnsMethodCalculate.markEndTimeMs("access$getPlayCount$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                    SnsMethodCalculate.markStartTimeMs("access$setPlayCount$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                    d2Var.C = i16 + 1;
                    SnsMethodCalculate.markEndTimeMs("access$setPlayCount$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                    nt0.i iVarL2 = d2.L(d2Var);
                    if (iVarL2 != null) {
                        SnsMethodCalculate.markStartTimeMs("access$getMAudioRespond$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                        nt0.g gVar = d2Var.G;
                        SnsMethodCalculate.markEndTimeMs("access$getMAudioRespond$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                        iVarL2.c(gVar);
                    }
                } else {
                    SnsMethodCalculate.markStartTimeMs("access$getShouldPrepare$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                    boolean z26 = d2Var.f155409z;
                    SnsMethodCalculate.markEndTimeMs("access$getShouldPrepare$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                    if (z26) {
                        SnsMethodCalculate.markStartTimeMs("access$setShouldPrepare$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                        d2Var.f155409z = false;
                        SnsMethodCalculate.markEndTimeMs("access$setShouldPrepare$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                        yt0.b bVar = new yt0.b();
                        bVar.f439313a = d2.N(d2Var);
                        try {
                            SnsMethodCalculate.markStartTimeMs("getAdLandingPageComponetInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                            SnsMethodCalculate.markEndTimeMs("getAdLandingPageComponetInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent");
                            js3.a aVar = d2Var.f155403t;
                            String str = aVar != null ? aVar.F : null;
                            if (str == null) {
                                str = "";
                            }
                            bVar.f439314b = str;
                            bVar.f439320h = false;
                            bVar.f439319g = true;
                            yt0.c.g(bVar);
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.e(d2Var.P(), "snsvoice initToolBarVoiceBtn() called", e16);
                        }
                    }
                }
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e(d2Var.P(), "onClick error", e17);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageBgmVoiceComponent$initComp$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBgmVoiceComponent$initComp$1");
    }
}
