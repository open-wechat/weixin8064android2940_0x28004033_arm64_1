package lw3;

import android.view.View;
import com.tencent.mm.plugin.mmsight.segment.SliderSeekBar;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.cropvideo.EditVideoSeekBarView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import ui3.y;
import ui3.z;

/* loaded from: classes13.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f301190d;

    public c(g gVar) {
        this.f301190d = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin$initThumbBarView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/cover/edit/plugin/SnsCoverCropVideoPlugin$initThumbBarView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("access$getInfo$p", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
        g gVar = this.f301190d;
        com.tencent.mm.plugin.sight.base.b bVar = gVar.f301198m;
        SnsMethodCalculate.markEndTimeMs("access$getInfo$p", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
        int i16 = (bVar != null ? bVar.f152630a : 0) * 1000;
        SnsMethodCalculate.markStartTimeMs("access$getConfigProvider$p", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
        RecordConfigProvider recordConfigProvider = gVar.f301197i;
        SnsMethodCalculate.markEndTimeMs("access$getConfigProvider$p", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
        if (recordConfigProvider == null) {
            kotlin.jvm.internal.o.o("configProvider");
            throw null;
        }
        int i17 = recordConfigProvider.f146471w;
        z zVar = gVar.f289929d;
        if (i16 > i17) {
            z.p(zVar, y.I2, null, 2, null);
        } else {
            SnsMethodCalculate.markStartTimeMs("access$getCropThumbView", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
            EditVideoSeekBarView editVideoSeekBarViewZ = gVar.z();
            SnsMethodCalculate.markEndTimeMs("access$getCropThumbView", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
            SliderSeekBar sliderSeekBar = editVideoSeekBarViewZ.recyclerThumbSeekBar.f140078p;
            if (sliderSeekBar != null) {
                sliderSeekBar.d();
            }
            SnsMethodCalculate.markStartTimeMs("access$showNormalLayout", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
            gVar.B();
            SnsMethodCalculate.markEndTimeMs("access$showNormalLayout", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin");
            z.p(zVar, y.f373239r1, null, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/cover/edit/plugin/SnsCoverCropVideoPlugin$initThumbBarView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverCropVideoPlugin$initThumbBarView$1");
    }
}
