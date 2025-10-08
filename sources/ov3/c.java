package ov3;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ d f322681a;

    public c(d dVar) {
        this.f322681a = dVar;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        SnsMethodCalculate.markStartTimeMs("getOutline", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter$buildDanmuItemView$2$1");
        o.g(view, "view");
        o.g(outline, "outline");
        int width = view.getWidth();
        int height = view.getHeight();
        this.f322681a.getClass();
        SnsMethodCalculate.markStartTimeMs("getItemRadius", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter");
        SnsMethodCalculate.markEndTimeMs("getItemRadius", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter");
        outline.setRoundRect(0, 0, width, height, r10.f322684f);
        SnsMethodCalculate.markEndTimeMs("getOutline", "com.tencent.mm.plugin.sns.ad.widget.danmuview.AdBulletScreenView$DanmuAdapter$buildDanmuItemView$2$1");
    }
}
