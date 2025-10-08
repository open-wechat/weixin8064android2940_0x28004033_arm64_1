package com.tencent.mm.plugin.sns.ui;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class jy implements qa0.v {

    /* renamed from: a */
    public final /* synthetic */ my f159630a;

    public jy(my myVar) {
        this.f159630a = myVar;
    }

    @Override // qa0.v
    public void a(String str, View view, Bitmap bitmap, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onImageLoadComplete", "com.tencent.mm.plugin.sns.ui.TingMusicWidget$1");
        if (z16 && bitmap != null && !bitmap.isRecycled()) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
            my myVar = this.f159630a;
            myVar.getClass();
            SnsMethodCalculate.markStartTimeMs("updateCoverAndBg", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
            if (myVar.f159988y) {
                SnsMethodCalculate.markEndTimeMs("updateCoverAndBg", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
            } else {
                myVar.f159972i.f410761h = new com.tencent.mm.protobuf.g(com.tencent.mm.sdk.platformtools.x.a(bitmap));
                myVar.q();
                SnsMethodCalculate.markEndTimeMs("updateCoverAndBg", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
            }
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.TingMusicWidget");
        }
        SnsMethodCalculate.markEndTimeMs("onImageLoadComplete", "com.tencent.mm.plugin.sns.ui.TingMusicWidget$1");
    }
}
