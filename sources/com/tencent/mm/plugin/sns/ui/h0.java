package com.tencent.mm.plugin.sns.ui;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ProgressBar;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class h0 implements com.tencent.mm.plugin.sns.model.c2 {

    /* renamed from: a */
    public final /* synthetic */ i0 f158664a;

    public h0(i0 i0Var) {
        this.f158664a = i0Var;
    }

    @Override // com.tencent.mm.plugin.sns.model.c2
    public void a(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("onImgDecodeFin", "com.tencent.mm.plugin.sns.ui.ArtistHeader$2$1");
        if (pw3.x0.f(bitmap)) {
            i0 i0Var = this.f158664a;
            ArtistHeader.c(i0Var.f158740d, bitmap);
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
            ArtistHeader artistHeader = i0Var.f158740d;
            ProgressBar progressBar = artistHeader.f156471h;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
            progressBar.setVisibility(4);
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
            View view = artistHeader.f156472i;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/ArtistHeader$2$1", "onImgDecodeFin", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/ArtistHeader$2$1", "onImgDecodeFin", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("onImgDecodeFin", "com.tencent.mm.plugin.sns.ui.ArtistHeader$2$1");
    }
}
