package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class ge implements com.tencent.mm.plugin.scanner.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f158622a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f158623b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ he f158624c;

    public ge(he heVar, SnsInfo snsInfo, String str) {
        this.f158624c = heVar;
        this.f158622a = snsInfo;
        this.f158623b = str;
    }

    @Override // com.tencent.mm.plugin.scanner.e0
    public void a(ArrayList arrayList, ImageQBarDataBean imageQBarDataBean, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onSelectQBarCode", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$2$1");
        he heVar = this.f158624c;
        SnsInfoFlip snsInfoFlip = heVar.f158688a.f157061p;
        if (snsInfoFlip != null) {
            snsInfoFlip.g(imageQBarDataBean, this.f158622a, this.f158623b);
        }
        int i16 = z16 ? 1 : 2;
        SnsInfoFlip snsInfoFlip2 = heVar.f158688a.f157061p;
        if (snsInfoFlip2 != null) {
            com.tencent.mm.plugin.scanner.c0.f149383a.b(snsInfoFlip2.H.longValue(), i16, arrayList, imageQBarDataBean, heVar.f158688a.f157061p.I.longValue(), 1, 6);
        }
        SnsMethodCalculate.markEndTimeMs("onSelectQBarCode", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$2$1");
    }

    @Override // com.tencent.mm.plugin.scanner.e0
    public void b(ArrayList arrayList) {
        SnsMethodCalculate.markStartTimeMs("onCancelSelect", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$2$1");
        he heVar = this.f158624c;
        SnsInfoFlip snsInfoFlip = heVar.f158688a.f157061p;
        if (snsInfoFlip != null) {
            com.tencent.mm.plugin.scanner.c0.f149383a.b(snsInfoFlip.H.longValue(), 3, arrayList, null, heVar.f158688a.f157061p.I.longValue(), 1, 6);
        }
        SnsMethodCalculate.markEndTimeMs("onCancelSelect", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$2$1");
    }
}
