package k04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f285481d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f285482e;

    public p(s sVar, List list) {
        this.f285482e = sVar;
        this.f285481d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView$6");
        int size = this.f285481d.size();
        s sVar = this.f285482e;
        sVar.f(size);
        sVar.f285486b.notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridPreviewImgView$6");
    }
}
