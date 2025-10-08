package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.ChangeTranslateLanguageEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import wq4.nu2;
import wq4.q84;

/* loaded from: classes4.dex */
public final class ph {

    /* renamed from: a, reason: collision with root package name */
    public final Context f160193a;

    /* renamed from: b, reason: collision with root package name */
    public final IListener f160194b;

    public ph(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f160193a = context;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f160194b = new IListener<ChangeTranslateLanguageEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager$changeTransLangListener$1
            {
                this.__eventId = -348375692;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                String strL;
                q84 q84Var;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager$changeTransLangListener$1");
                ChangeTranslateLanguageEvent event = (ChangeTranslateLanguageEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager$changeTransLangListener$1");
                kotlin.jvm.internal.o.g(event, "event");
                ph phVar = this.f157420d;
                nu2 nu2VarB = phVar.b();
                if (((nu2VarB == null || (q84Var = nu2VarB.f406016d) == null) ? null : q84Var.f408099d) == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsImageTransSheetManager", "changeTransLangListener current item is null", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager$changeTransLangListener$1");
                } else {
                    StringBuilder sb6 = new StringBuilder("SnsImageTrans_");
                    q84 q84Var2 = nu2VarB.f406016d;
                    sb6.append(q84Var2 != null ? q84Var2.f408099d : null);
                    String string = sb6.toString();
                    StringBuilder sb7 = new StringBuilder("changeTransLangListener, eventSessionId: ");
                    dl.a2 a2Var = event.f51382g;
                    sb7.append(a2Var.f212272a);
                    sb7.append(", currentId: ");
                    sb7.append(string);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsImageTransSheetManager", sb7.toString(), null);
                    if (TextUtils.equals(string, a2Var.f212272a)) {
                        if (com.tencent.mm.sdk.platformtools.i9.ContextTranslate.k(phVar.a(), null) && (strL = com.tencent.mm.plugin.sns.model.i1.l(nu2VarB.f406016d)) != null) {
                            Context contextA = phVar.a();
                            SnsBaseGalleryUI snsBaseGalleryUI = contextA instanceof SnsBaseGalleryUI ? (SnsBaseGalleryUI) contextA : null;
                            if (snsBaseGalleryUI != null) {
                                snsBaseGalleryUI.Q6(strL);
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager$changeTransLangListener$1");
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsImageTransSheetManager", "changeTransLangListener sessionId is no match", null);
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager$changeTransLangListener$1");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager$changeTransLangListener$1");
                return false;
            }
        };
    }

    public final Context a() {
        SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager");
        SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager");
        return this.f160193a;
    }

    public final nu2 b() {
        SnsMethodCalculate.markStartTimeMs("getCurrentItem", "com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager");
        Context context = this.f160193a;
        nu2 nu2Var = null;
        SnsBaseGalleryUI snsBaseGalleryUI = context instanceof SnsBaseGalleryUI ? (SnsBaseGalleryUI) context : null;
        if (snsBaseGalleryUI != null) {
            SnsMethodCalculate.markStartTimeMs("getCurrentItem", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            SnsInfoFlip snsInfoFlip = snsBaseGalleryUI.f157061p;
            if (snsInfoFlip != null) {
                nu2 currentFlipItem = snsInfoFlip.getCurrentFlipItem();
                SnsMethodCalculate.markEndTimeMs("getCurrentItem", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
                nu2Var = currentFlipItem;
            } else {
                SnsMethodCalculate.markEndTimeMs("getCurrentItem", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            }
        }
        SnsMethodCalculate.markEndTimeMs("getCurrentItem", "com.tencent.mm.plugin.sns.ui.SnsImageTransSheetManager");
        return nu2Var;
    }
}
