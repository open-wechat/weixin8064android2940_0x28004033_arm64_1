package cn2;

import android.view.View;
import com.tencent.mm.plugin.finder.video.plugin.view.SubRecordFinishView;
import java.util.ArrayList;
import ki3.r2;

/* loaded from: classes3.dex */
public final class c0 implements View.OnClickListener, r2 {

    /* renamed from: d, reason: collision with root package name */
    public final SubRecordFinishView f25428d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f25429e;

    public c0(SubRecordFinishView view, ui3.z status) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f25428d = view;
        this.f25429e = status;
        view.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/plugin/FinderSubRecordFinishPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1371L, 190L, (2 & 2) != 0 ? 1L : 0L, false);
        ui3.z.p(this.f25429e, ui3.y.f373229o, null, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/video/plugin/FinderSubRecordFinishPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f25428d.setVisibility(i16);
    }
}
