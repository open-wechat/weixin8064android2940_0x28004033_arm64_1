package fy3;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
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
public class k extends h {
    public SnsAlbumThumbStateIconView A;
    public SnsAlbumThumbStateIconView B;
    public WeImageView C;
    public WeImageView D;
    public WeImageView E;
    public View F;
    public View G;
    public View H;
    public WeImageView I;

    /* renamed from: J */
    public WeImageView f234189J;
    public WeImageView K;
    public final /* synthetic */ e L;

    /* renamed from: l */
    public MaskImageView f234190l;

    /* renamed from: m */
    public MaskImageView f234191m;

    /* renamed from: n */
    public MaskImageView f234192n;

    /* renamed from: o */
    public FrameLayout f234193o;

    /* renamed from: p */
    public MMNeat7extView f234194p;

    /* renamed from: q */
    public TextView f234195q;

    /* renamed from: r */
    public TextView f234196r;

    /* renamed from: s */
    public TextView f234197s;

    /* renamed from: t */
    public View f234198t;

    /* renamed from: u */
    public View f234199u;

    /* renamed from: v */
    public TextView f234200v;

    /* renamed from: w */
    public TextView f234201w;

    /* renamed from: x */
    public TextView f234202x;

    /* renamed from: y */
    public MaskLinearLayout f234203y;

    /* renamed from: z */
    public SnsAlbumThumbStateIconView f234204z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(e eVar) {
        super(eVar);
        this.L = eVar;
    }

    @Override // fy3.h
    public void a() {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter$PhotoViewHolder");
        super.a();
        this.f234190l.setVisibility(8);
        this.f234191m.setVisibility(8);
        this.f234192n.setVisibility(8);
        this.f234194p.setVisibility(8);
        this.f234195q.setVisibility(8);
        this.f234196r.setVisibility(8);
        this.f234197s.setVisibility(8);
        View view = this.f234198t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter$PhotoViewHolder", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter$PhotoViewHolder", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f234199u;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter$PhotoViewHolder", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter$PhotoViewHolder", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f234193o.setVisibility(8);
        this.f234204z.setVisibility(8);
        this.A.setVisibility(8);
        this.B.setVisibility(8);
        this.C.setVisibility(8);
        this.D.setVisibility(8);
        this.E.setVisibility(8);
        View view3 = this.F;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter$PhotoViewHolder", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter$PhotoViewHolder", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.G;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter$PhotoViewHolder", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter$PhotoViewHolder", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.H;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter$PhotoViewHolder", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter$PhotoViewHolder", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f234200v.setVisibility(8);
        this.f234201w.setVisibility(8);
        this.f234202x.setVisibility(8);
        int iWc = l4.Wc();
        MaskImageView maskImageView = this.f234190l;
        e eVar = this.L;
        e.a(eVar, maskImageView, iWc);
        e.a(eVar, this.f234191m, iWc);
        e.a(eVar, this.f234192n, iWc);
        e.a(eVar, this.f234193o, l4.Wc());
        if (is4.a.q(eVar.f234102d) > 1.0f) {
            this.f234194p.setMaxLines(2);
        }
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter$PhotoViewHolder");
    }
}
