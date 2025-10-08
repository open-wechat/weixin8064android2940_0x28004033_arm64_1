package k04;

import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView;
import java.util.List;

/* loaded from: classes4.dex */
public class o implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DynamicGridView f285478d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f285479e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f285480f;

    public o(s sVar, DynamicGridView dynamicGridView, List list) {
        this.f285480f = sVar;
        this.f285478d = dynamicGridView;
        this.f285479e = list;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView$5");
        this.f285478d.getViewTreeObserver().removeOnPreDrawListener(this);
        this.f285480f.f(this.f285479e.size());
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView$5");
        return true;
    }
}
