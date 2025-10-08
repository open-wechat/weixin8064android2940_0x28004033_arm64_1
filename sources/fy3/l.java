package fy3;

import android.view.View;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.MaskLinearLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAlbumThumbStateIconView;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class l extends h {

    /* renamed from: l */
    public MaskImageView f234205l;

    /* renamed from: m */
    public MaskLinearLayout f234206m;

    /* renamed from: n */
    public MMNeat7extView f234207n;

    /* renamed from: o */
    public View f234208o;

    /* renamed from: p */
    public View f234209p;

    /* renamed from: q */
    public SnsAlbumThumbStateIconView f234210q;

    /* renamed from: r */
    public WeImageView f234211r;

    /* renamed from: s */
    public View f234212s;

    /* renamed from: t */
    public final /* synthetic */ e f234213t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(e eVar) {
        super(eVar);
        this.f234213t = eVar;
    }

    @Override // fy3.h
    public void a() {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter$SightViewHolder");
        super.a();
        this.f234205l.setVisibility(8);
        this.f234207n.setVisibility(8);
        this.f234210q.setVisibility(8);
        View view = this.f234208o;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter$SightViewHolder", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter$SightViewHolder", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f234212s;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter$SightViewHolder", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter$SightViewHolder", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f234211r.setVisibility(8);
        int iWc = l4.Wc();
        MaskImageView maskImageView = this.f234205l;
        e eVar = this.f234213t;
        e.a(eVar, maskImageView, iWc);
        e.a(eVar, this.f234209p, iWc / 3);
        if (is4.a.q(eVar.f234102d) > 1.0f) {
            this.f234207n.setMaxLines(2);
        }
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter$SightViewHolder");
    }
}
