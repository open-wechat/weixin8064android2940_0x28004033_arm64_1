package com.tencent.mm.plugin.sns.ui;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import wq4.q84;

/* loaded from: classes4.dex */
public class f0 implements com.tencent.mm.plugin.sns.model.c2 {

    /* renamed from: a */
    public final /* synthetic */ g0 f158501a;

    public f0(g0 g0Var) {
        this.f158501a = g0Var;
    }

    @Override // com.tencent.mm.plugin.sns.model.c2
    public void a(Bitmap bitmap) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onImgDecodeFin", "com.tencent.mm.plugin.sns.ui.ArtistHeader$1$2");
        boolean zF = pw3.x0.f(bitmap);
        g0 g0Var = this.f158501a;
        if (zF) {
            ArtistHeader.c(g0Var.f158601e, bitmap);
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
            ArtistHeader artistHeader = g0Var.f158601e;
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
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/ArtistHeader$1$2", "onImgDecodeFin", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/ArtistHeader$1$2", "onImgDecodeFin", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            com.tencent.mm.plugin.sns.model.i1 i1VarNa = com.tencent.mm.plugin.sns.model.l4.Na();
            q84 q84Var = ArtistHeader.b(g0Var.f158601e).f398065h.f398912d;
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
            ImageView imageView = g0Var.f158601e.f156470g;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
            i1VarNa.g0(q84Var, imageView, g0Var.f158600d.hashCode(), com.tencent.mm.storage.w6.f183865k);
        }
        SnsMethodCalculate.markEndTimeMs("onImgDecodeFin", "com.tencent.mm.plugin.sns.ui.ArtistHeader$1$2");
    }
}
