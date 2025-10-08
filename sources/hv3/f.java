package hv3;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.p;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class f implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SeekBarView f265342d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f265343e;

    public f(SeekBarView seekBarView, p pVar) {
        this.f265342d = seekBarView;
        this.f265343e = pVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$initDragControl$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/widget/admedia/SeekBarView$initDragControl$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        SeekBarView seekBarView = this.f265342d;
        if (action == 0) {
            seekBarView.requestDisallowInterceptTouchEvent(true);
            float progress = seekBarView.getProgress();
            SnsMethodCalculate.markStartTimeMs("access$setDragBeginProgress$p", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
            seekBarView.f153549v = progress;
            SnsMethodCalculate.markEndTimeMs("access$setDragBeginProgress$p", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
            float rawX = motionEvent.getRawX();
            SnsMethodCalculate.markStartTimeMs("access$setDragBeginPosition$p", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
            seekBarView.f153548u = rawX;
            SnsMethodCalculate.markEndTimeMs("access$setDragBeginPosition$p", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
        } else if (action != 2) {
            seekBarView.requestDisallowInterceptTouchEvent(false);
            this.f265343e.invoke(Float.valueOf(seekBarView.getProgress()), new e(seekBarView));
        } else {
            seekBarView.setRefreshing(false);
            float rawX2 = motionEvent.getRawX();
            SnsMethodCalculate.markStartTimeMs("access$getDragBeginPosition$p", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
            float f16 = seekBarView.f153548u;
            SnsMethodCalculate.markEndTimeMs("access$getDragBeginPosition$p", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
            float f17 = rawX2 - f16;
            SnsMethodCalculate.markStartTimeMs("access$getLineWidth$p", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
            int i16 = seekBarView.f153545r;
            SnsMethodCalculate.markEndTimeMs("access$getLineWidth$p", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
            SnsMethodCalculate.markStartTimeMs("access$getConvertToXmlPxInt", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
            di5.a aVarA = seekBarView.a(i16);
            SnsMethodCalculate.markEndTimeMs("access$getConvertToXmlPxInt", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
            float fFloatValue = f17 / ((Number) ((d) aVarA).invoke()).floatValue();
            SnsMethodCalculate.markStartTimeMs("access$getDragBeginProgress$p", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
            float f18 = seekBarView.f153549v;
            SnsMethodCalculate.markEndTimeMs("access$getDragBeginProgress$p", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
            SnsMethodCalculate.markStartTimeMs("access$getTotalProgress$p", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
            float f19 = seekBarView.f153541n;
            SnsMethodCalculate.markEndTimeMs("access$getTotalProgress$p", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView");
            seekBarView.setProgress(f18 + (fFloatValue * f19));
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ad/widget/admedia/SeekBarView$initDragControl$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ad.widget.admedia.SeekBarView$initDragControl$1");
        return true;
    }
}
